package com.vulcanforge.mortal_retribution.common.entities;

import com.google.common.collect.ImmutableMap;
import com.google.gson.*;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.JsonOps;
import com.vulcanforge.mortal_retribution.MortalRetribution;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimplePreparableReloadListener;
import net.minecraft.util.GsonHelper;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.entity.LivingEntity;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class MobDataLoader extends SimplePreparableReloadListener<Map<Identifier, MobData>> {





    public static final Map<Identifier, MobData> Entity__DATA = new HashMap<>();

    private static final Gson GSON_INSTANCE = new GsonBuilder().setPrettyPrinting().create();

    private static final String folder = "entities";



    @Override

    protected Map<Identifier, MobData> prepare(ResourceManager resourceManager, ProfilerFiller profilerFiller) {

        ImmutableMap.Builder<Identifier, MobData> builder = ImmutableMap.builder();



        Identifier identifier = Identifier.tryBuild(MortalRetribution.MODID, "tags/entity/entities.json");



        HashSet<Identifier> finalLocations = new HashSet<>();





        try {

            for (Resource resource : resourceManager.getResourceStack(identifier)) {







                InputStream stream = resource.open();

                try (BufferedReader reader = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8))) {

                    JsonObject jsonobject = GsonHelper.fromJson(GSON_INSTANCE, reader, JsonObject.class);

                    boolean replace = jsonobject.get("replace").getAsBoolean();



                    // If the JSON specifies "replace": true, reset the list of existing resource locations.

                    if (replace) {

                        finalLocations.clear();

                    }



                    // Gather the "values" array containing Entity Identifier strings.

                    JsonArray entryList = jsonobject.get("values").getAsJsonArray();

                    for (JsonElement entry : entryList) {

                        String loc = entry.getAsString();

                        Identifier res = net.minecraft.resources.Identifier.parse(loc);

                        finalLocations.add(res);

                        System.out.println("Res: " + res);



                    }

                } catch (IOException e) {

                    throw new RuntimeException(e);

                }



                // For each Entity location in the final list, parse stats from resourceList

                finalLocations.forEach(location -> {

                    try {

                        // resourceList.get(location) is the JSON element specific to that Entity

                        Identifier tryBuild = Identifier.tryBuild(location.getNamespace(), folder + "/" + location.getPath() + ".json");





                        assert tryBuild != null;

                        JsonElement jsonElement = resourceManager.getResource(tryBuild).map(is -> {

                            try (BufferedReader reader = new BufferedReader(new InputStreamReader(is.open()))) {

                                return GsonHelper.fromJson(GSON_INSTANCE, reader, JsonElement.class);

                            } catch (IOException e) {

                                MortalRetribution.LOGGER.error("Couldn't read Entity stats {}", location, e);

                                return null;

                            }

                        }).orElse(null);

                        MobData stats = getEntityProperties(location, jsonElement);

                        if (stats != null) {

                            builder.put(location, stats);

                        }

                    } catch (Exception exception) {

                        MortalRetribution.LOGGER.error("Couldn't parse Entity stats {}", location, exception);

                    }

                });

            }

        } catch (IOException e) {

            MortalRetribution.LOGGER.error("Couldn't read Entity types {}", identifier, e);

        }



        return builder.build();

    }



    @Override

    protected void apply(Map<Identifier, MobData> EntityStatisticsMap, ResourceManager resourceManager, ProfilerFiller profilerFiller) {

        Entity__DATA.clear();

        Entity__DATA.putAll(EntityStatisticsMap);

    }



    /**

     * Attempts to parse Entity properties from JSON. It first tries to use your new codec

     * (MobData.CODEC). If that fails or the JSON data doesn't match the structure,

     * it falls back to parseLegacyJson, which manually reads top-level fields and converts them.

     *

     * @param location    Identifier of the Entity

     * @param jsonElement The JSON Element containing Entity data

     * @return An MobData object or null if invalid JSON

     */

    private MobData getEntityProperties(Identifier location, JsonElement jsonElement) {

        if (jsonElement == null || !jsonElement.isJsonObject()) {

            return null;

        }

        JsonObject json = jsonElement.getAsJsonObject();



        // Try parsing with the new codec

        DataResult<MobData> result =

                MobData.CODEC.parse(JsonOps.INSTANCE, json);



        // If parsing was successful, return the parsed data

        return result.resultOrPartial(error ->

                MortalRetribution.LOGGER.error("Failed to parse Entity data for {}: {}", location, error)

        ).orElse(null);

    }





    public static MobData getByEntity(LivingEntity entity) {




        Identifier location = BuiltInRegistries.ENTITY_TYPE.getKey( entity.getType());



        return Entity__DATA.get(location);





    }





}

