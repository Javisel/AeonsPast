package com.vulcanforge.mortal_retribution.common.classes;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;

public record ClassStatData (Identifier attribute, double value, String function, double scaling) {


    public static final Codec<ClassStatData> CODEC = RecordCodecBuilder.create(instance -> instance.group(

            Identifier.CODEC.fieldOf("id").forGetter(ClassStatData::attribute),

            Codec.DOUBLE.fieldOf("value").forGetter(ClassStatData::value),

            Codec.STRING.fieldOf("function").forGetter(ClassStatData::function),

            Codec.DOUBLE.fieldOf("level_scaling").forGetter(ClassStatData::scaling)


    ).apply(instance, ClassStatData::new));


    public static final StreamCodec<ByteBuf, ClassStatData> STREAM_CODEC = StreamCodec.composite(

            Identifier.STREAM_CODEC, ClassStatData::attribute,

            ByteBufCodecs.DOUBLE, ClassStatData::value,

            ByteBufCodecs.STRING_UTF8, ClassStatData::function,

            ByteBufCodecs.DOUBLE, ClassStatData::scaling,

            ClassStatData::new

    );

}