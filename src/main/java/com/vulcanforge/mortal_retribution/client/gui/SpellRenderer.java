package com.vulcanforge.mortal_retribution.client.gui;

import com.vulcanforge.mortal_retribution.client.gui.hud.AbilityRenderLayer;
import com.vulcanforge.mortal_retribution.common.registration.SpellRegistration;
import com.vulcanforge.mortal_retribution.common.spells.Spell;
import com.vulcanforge.mortal_retribution.common.spells.SpellEngine;
import com.vulcanforge.mortal_retribution.common.spells.SpellStack;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.Identifier;

import java.awt.*;

public class SpellRenderer {


    private static Object Syste;

    public  static void render(Spell spell, GuiGraphicsExtractor guiGraphics, int x, int y, DeltaTracker deltaTracker) {

       Identifier id = SpellRegistration.SPELL_REGISTRY.getKey(spell);

        Identifier stringkey = Identifier.fromNamespaceAndPath(id.getNamespace(),"textures/spell/" + id.getPath() + ".png");


         guiGraphics.pose().pushMatrix();

        guiGraphics.pose().scale(0.5f);


         guiGraphics.blit(

                RenderPipelines.GUI_TEXTURED,

                stringkey,

                (int) x*2, (int) y*2,

                0f, 0f,

                32, 32,

                32, 32

        );

        guiGraphics.pose().popMatrix();

    }

    public static void renderCooldownOverlay(Spell spell, GuiGraphicsExtractor guiGraphicsExtractor,int x, int y, DeltaTracker deltaTracker) {



        Minecraft minecraft = Minecraft.getInstance();

        SpellStack stack = SpellEngine.getOrCreateStack(minecraft.player,spell);

        float cooldown = stack.getCooldown() / spell.getDefaultCooldown();
        float recharge = stack.getRechargeTime() / spell.getDefaultChargetime();

        boolean userecharge = stack.getCharges() <1 && cooldown != 0;
        float use = userecharge ? cooldown: recharge;

        if (use == 0) {return;}

        int height = (int) (16 * use);
        int missingHeight = 16 - height;

        int drawY = (int) y + missingHeight;   // Shift screen Y down so bottom stays anchored at y + 16
        float textureV = 9F + missingHeight;   // Shift texture V down so it samples the bottom slice

      
        guiGraphicsExtractor.blit(RenderPipelines.GUI_TEXTURED,AbilityRenderLayer.ABILITY_BAR_TEXTURES,x,drawY,76f,textureV,16, (int)  height,256,256,0xFFFFFFFF);




    }

    public static void renderCostText(Spell spell, GuiGraphicsExtractor guiGraphicsExtractor, int x, int y) {



        float scale = 0.5f;
        int newx = (int) (x/scale);
        int newy = (int) (y/scale);
        guiGraphicsExtractor.pose().pushMatrix();
        guiGraphicsExtractor.pose().scale(scale);
        Minecraft minecraft = Minecraft.getInstance();

        SpellStack stack = SpellEngine.getOrCreateStack(minecraft.player,spell);
        String cost = String.format("%d",(int)spell.getCost(minecraft.player));

        guiGraphicsExtractor.centeredText(minecraft.font, cost, newx, newy, Color.WHITE.getRGB());

        guiGraphicsExtractor.pose().popMatrix();
    }

    public static void renderChargeText(Spell spell, GuiGraphicsExtractor guiGraphicsExtractor, int x, int y) {


    }


    public static void renderCooldownText(Spell spell, GuiGraphicsExtractor guiGraphicsExtractor,int x, int y) {


        Minecraft minecraft = Minecraft.getInstance();

        SpellStack stack = SpellEngine.getOrCreateStack(minecraft.player,spell);

        float c =  stack.getCooldown() /20f;

        if (stack.getCharges()<1) {

            c=stack.getRechargeTime();

        }



        if (c!=0) {


            String cd = c < 1 ?  String.format("%.1f",c/20) : String.format("%d",(int)c/20);

            guiGraphicsExtractor.centeredText(minecraft.font, cd, x, y, Color.BLACK.getRGB());

        }



    }



}
