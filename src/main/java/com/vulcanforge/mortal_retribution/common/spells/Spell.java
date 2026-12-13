package com.vulcanforge.mortal_retribution.common.spells;

import net.minecraft.world.entity.LivingEntity;

public abstract class Spell {

    protected int defaultMaxCharges;
    protected float defaultCooldown = 0;
    protected float defaultCost;
    protected int defaultChargetime;

    /* Use this constructor for spells with charges.
     * @Param defaultMaxCharges - The maximum amount of charges this spell can have
     * @Param defaultChargeTime - the amount of time it takes to generate one charge
     * @Param defaultCooldown - the time you must wait between spell casts
     * @param defaultCost the resource cost you must spend to cast this
     * @param SpellRank - The rank of this spell.

     */

    public Spell(int defaultMaxCharges, int defaultChargeTime, int defaultCooldown, float defaultCost) {
        this.defaultMaxCharges = defaultMaxCharges;
        this.defaultChargetime = defaultChargeTime;
        this.defaultCooldown = defaultCooldown;
        this.defaultCost = defaultCost;

    }


    /* Use this constructor if your spell does not use multiple charges.
     * defaultChargeTime  - how long it takes for the spell to recharge.
     * @Param defaultCost - the cost of this spell.
     *  @Param spellRank - the rank of this spell.
     */
    public Spell(int defaultChargeTime, float defaultCost) {
        this.defaultMaxCharges = 1;
        this.defaultChargetime = defaultChargeTime;
        this.defaultCost = defaultCost;

        this.defaultCooldown = 10;

    }

    public void onSpellEquipped(LivingEntity entity, SpellStack stack) {


    }
    public boolean canunEquipSpell(LivingEntity entity, SpellStack stack) {

        return false;
    }









}