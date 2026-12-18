package com.vulcanforge.mortal_retribution.common.entities.player;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.vulcanforge.mortal_retribution.common.spells.SpellSlot;
import com.vulcanforge.mortal_retribution.common.spells.SpellStack;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public record PlayerData(int resourceamount, EnumMap<SpellSlot,Identifier> loadedSpells, List<Identifier> spellbook, Map<Identifier, SpellStack> spellStackMap)  {

    public static final Codec<EnumMap<SpellSlot, Identifier>> ENUM_MAP_CODEC =
            Codec.unboundedMap(SpellSlot.CODEC, Identifier.CODEC)
                    .xmap(
                            map -> {
                                EnumMap<SpellSlot, Identifier> enumMap = new EnumMap<>(SpellSlot.class);
                                enumMap.putAll(map);
                                return enumMap;
                            },
                            map -> map
                    );

    public static final StreamCodec<ByteBuf, EnumMap<SpellSlot, Identifier>> ENUM_MAP_STREAM_CODEC =
            ByteBufCodecs.map(
                    _ -> new EnumMap<>(SpellSlot.class),
                    SpellSlot.STREAM_CODEC,
                    Identifier.STREAM_CODEC,
                    5
            );

    static Codec<Map<Identifier, SpellStack>> SPELLSTACK_MAP =

            Codec.unboundedMap(Identifier.CODEC,SpellStack.CODEC);


    public static final Codec<PlayerData> CODEC = RecordCodecBuilder.create(instance -> instance.group(



            Codec.INT.fieldOf("resource_amount").forGetter(PlayerData::resourceamount),

            ENUM_MAP_CODEC.fieldOf("loaded_spells").forGetter(PlayerData::loadedSpells),
            Identifier.CODEC.listOf().fieldOf("spellbook").forGetter(PlayerData::spellbook),
            SPELLSTACK_MAP.fieldOf("spell_stacks").forGetter(PlayerData::spellStackMap)



    ).apply(instance, PlayerData::new));

    public static final StreamCodec<ByteBuf, PlayerData> BASIC_STREAM_CODEC = StreamCodec.composite(

            ByteBufCodecs.INT, PlayerData::resourceamount,

            ENUM_MAP_STREAM_CODEC, PlayerData::loadedSpells,

            Identifier.STREAM_CODEC.apply(ByteBufCodecs.list()),PlayerData::spellbook,
            ByteBufCodecs.map(HashMap::new, Identifier.STREAM_CODEC, SpellStack.STREAM_CODEC), PlayerData::spellStackMap,

            PlayerData::new



    );
















}
