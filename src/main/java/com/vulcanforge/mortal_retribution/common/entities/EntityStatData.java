package com.vulcanforge.mortal_retribution.common.entities;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.vulcanforge.mortal_retribution.common.items.data.AttributeModifierData;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;

public record EntityStatData(Identifier attribute, double value, String function, double scaling) {




    public static final Codec<EntityStatData> CODEC = RecordCodecBuilder.create(instance -> instance.group(

            Identifier.CODEC.fieldOf("id").forGetter(EntityStatData::attribute),

            Codec.DOUBLE.fieldOf("value").forGetter(EntityStatData::value),

            Codec.STRING.fieldOf("function").forGetter(EntityStatData::function),

            Codec.DOUBLE.fieldOf("level_scaling").forGetter(EntityStatData::scaling)


    ).apply(instance, EntityStatData::new));


    public static final StreamCodec<ByteBuf, EntityStatData> STREAM_CODEC = StreamCodec.composite(

            Identifier.STREAM_CODEC, EntityStatData::attribute,

            ByteBufCodecs.DOUBLE, EntityStatData::value,

            ByteBufCodecs.STRING_UTF8, EntityStatData::function,

            ByteBufCodecs.DOUBLE, EntityStatData::scaling,

            EntityStatData::new

    );




















}
