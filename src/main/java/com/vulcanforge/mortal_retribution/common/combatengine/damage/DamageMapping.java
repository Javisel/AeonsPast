package com.vulcanforge.mortal_retribution.common.combatengine.damage;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.Identifier;

public record DamageMapping(Identifier from, Identifier to) {


    public static final Codec<DamageMapping> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    Identifier.CODEC.fieldOf("from").forGetter(DamageMapping::from),
                    Identifier.CODEC.fieldOf("to").forGetter(DamageMapping::to)
            ).apply(instance, DamageMapping::new)
    );






}
