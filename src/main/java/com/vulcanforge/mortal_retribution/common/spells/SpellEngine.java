package com.vulcanforge.mortal_retribution.common.spells;

import com.vulcanforge.mortal_retribution.common.entities.player.PlayerData;
import com.vulcanforge.mortal_retribution.common.registration.AttachmentRegistration;
import com.vulcanforge.mortal_retribution.common.registration.SpellRegistration;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;

import java.nio.file.FileSystemNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.vulcanforge.mortal_retribution.common.registration.AttachmentRegistration.PLAYER_DATA;

public class SpellEngine {



    public static void addSpellToSpellbook(Identifier spell, ServerPlayer player) {

        PlayerData old = player.getData(PLAYER_DATA);
        List<Identifier> newList = new ArrayList<>(old.spellbook());

      if (hasLearnedSpell(player,spell)) {
          return;
      }



        newList.add(spell);
        PlayerData updated = new PlayerData(old.resourceamount(),old.ultimateSpell(), old.weaponSpell(),old.loadedSpells(),newList,old.spellStackMap());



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
        PlayerData updated = new PlayerData(old.resourceamount(),old.ultimateSpell(), old.weaponSpell(),newList,old.spellbook(),old.spellStackMap());



        player.setData(PLAYER_DATA,updated);



    }

    public static Spell getSpellFromIdentifier(Identifier id) {


        return SpellRegistration.SPELL_REGISTRY.get(id).orElseThrow(() -> new FileSystemNotFoundException("Spell " + id +" not found!")).value();
    }


    public static SpellStack getOrCreateStack(Map<Identifier,SpellStack> spellStackMap, Spell spell) {



        return spellStackMap.containsKey(SpellRegistration.SPELL_REGISTRY.getKey(spell)) ? spellStackMap.get(SpellRegistration.SPELL_REGISTRY.getKey(spell)) : new SpellStack(spell);




    }

    public static SpellStack getOrCreateStack(Player player, Spell spell) {

        Map<Identifier, SpellStack> m = getmutuablePlayerSpellStacks(player);


        return getOrCreateStack(m,spell);






    }


    public static void updateStack(Player player, SpellStack stack) {

        PlayerData old = player.getData(PLAYER_DATA);

        HashMap<Identifier, SpellStack> spells = getmutuablePlayerSpellStacks(player);


        Identifier id = getIDFromSpell(stack.spell);

        spells.put(id,stack);


        PlayerData newdata = new PlayerData(old.resourceamount(),old.ultimateSpell(),old.weaponSpell(),old.loadedSpells(),old.spellbook(),spells);


        player.setData(PLAYER_DATA,newdata);





    }



    public static HashMap<Identifier,SpellStack> getmutuablePlayerSpellStacks(Player player) {


        PlayerData data = player.getData(AttachmentRegistration.PLAYER_DATA);
        HashMap<Identifier,SpellStack> update = new HashMap<>(data.spellStackMap());




        return update;
    }

public static Identifier getIDFromSpell(Spell spell) {



        return SpellRegistration.SPELL_REGISTRY.getKey(spell);

}
}
