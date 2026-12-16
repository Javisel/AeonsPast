package com.vulcanforge.mortal_retribution.common.spells;

import com.vulcanforge.mortal_retribution.common.entities.player.PlayerData;
import com.vulcanforge.mortal_retribution.common.registration.AttachmentRegistration;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;

import java.util.ArrayList;
import java.util.List;

import static com.vulcanforge.mortal_retribution.common.registration.AttachmentRegistration.PLAYER_DATA;

public class SpellUtilities {



    public static void addSpellToSpellbook(Identifier spell, ServerPlayer player) {

        PlayerData old = player.getData(PLAYER_DATA);
        List<Identifier> newList = new ArrayList<>(old.spellbook());

      if (hasLearnedSpell(player,spell)) {
          return;
      }



        newList.add(spell);
        PlayerData updated = new PlayerData(old.resourceamount(),old.ultimateSpell(), old.weaponSpell(),old.loadedSpells(),newList,old.spellStackList());



        player.setData(PLAYER_DATA,updated);


        addSpelltoLoadout(player,spell);

    }


    public static boolean hasLearnedSpell(ServerPlayer player, Identifier spell) {



        for (Identifier id : player.getData(PLAYER_DATA).spellbook()) {
            if (id.equals(spell)) {

                return true;
            }


        }




        return false;


    }

    public static boolean isSpellInLoadout(ServerPlayer player, Identifier spell) {



        for (Identifier id : player.getData(PLAYER_DATA).loadedSpells()) {
            if (id.equals(spell)) {

                return true;
            }


        }




        return false;

    }

    public static void addSpelltoLoadout(ServerPlayer player, Identifier spell) {

        PlayerData old = player.getData(PLAYER_DATA);
        List<Identifier> newList = new ArrayList<>(old.loadedSpells());

         if (isSpellInLoadout(player,spell)) {
             return;
         }



        newList.add(spell);
        PlayerData updated = new PlayerData(old.resourceamount(),old.ultimateSpell(), old.weaponSpell(),newList,old.spellbook(),old.spellStackList());



        player.setData(PLAYER_DATA,updated);



    }




}
