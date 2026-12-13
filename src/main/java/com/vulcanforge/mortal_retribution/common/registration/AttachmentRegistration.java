package com.vulcanforge.mortal_retribution.common.registration;

import com.vulcanforge.mortal_retribution.MortalRetribution;
import com.vulcanforge.mortal_retribution.common.entities.projectiles.EntityData;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public class AttachmentRegistration {
private static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES = DeferredRegister.create(NeoForgeRegistries.Keys.ATTACHMENT_TYPES, MortalRetribution.MODID);


    public static final Supplier<AttachmentType<EntityData>> ENTITY_DATA =
            ATTACHMENT_TYPES.register(
                    "entity_data",
                    () -> AttachmentType.builder(EntityData::new)
                            .serialize(EntityData.CODEC.fieldOf("spell_stacks")).sync(EntityData.STREAM_CODEC)
                            .build()
            );



}
