package com.vulcanforge.heroesofavalon.common.items.weapons;

import com.vulcanforge.heroesofavalon.MortalRetribution;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.Weapon;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.*;

public class ZeusLightningBolt extends Item implements ProjectileItem {


    public static ItemAttributeModifiers createAttributes() {
        return ItemAttributeModifiers.builder().add(Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_ID, (double)8.0F, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND).add(Attributes.ATTACK_SPEED, new AttributeModifier(BASE_ATTACK_SPEED_ID, (double)-2.9F, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND).build();
    }
    public ZeusLightningBolt() {
        super(new Item.Properties().attributes(createAttributes()).component(DataComponents.WEAPON, new Weapon(0)).rarity(Rarity.EPIC).setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MortalRetribution.MODID,"zeus_lightning_bolt"))));
    }


    @Override
    public Projectile asProjectile(Level level, Position position, ItemStack itemStack, Direction direction) {
        return null;
    }

    @Override
    public void shoot(Projectile projectile, double xd, double yd, double zd, float pow, float uncertainty) {
        ProjectileItem.super.shoot(projectile, xd, yd, zd, pow, uncertainty);
    }

    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        level.playSound((Entity)null, player.getX(), player.getY(), player.getZ(), SoundEvents.SNOWBALL_THROW, SoundSource.NEUTRAL, 0.5F, 0.4F / (level.getRandom().nextFloat() * 0.4F + 0.8F));
    if (level instanceof ServerLevel) {
        LightningBolt bolt = EntityTypes.LIGHTNING_BOLT.create(level, EntitySpawnReason.SPAWN_ITEM_USE);

        HitResult hitResult = player.pick(18.0D, 1.0F, false);
        BlockPos pos = new BlockPos(0,0,0);

        if (hitResult.getType() == HitResult.Type.ENTITY) {
            EntityHitResult blockHit = (EntityHitResult) hitResult;
            BlockPos targetPos = blockHit.getEntity().getOnPos();

            pos=targetPos;

        }

        if (hitResult.getType() == HitResult.Type.BLOCK) {
            BlockHitResult blockHit = (BlockHitResult) hitResult;
            BlockPos targetPos = blockHit.getBlockPos();

            pos=targetPos;

        }

        if (hitResult.getType() == HitResult.Type.MISS) {
            Vec3 eyePos = player.getEyePosition();
            Vec3 lookVec = player.getLookAngle();
            Vec3 targetVec = eyePos.add(lookVec.scale(18.0D));

            BlockPos exactPos = BlockPos.containing(targetVec);

            pos = exactPos;

            while (level.getBlockState(pos).getBlock() == Blocks.AIR || level.getBlockState(pos).getBlock() == Blocks.CAVE_AIR ) {

                pos = pos.below();

                if (pos.getY() < level.getMinY()) {

                    break;
                }


            }


        }





        if (bolt != null) {
            bolt.snapTo(Vec3.atBottomCenterOf(pos));
            level.addFreshEntity(bolt);
        }

    }
        player.awardStat(Stats.ITEM_USED.get(this));
        itemStack.consume(1, player);
        return InteractionResult.SUCCESS;
    }

    public ItemUseAnimation getUseAnimation(ItemStack itemStack) {
        return ItemUseAnimation.TRIDENT;
    }



}
