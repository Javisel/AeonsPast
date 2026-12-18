package com.vulcanforge.mortal_retribution.common.mixins;

import net.minecraft.world.damagesource.CombatRules;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(CombatRules.class)
public class CombatRulesMixin {


    @Inject(method = "getDamageAfterAbsorb", at = @At("RETURN"), cancellable = true)
    private static void mortalRetribution$modifyArmorFormula(
            LivingEntity entity, float damage, DamageSource source,
            float armor, float toughness, CallbackInfoReturnable<Float> cir) {



        float realarmor = armor * 1 + toughness/100;

        float customResult = damage * 1 - (realarmor/100);
        cir.setReturnValue(customResult);
    }


    @Inject(method = "getDamageAfterMagicAbsorb", at = @At("RETURN"), cancellable = true)
    private static void magicReduction(
            float damage, float totalMagicArmor, CallbackInfoReturnable<Float> cir) {



        cir.setReturnValue(damage * 1-((totalMagicArmor*2.5f) /100));
    }
}
