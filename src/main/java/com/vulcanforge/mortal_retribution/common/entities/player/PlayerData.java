package com.vulcanforge.mortal_retribution.common.entities.player;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.vulcanforge.mortal_retribution.common.spells.SpellStack;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;

import java.util.List;

public record PlayerData(int resourceamount, Identifier ultimateSpell, Identifier weaponSpell, List<Identifier> loadedSpells, List<Identifier> spellbook, List<SpellStack> spellStackList)  {



    public static final Codec<PlayerData> CODEC = RecordCodecBuilder.create(instance -> instance.group(



            Codec.INT.fieldOf("resource_amount").forGetter(PlayerData::resourceamount),
            Identifier.CODEC.fieldOf("ultimate_spell").forGetter(PlayerData::ultimateSpell),
            Identifier.CODEC.fieldOf("weapon_spell").forGetter(PlayerData::weaponSpell),
            Identifier.CODEC.listOf().fieldOf("loaded_spells").forGetter(PlayerData::loadedSpells),
            Identifier.CODEC.listOf().fieldOf("spellbook").forGetter(PlayerData::spellbook),
            SpellStack.CODEC.listOf().fieldOf("spell_stacks").forGetter(PlayerData::spellStackList)



    ).apply(instance, PlayerData::new));

    public static final StreamCodec<ByteBuf, PlayerData> BASIC_STREAM_CODEC = StreamCodec.composite(

            ByteBufCodecs.INT, PlayerData::resourceamount,
            Identifier.STREAM_CODEC, PlayerData::ultimateSpell,

            Identifier.STREAM_CODEC, PlayerData::weaponSpell,
            Identifier.STREAM_CODEC.apply(ByteBufCodecs.list()),PlayerData::loadedSpells,
            Identifier.STREAM_CODEC.apply(ByteBufCodecs.list()),PlayerData::spellbook,
            SpellStack.STREAM_CODEC.apply(ByteBufCodecs.list()), PlayerData::spellStackList,


            PlayerData::new



    );
















}
