package com.vulcanforge.mortal_retribution.common.entities.projectiles;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.vulcanforge.mortal_retribution.common.spells.SpellStack;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

import java.util.ArrayList;

public class EntityData {

    public static final Codec<EntityData> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    SpellStack.CODEC.listOf()
                            .fieldOf("spell_stacks")
                            .forGetter(data -> data.spellStackArrayList)
            ).apply(instance, list -> {
                EntityData data = new EntityData();
                data.spellStackArrayList = new ArrayList<>(list);
                return data;
            })
    );

    public static final StreamCodec<ByteBuf, EntityData> STREAM_CODEC =
            SpellStack.STREAM_CODEC.apply(ByteBufCodecs.list())
                    .map(
                            list -> {
                                EntityData data = new EntityData();
                                data.spellStackArrayList = new ArrayList<>(list);
                                return data;
                            },
                            data -> data.spellStackArrayList
                    );

    public ArrayList<SpellStack> spellStackArrayList;








}
