package com.vulcanforge.mortal_retribution.common.entities;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;

public record MobStatData(Identifier attribute, double value, String function, double scaling) {




    public static final Codec<MobStatData> CODEC = RecordCodecBuilder.create(instance -> instance.group(

            Identifier.CODEC.fieldOf("id").forGetter(MobStatData::attribute),

            Codec.DOUBLE.fieldOf("value").forGetter(MobStatData::value),

            Codec.STRING.fieldOf("function").forGetter(MobStatData::function),

            Codec.DOUBLE.fieldOf("level_scaling").forGetter(MobStatData::scaling)


    ).apply(instance, MobStatData::new));


    public static final StreamCodec<ByteBuf, MobStatData> STREAM_CODEC = StreamCodec.composite(

            Identifier.STREAM_CODEC, MobStatData::attribute,

            ByteBufCodecs.DOUBLE, MobStatData::value,

            ByteBufCodecs.STRING_UTF8, MobStatData::function,

            ByteBufCodecs.DOUBLE, MobStatData::scaling,

            MobStatData::new

    );




















}
