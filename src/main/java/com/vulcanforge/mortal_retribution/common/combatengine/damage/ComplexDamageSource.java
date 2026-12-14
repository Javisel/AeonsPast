package com.vulcanforge.mortal_retribution.common.combatengine.damage;

import net.minecraft.core.Holder;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;

public class ComplexDamageSource extends DamageSource {


    private ArrayList<DamageFlags> flags;
    DamageTypes type;


    public ComplexDamageSource(DamageTypes type, Holder<DamageType> vanillaType, @Nullable Entity directEntity, @Nullable Entity causingEntity, @Nullable Vec3 damageSourcePosition) {
        super(vanillaType, directEntity, causingEntity, damageSourcePosition);

        this.type=type;



    }

    public ComplexDamageSource(DamageTypes type, Holder<DamageType> vanillaType, @Nullable Entity directEntity, @Nullable Entity causingEntity) {
        super(vanillaType, directEntity, causingEntity);

        this.type=type;
    }

    public ComplexDamageSource(DamageTypes type, Holder<DamageType> vanillaType, Vec3 damageSourcePosition) {
        super(vanillaType, damageSourcePosition);

        this.type=type;
    }

    public ComplexDamageSource(DamageTypes type, Holder<DamageType> vanillaType, @Nullable Entity causingEntity) {
        super(vanillaType, causingEntity);

        this.type=type;
    }

    public ComplexDamageSource(DamageTypes type, Holder<DamageType> vanillaType) {
        super(vanillaType);

        this.type=type;
    }


    public boolean isCritical() {



        return flags.contains(DamageFlags.CRITICAL_STRIKE);
    }

    public boolean isRanged() {


        return !flags.contains(DamageFlags.IS_AREA) && !flags.contains(DamageFlags.IS_MELEE);

    }





}
