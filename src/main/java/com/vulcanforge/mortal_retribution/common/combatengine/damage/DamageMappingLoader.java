package com.vulcanforge.mortal_retribution.common.combatengine.damage;

import com.mojang.serialization.Codec;
import com.vulcanforge.mortal_retribution.MortalRetribution;
import net.minecraft.resources.FileToIdConverter;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;

import java.util.HashMap;
import java.util.Map;

public class DamageMappingLoader extends SimpleJsonResourceReloadListener<Map<Identifier, Identifier>> {
    public static final Identifier ID =
            Identifier.fromNamespaceAndPath(MortalRetribution.MODID, "damage_mapping");

    private static final Map<Identifier, Identifier> MAP = new HashMap<>();

    public DamageMappingLoader() {
        super(
                Codec.unboundedMap(Identifier.CODEC, Identifier.CODEC),
                FileToIdConverter.json("damage_mapping")  // 目录名
        );
    }

    @Override
    protected void apply(Map<Identifier, Map<Identifier, Identifier>> objects,
                         ResourceManager manager, ProfilerFiller profiler) {
        MAP.clear();
        objects.values().forEach(MAP::putAll);
    }

    public static Identifier get(Identifier from) {

        if (MAP.containsKey(from)) {

            return MAP.get(from);
        }

        else {
            MortalRetribution.LOGGER.error("{} has no parrel!", from);
            return null;
        }
    }
}