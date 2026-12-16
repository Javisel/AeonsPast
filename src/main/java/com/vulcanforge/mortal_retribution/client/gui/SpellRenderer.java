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

public class SpellRenderer {





    public  static void render(Spell spell, GuiGraphicsExtractor guiGraphics,int x, int y, DeltaTracker deltaTracker) {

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

        y=y+16;

        Minecraft minecraft = Minecraft.getInstance();

        SpellStack stack = SpellEngine.getOrCreateStack(minecraft.player,spell);

        float cooldown = stack.getRechargeTime() / spell.getDefaultChargetime();

        if (cooldown != 0) {
        guiGraphicsExtractor.blit(

                RenderPipelines.GUI_TEXTURED,

                AbilityRenderLayer.ABILITY_BAR_TEXTURES,

                (int) x, (int) y,

                76F, 9f,

                16, (int) (16 * cooldown),

                256, 256

        );

}





    }





}
