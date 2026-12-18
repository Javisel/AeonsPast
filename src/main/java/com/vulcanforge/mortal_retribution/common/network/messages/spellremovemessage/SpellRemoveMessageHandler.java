package com.vulcanforge.mortal_retribution.common.network.messages.spellremovemessage;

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
import java.util.HashMap;
import java.util.Map;


public class SpellRemoveMessageHandler {

    public static void handleData(final SpellRemoveMessage data, final IPayloadContext context) {


        context.enqueueWork(() -> {
            Player player = context.player();
            PlayerData playerData = context.player().getData(AttachmentRegistration.PLAYER_DATA);

           HashMap<Identifier, SpellStack> spellStackHashMap = new HashMap<>(playerData.spellStackMap());

           spellStackHashMap.remove(data.identifier());

           PlayerData newdata = new PlayerData(playerData.resourceamount(),playerData.loadedSpells(),playerData.spellbook(),spellStackHashMap);
           player.setData(AttachmentRegistration.PLAYER_DATA,newdata);






        });

    }

    }




