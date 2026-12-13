package com.vulcanforge.mortal_retribution.common.spells;

import com.mojang.serialization.Codec;
import com.vulcanforge.mortal_retribution.common.registration.SpellRegistration;
import com.vulcanforge.mortal_retribution.common.utilities.StringKeys;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.common.util.ValueIOSerializable;

import static com.vulcanforge.mortal_retribution.common.utilities.StringKeys.SPELL_ID;

public class SpellStack implements ValueIOSerializable {




    protected CompoundTag spellData;
     Spell spell;


    public SpellStack(Spell spell) {
        this.spell = spell;
    }

    public static final Codec<SpellStack> CODEC = CompoundTag.CODEC.xmap(
            tag -> {
                SpellStack stack = new SpellStack(null);
                stack.fromNBT(tag);
                return stack;
            },
            SpellStack::toNBT
    );

    public static final StreamCodec<ByteBuf, SpellStack> STREAM_CODEC =
            ByteBufCodecs.COMPOUND_TAG.map(
                    tag -> {
                        SpellStack stack = new SpellStack(null); // Note: If spell is final, this needs to be adjusted
                        stack.fromNBT(tag);
                        return stack;
                    },
                    SpellStack::toNBT
            );

    private CompoundTag toNBT() {
        Identifier id = SpellRegistration.SPELL_REGISTRY.getKey(spell);
        spellData.putString(SPELL_ID, id.toString());
        return spellData;
    }

    private void fromNBT(CompoundTag tag) {
        spellData = tag;
    spell = SpellRegistration.SPELL_REGISTRY.get(Identifier.parse(tag.getString(SPELL_ID).get())).get().value();

    }





    @Override
    public void serialize(ValueOutput output) {
        if (spellData != null) {
            output.store(toNBT());
        }




    }

    @Override
    public void deserialize(ValueInput input) {
        input.read("SpellData", CompoundTag.CODEC).ifPresent(this::fromNBT);

    }

    public float getCooldown(LivingEntity entity) {



        return spellData.getFloat(StringKeys.COOLDOWN).get();


    }








}
