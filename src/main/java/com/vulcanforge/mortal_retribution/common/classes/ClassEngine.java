package com.vulcanforge.mortal_retribution.common.classes;

import com.cyberday1.neoorigins.api.NeoOriginsAPI;
import com.vulcanforge.mortal_retribution.common.registration.ClassRegistration;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;

public class ClassEngine {



    public static PlayerClass getPlayerClass(Player player) {




        PlayerClass playerClass = ClassRegistration.CLASS_REGISTRY.get(NeoOriginsAPI.getOrigin((ServerPlayer) player, Identifier.parse("neoorigins:class")).get()).get().value();






return playerClass;

    }





}
