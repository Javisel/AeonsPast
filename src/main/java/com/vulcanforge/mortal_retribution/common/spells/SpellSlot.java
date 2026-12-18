package com.vulcanforge.mortal_retribution.common.spells;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ByIdMap;
import net.minecraft.util.StringRepresentable;

import java.util.function.IntFunction;

public enum SpellSlot  implements StringRepresentable {
    WEAPON_SPELL("weapon_spell", 0),
    SPELL_ONE("spell_one", 1),
    SPELL_TWO("spell_two", 2),
    SPELL_THREE("spell_three", 3),
    ULTIMATE("ultimate", 4);


    public static final Codec<SpellSlot> CODEC =
            StringRepresentable.fromEnum(SpellSlot::values);

    private final String name;
    private final int id;

    SpellSlot(String name, int id) {
        this.name = name;
        this.id = id;
    }

    @Override
    public String getSerializedName() {
        return name;
    }


    public int getId() {
        return id;
    }

    public static final IntFunction<SpellSlot> BY_ID = ByIdMap.continuous(
            SpellSlot::getId,
            SpellSlot.values(),
            ByIdMap.OutOfBoundsStrategy.ZERO
    );

    public static final StreamCodec<ByteBuf, SpellSlot> STREAM_CODEC =
            ByteBufCodecs.idMapper(SpellSlot.BY_ID, SpellSlot::getId);








}
