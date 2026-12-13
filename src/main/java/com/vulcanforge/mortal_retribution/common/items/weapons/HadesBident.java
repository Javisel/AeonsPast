package com.vulcanforge.mortal_retribution.common.items.weapons;

import com.vulcanforge.mortal_retribution.MortalRetribution;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.Weapon;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.*;

import java.util.function.Predicate;

public class HadesBident extends Item {

    public double range = 18;
    public float damage = 2.5f;
    public int burntime = 60;

    public HadesBident() {
        super(new Item.Properties().stacksTo(1).component(DataComponents.WEAPON, new Weapon(0)).rarity(Rarity.EPIC).setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MortalRetribution.MODID,"hades_bident"))));

    }


    public ItemUseAnimation getUseAnimation(ItemStack itemStack) {
        return ItemUseAnimation.BOW;
    }


    public InteractionResult use(Level level, Player player, InteractionHand hand) {

        player.startUsingItem(hand);
        return InteractionResult.SUCCESS;
    }

    @Override
    public int getUseDuration(ItemStack itemStack, LivingEntity user) {
        return 40;
    }

    @Override
    public void onUseTick(Level level, LivingEntity livingEntity, ItemStack itemStack, int ticksRemaining) {
        super.onUseTick(level, livingEntity, itemStack, ticksRemaining);

        if (level instanceof ServerLevel serverLevel) {

            Vec3 start = livingEntity.getEyePosition();
            Vec3 look = livingEntity.getViewVector(1);
            Vec3 end = start.add(livingEntity.getLookAngle().scale(range));

            BlockHitResult blockHit = level.clip(new ClipContext(
                    start,
                    end,
                    ClipContext.Block.COLLIDER,
                    ClipContext.Fluid.NONE,
                    livingEntity
            ));

            Vec3 effectiveEndVec = end;
            if (blockHit.getType() != HitResult.Type.MISS) {
                effectiveEndVec = blockHit.getLocation();
            }

            AABB searchBox = livingEntity.getBoundingBox()
                    .expandTowards(look.scale(range))
                    .inflate(1.0D);

            Predicate<Entity> filter = entity -> !entity.isSpectator() && entity.isPickable() && entity != livingEntity;


            EntityHitResult entityHit = ProjectileUtil.getEntityHitResult(
                    level,
                    livingEntity,
                    start,
                    effectiveEndVec,
                    searchBox,
                    filter,
                    0.0F
            );

            if (entityHit != null) {


                    entityHit.getEntity().hurtServer(serverLevel, new DamageSource(level.damageSources().mobAttack(livingEntity).typeHolder(), livingEntity), damage);
                entityHit.getEntity().setRemainingFireTicks(burntime);
                effectiveEndVec = entityHit.getLocation();
            }

            Vec3 path = effectiveEndVec.subtract(start);
            double totalDistance = path.length();
            Vec3 direction = path.normalize();

            for (double d = 0.5D; d < totalDistance; d += 0.5) {
                Vec3 particlePos = start.add(direction.scale(d));


                for (ServerPlayer viewer : serverLevel.players()) {


                    if (d<5 && viewer==livingEntity) {

                        continue;
                    }
                    serverLevel.sendParticles(viewer,ParticleTypes.SOUL_FIRE_FLAME,false,true,particlePos.x,particlePos.y,particlePos.z,1,0,0,0,0);

                }
            }
        }

    }


    @Override
    public ItemStack finishUsingItem(ItemStack itemStack, Level level, LivingEntity entity) {


        if (entity instanceof ServerPlayer serverPlayer) {

            serverPlayer.getCooldowns().addCooldown(itemStack, 40);





        }
        return super.finishUsingItem(itemStack, level, entity);
    }
}
