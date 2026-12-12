package com.vulcanforge.aeonspast.common.registration;

import com.vulcanforge.aeonspast.AeonsPast;
import com.vulcanforge.aeonspast.common.entities.projectiles.EntityData;
import com.vulcanforge.aeonspast.common.spells.SpellStack;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

import static net.neoforged.neoforge.common.NeoForgeMod.MOD_ID;

public class AttachmentRegistration {
private static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES = DeferredRegister.create(NeoForgeRegistries.Keys.ATTACHMENT_TYPES, AeonsPast.MODID);


    public static final Supplier<AttachmentType<EntityData>> ENTITY_DATA =
            ATTACHMENT_TYPES.register(
                    "entity_data",
                    () -> AttachmentType.builder(EntityData::new)
                            .serialize(EntityData.CODEC.fieldOf("spell_stacks")).sync(EntityData.STREAM_CODEC)
                            .build()
            );



}
