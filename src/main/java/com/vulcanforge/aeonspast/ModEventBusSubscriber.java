package com.vulcanforge.aeonspast;

import com.vulcanforge.aeonspast.common.network.StackSyncHandler;
import com.vulcanforge.aeonspast.common.network.StackSyncMessage;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handlers.ServerPayloadHandler;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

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

}
