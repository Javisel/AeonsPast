package com.vulcanforge.mortal_retribution.client.gui;

import com.vulcanforge.mortal_retribution.common.registration.SpellRegistration;
import com.vulcanforge.mortal_retribution.common.spells.Spell;
import net.minecraft.client.DeltaTracker;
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

}
