package com.vulcanforge.mortal_retribution.common.entities;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;

import java.util.List;

public record MobData ( Identifier damage_type,   List<MobStatData> statData) {



    public static final Codec<MobData> CODEC = RecordCodecBuilder.create(instance -> instance.group(

 
            Identifier.CODEC.fieldOf("attack_damage_type").forGetter(MobData::damage_type),
            MobStatData.CODEC.listOf().fieldOf("attribute_modifiers").forGetter(MobData::statData)



    ).apply(instance, MobData::new));

    public static final StreamCodec<ByteBuf, MobData> BASIC_STREAM_CODEC = StreamCodec.composite(


            Identifier.STREAM_CODEC, MobData::damage_type,
            MobStatData.STREAM_CODEC.apply(ByteBufCodecs.list()), MobData::statData,

            MobData::new



    );
















}
