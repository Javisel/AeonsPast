package com.vulcanforge.mortal_retribution.common.items;


import com.vulcanforge.mortal_retribution.MortalRetribution;
import com.vulcanforge.mortal_retribution.common.items.data.*;
import com.vulcanforge.mortal_retribution.common.registration.DataComponentsRegistration;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import org.jspecify.annotations.NonNull;

import javax.annotation.Nullable;
import java.util.Random;

import static com.vulcanforge.mortal_retribution.common.items.data.ItemTags.WEAPONS;

public class ItemEngine {

    public static double rollStatTier(@Nullable LivingEntity roller, ItemRarity rarity) {

        RandomSource random = roller.getRandom();

        double rng = new Random().nextDouble(rarity.getMinValue(), rarity.getMaxValue());

        double luck = roller == null ? 0 : roller.getAttributeValue(Attributes.LUCK);

        while (random.nextInt(101) <= luck) {

            double newrng = new Random().nextDouble(rarity.getMinValue(), rarity.getMaxValue());
            rng = Math.max(newrng, rng);

            luck -= 100;

        }


        return rng;
    }

    public static void initializeItem(@Nullable LivingEntity owner, ItemStack stack) {

        if (isItemInit(stack)) {
            return;
        } else {

            if (isRPGItem(stack)) {

                inititem(owner, stack);

            }

        }


    }

    public static void inititem(@Nullable LivingEntity owner, ItemStack stack) {

        ItemData itemdata = ItemDataLoader.getByItemStack(stack);

        if (itemdata == null) {
            MortalRetribution.LOGGER.error("{} has no data!", stack.getItemName().getString());
            return;
        }


        stack.remove(DataComponents.ATTRIBUTE_MODIFIERS);


        ItemRarity rarity = ItemRarity.getbyPercentChance(new Random().nextInt(1, 101));


        ItemAttributeModifiers.Builder attBuilder = ItemAttributeModifiers.builder();

        for (AttributeModifierData attribute : itemdata.attributeModifiers()) {

            AttributeModifier.Operation operation = getOperation(attribute);


            double raritymod = attribute.randomize() ? rollStatTier(owner, rarity) : 1.0;
            double amount = attribute.attribute().toString().equals(Attributes.ATTACK_SPEED.getRegisteredName()) ? -4 + attribute.amount() * raritymod : attribute.amount() * raritymod;
            AttributeModifier mod = new AttributeModifier(attribute.attribute().toString().equals(Attributes.ATTACK_SPEED.getRegisteredName()) ? Item.BASE_ATTACK_SPEED_ID : Identifier.fromNamespaceAndPath(MortalRetribution.MODID, "base_stat"), amount, operation);

            Holder<Attribute> attributeHolder = null;

            if (BuiltInRegistries.ATTRIBUTE.containsKey(attribute.attribute())) {

                attributeHolder = BuiltInRegistries.ATTRIBUTE.get(attribute.attribute()).get().getDelegate();

            } else {


                MortalRetribution.LOGGER.error("{} attribute is not present!", attribute.attribute());

            }


            attBuilder.add(attributeHolder, mod, EquipmentSlotGroup.valueOf(attribute.slot().toUpperCase()));


        }


        stack.set(DataComponents.ATTRIBUTE_MODIFIERS, attBuilder.build());
        stack.set(DataComponentsRegistration.ITEM_DATA, itemdata);


    }

    private static AttributeModifier.@NonNull Operation getOperation(AttributeModifierData attribute) {
        AttributeModifier.Operation operation = AttributeModifier.Operation.ADD_VALUE;
        if (attribute.operation().equalsIgnoreCase("add")) {

            operation = AttributeModifier.Operation.ADD_VALUE;
        }
        if (attribute.operation().equalsIgnoreCase("multiple_base")) {

            operation = AttributeModifier.Operation.ADD_MULTIPLIED_BASE;
        }
        if (attribute.operation().equalsIgnoreCase("multiply_total")) {

            operation = AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL;
        }
        return operation;
    }

    public static boolean isWeapon(ItemStack stack) {


        return stack.is(WEAPONS);
    }

    public static boolean isArmor(ItemStack stack) {


        return stack.is(ItemTags.ARMOR);
    }

    public static boolean isItemInit(ItemStack stack) {


        return stack.has(DataComponentsRegistration.ITEM_DATA);
    }

    public static boolean isRPGItem(ItemStack stack) {


        return stack.is(ItemTags.RPG_ITEM);


    }
}