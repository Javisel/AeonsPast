package com.vulcanforge.aeonspast.client;

import com.mojang.datafixers.util.Either;
import com.vulcanforge.aeonspast.AeonsPast;
import com.vulcanforge.aeonspast.common.items.ItemEngine;
import com.vulcanforge.aeonspast.common.items.data.ItemRarity;
import com.vulcanforge.aeonspast.common.network.StackSyncMessage;
import com.vulcanforge.aeonspast.common.registration.DataComponentsRegistration;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RenderHudEvent;
import net.neoforged.neoforge.client.event.RenderHudLayerEvent;
import net.neoforged.neoforge.client.event.RenderTooltipEvent;
import net.neoforged.neoforge.client.event.lifecycle.ClientStoppedEvent;
import net.neoforged.neoforge.client.gui.HudLayer;
import net.neoforged.neoforge.client.gui.HudLayerManager;
import net.neoforged.neoforge.client.gui.VanillaHudLayers;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.List;

@EventBusSubscriber(Dist.CLIENT)
public class ClientEvents {



    @SubscribeEvent
    public static void initWeapon(RenderTooltipEvent.Pre event) {

        ItemStack stack = event.getItemStack();
        Item item = stack.getItem();
        if (ItemEngine.isRPGItem(stack) && !ItemEngine.isItemInit(stack)) {

            ClientPacketDistributor.sendToServer(new StackSyncMessage(1));
        }


    }

    @SubscribeEvent
    public static void tooltip(RenderTooltipEvent.GatherComponents event) {


        AeonsPast.LOGGER.debug("Hello from tooltip!");
        Player player = Minecraft.getInstance().player;
        ItemStack stack = event.getItemStack();
        Item item = stack.getItem();

        List<Either<FormattedText, TooltipComponent>> tooltips = event.getTooltipElements();

        if (ItemEngine.isRPGItem(stack)) {


            if (!ItemEngine.isItemInit(stack)) {


                event.getTooltipElements().clear();
                tooltips.add(Either.left(stack.getHoverName()));
                MutableComponent translate = Component.translatable("tooltip.sleepingitem.desc").withStyle(ChatFormatting.ITALIC).withStyle(ChatFormatting.RED);

                tooltips.add(Either.left(translate));
                ClientPacketDistributor.sendToServer(new StackSyncMessage(1));

            } else {



                if (ItemEngine.isWeapon(stack)) {

                    renderWeaponTooltip(tooltips, stack);


                }


            }


        }


    }



    public static void renderWeaponTooltip( List<Either<FormattedText, TooltipComponent>> tooltips, ItemStack stack) {




    }


    @SubscribeEvent

    public static void renderBarsEvent(RenderHudLayerEvent.Pre event) {

        if (event.getName().equals(VanillaHudLayers.PLAYER_HEALTH)) {

            event.setCanceled(true);
            AeonsPast.LOGGER.debug("Health Render Cancelled!");



        }




    }





}