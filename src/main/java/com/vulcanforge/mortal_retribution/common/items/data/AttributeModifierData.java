package com.vulcanforge.mortal_retribution.common.items.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;

public record AttributeModifierData(Identifier attribute,String slot, double amount, String operation, boolean randomize) {


    public static final Codec<AttributeModifierData> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Identifier.CODEC.fieldOf("id").forGetter(AttributeModifierData::attribute),
            Codec.STRING.fieldOf("slot").forGetter(AttributeModifierData::slot),
            Codec.DOUBLE.fieldOf("amount").forGetter(AttributeModifierData::amount),
            Codec.STRING.fieldOf("operation").forGetter(AttributeModifierData::operation),
            Codec.BOOL.fieldOf("randomize").forGetter(AttributeModifierData::randomize)

    ).apply(instance, AttributeModifierData::new));


    public static final StreamCodec<ByteBuf, AttributeModifierData> STREAM_CODEC = StreamCodec.composite(
            Identifier.STREAM_CODEC, AttributeModifierData::attribute,
            ByteBufCodecs.STRING_UTF8, AttributeModifierData::slot,
            ByteBufCodecs.DOUBLE, AttributeModifierData::amount,
            ByteBufCodecs.STRING_UTF8, AttributeModifierData::operation,
            ByteBufCodecs.BOOL, AttributeModifierData::randomize,
            AttributeModifierData::new
    );

}
