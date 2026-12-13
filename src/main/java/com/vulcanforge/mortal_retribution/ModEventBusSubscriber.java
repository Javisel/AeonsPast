package com.vulcanforge.mortal_retribution;

import com.vulcanforge.mortal_retribution.common.network.StackSyncHandler;
import com.vulcanforge.mortal_retribution.common.network.StackSyncMessage;
import com.vulcanforge.mortal_retribution.common.registration.SpellRegistration;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.neoforged.neoforge.registries.NewRegistryEvent;

@EventBusSubscriber()
public class ModEventBusSubscriber {


    @SubscribeEvent
    public static void register(final RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar("1");
        registrar.playToServer(
                StackSyncMessage.TYPE,
                StackSyncMessage.STREAM_CODEC,
                StackSyncHandler::handleDataOnMain

        );
    }

    @SubscribeEvent
public static void registerRegistries(NewRegistryEvent event) {


    event.register(SpellRegistration.SPELL_REGISTRY);


}

}