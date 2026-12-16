package com.vulcanforge.mortal_retribution.common.classes;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;

import java.util.List;

public record ClassData(List<com.vulcanforge.mortal_retribution.common.classes.ClassStatData> statData) {


    public static final Codec<ClassData> CODEC = RecordCodecBuilder.create(instance -> instance.group(


  
            ClassStatData.CODEC.listOf().fieldOf("attribute_modifiers").forGetter(ClassData::statData)



    ).apply(instance, ClassData::new));

    public static final StreamCodec<ByteBuf, ClassData> BASIC_STREAM_CODEC = StreamCodec.composite(



            ClassStatData.STREAM_CODEC.apply(ByteBufCodecs.list()), ClassData::statData,

            ClassData::new



    );

}
