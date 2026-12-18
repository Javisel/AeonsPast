package com.vulcanforge.mortal_retribution.common.skilltrees;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.vulcanforge.mortal_retribution.common.entities.player.PlayerData;
import com.vulcanforge.mortal_retribution.common.spells.SpellEngine;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.puffish.skillsmod.api.SkillsAPI;
import net.puffish.skillsmod.api.json.JsonElement;
import net.puffish.skillsmod.api.reward.Reward;
import net.puffish.skillsmod.api.reward.RewardConfigContext;
import net.puffish.skillsmod.api.reward.RewardDisposeContext;
import net.puffish.skillsmod.api.reward.RewardUpdateContext;
import net.puffish.skillsmod.api.util.Problem;
import net.puffish.skillsmod.api.util.Result;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static com.vulcanforge.mortal_retribution.MortalRetribution.MODID;
import static com.vulcanforge.mortal_retribution.common.registration.AttachmentRegistration.PLAYER_DATA;

public class SpellReward implements Reward {

    public static final Identifier ID = Identifier.fromNamespaceAndPath(MODID,"spell_unlock");

    public static void register() {

        SkillsAPI.registerReward(ID,SpellReward::parse );


        System.out.println("ID: " + ID);


    }

    private final List<Identifier> spells;
    private SpellReward(List<Identifier> spells) {
        this.spells = spells;

    }

    private static Result<SpellReward, Problem> parse(RewardConfigContext context) {

        System.out.println("Parsing Json!");
        Optional<JsonElement> jsonElement = context.getData().getSuccess();

        if (jsonElement.isPresent()) {

            System.out.println("Element Present: " + jsonElement.toString());
           return parse(jsonElement.get().getAsObject().getSuccess().get().getJson());





        }

        return Result.failure( context.getData().getFailure().get());


    }

    private static Result<SpellReward, Problem> parse(JsonObject object) {
        var problems = new ArrayList<Problem>();

        ArrayList<Identifier> spells = new ArrayList<>();
        JsonArray containers = object.getAsJsonArray("containers");


        for (com.google.gson.JsonElement containerelement : containers) {
            JsonObject container = containerelement.getAsJsonObject();


            JsonArray spellIds = container.getAsJsonArray("spell_ids");

            for (com.google.gson.JsonElement spellEl : spellIds) {
                System.out.println("Spell: " + spellEl);
                String spellId = spellEl.getAsString();
                Identifier spellident = Identifier.parse(spellId);
                System.out.println("ID of Spell: " + spellident);
                spells.add(spellident);
            }

        }





return Result.success(new SpellReward(spells));
    }






    @Override
    public void update(RewardUpdateContext rewardUpdateContext) {


        int count = rewardUpdateContext.getCount();
        ServerPlayer player = rewardUpdateContext.getPlayer();

      PlayerData data = player.getData(PLAYER_DATA);

      if (spells.isEmpty()) {return;}



      if (count > 0) {

          System.out.println("Count: " + count);

          for (Identifier spell : spells) {


              SpellEngine.addSpellToSpellbook(spell, player);

          }


      } else {


          for (Identifier spell : spells) {


              SpellEngine.removeSpellFromSpellbook(spell, player);
          }

      }
    }

    @Override
    public void dispose(RewardDisposeContext rewardDisposeContext) {

    }


}
