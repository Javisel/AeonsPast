package com.vulcanforge.heroesofavalon.common.combatengine;

import com.vulcanforge.heroesofavalon.MortalRetribution;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageType;

public class DamageTypes {

    public static final ResourceKey<DamageType> SLASHING_DAMAGE =
            ResourceKey.create(Registries.DAMAGE_TYPE, Identifier.fromNamespaceAndPath(MortalRetribution.MODID, "slashing"));
}
