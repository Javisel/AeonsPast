package com.vulcanforge.mortal_retribution.common.network.messages.spellremovemessage;

import com.vulcanforge.mortal_retribution.MortalRetribution;
import com.vulcanforge.mortal_retribution.common.spells.SpellStack;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record SpellRemoveMessage(  Identifier identifier) implements CustomPacketPayload {



    public static final Type<SpellRemoveMessage> TYPE = new Type<>(Identifier.fromNamespaceAndPath(MortalRetribution.MODID, "spell_remove_message"));




    public static final StreamCodec<ByteBuf, SpellRemoveMessage> STREAM_CODEC = StreamCodec.composite(

            Identifier.STREAM_CODEC,
            SpellRemoveMessage::identifier,
            SpellRemoveMessage::new

    );



    @Override

    public Type<? extends CustomPacketPayload> type() {

        return TYPE;

    }



}