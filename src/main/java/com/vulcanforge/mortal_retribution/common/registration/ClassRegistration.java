package com.vulcanforge.mortal_retribution.common.registration;

import com.vulcanforge.mortal_retribution.MortalRetribution;
import com.vulcanforge.mortal_retribution.common.classes.PlayerClass;
import com.vulcanforge.mortal_retribution.common.classes.Warrior;
import com.vulcanforge.mortal_retribution.common.spells.Spell;
import com.vulcanforge.mortal_retribution.common.utilities.StringKeys;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.RegistryBuilder;

import java.util.function.Supplier;

public class ClassRegistration {
    public static final ResourceKey<Registry<PlayerClass>> CLASS_REGISTRY_KEY = ResourceKey.createRegistryKey(Identifier.fromNamespaceAndPath(MortalRetribution.MODID, "classes"));

    public static final Registry<PlayerClass> CLASS_REGISTRY = new RegistryBuilder<>(CLASS_REGISTRY_KEY)


            .sync(true)


            .defaultKey(StringKeys.NONE)


            .create();

    public static final DeferredRegister<PlayerClass> PLAYER_CLASSES = DeferredRegister.create(CLASS_REGISTRY, MortalRetribution.MODID);
    public static final Supplier<PlayerClass> WARRIOR = PLAYER_CLASSES.register("warrior", Warrior::new);




}
