package com.vulcanforge.mortal_retribution.common.network.messages.spelladdmessage;

import com.vulcanforge.mortal_retribution.common.entities.player.PlayerData;
import com.vulcanforge.mortal_retribution.common.registration.AttachmentRegistration;
import com.vulcanforge.mortal_retribution.common.spells.SpellEngine;
import com.vulcanforge.mortal_retribution.common.spells.SpellSlot;
import com.vulcanforge.mortal_retribution.common.spells.SpellStack;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Map;


public class SpellAddMessageHandler {

    public static void handleData(final SpellAddMessage data, final IPayloadContext context) {


        context.enqueueWork(() -> {
            Player player = context.player();
            PlayerData playerData = context.player().getData(AttachmentRegistration.PLAYER_DATA);

            Map<Identifier, SpellStack> spells = playerData.spellStackMap();

            Identifier id = SpellEngine.getIDFromSpell(data.stack().getSpell());


            spells.put(id, data.stack());




                    ArrayList<Identifier> spellbook = new ArrayList<>(playerData.spellbook());

                    spellbook.add(id);

                EnumMap<SpellSlot,Identifier> spellmap= new EnumMap<>(playerData.loadedSpells());

                    spellmap.put(SpellSlot.BY_ID.apply(data.slot()),id);


                    PlayerData newdata = new PlayerData(playerData.resourceamount(), spellmap, spellbook, spells);

                    player.setData(AttachmentRegistration.PLAYER_DATA, newdata);




        });

    }

    }




