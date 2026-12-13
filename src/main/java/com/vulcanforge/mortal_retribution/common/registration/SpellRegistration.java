package com.vulcanforge.mortal_retribution.common.registration;

import com.vulcanforge.mortal_retribution.MortalRetribution;
import com.vulcanforge.mortal_retribution.common.spells.Spell;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.neoforged.neoforge.registries.RegistryBuilder;

public class SpellRegistration {

    public static final ResourceKey<Registry<Spell>> SPELL_REGISTRY_KEY = ResourceKey.createRegistryKey(Identifier.fromNamespaceAndPath(MortalRetribution.MODID, "spells"));
    public static final Registry<Spell> SPELL_REGISTRY = new RegistryBuilder<>(SPELL_REGISTRY_KEY)
            // If you want to enable integer id syncing, for networking.
            // These should only be used in networking contexts, for example in packets or purely networking-related NBT data.
            .sync(true)
            // The default key. Similar to minecraft:air for blocks. This is optional.
            .defaultKey(Identifier.fromNamespaceAndPath(MortalRetribution.MODID, "empty"))
            // Effectively limits the max count. Generally discouraged, but may make sense in settings such as networking.

            // Build the registry.
            .create();
}
