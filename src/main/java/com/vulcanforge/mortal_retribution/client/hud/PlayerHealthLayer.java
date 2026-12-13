package com.vulcanforge.heroesofavalon.client.hud;

import com.vulcanforge.heroesofavalon.MortalRetribution;
import com.vulcanforge.heroesofavalon.common.registration.AttributeRegistration;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.client.gui.HudLayer;
import org.joml.Matrix3x2fStack;

import java.awt.*;


public class PlayerHealthLayer implements HudLayer {

    private static final Identifier HEALTH_BAR_TEXTURES = Identifier.fromNamespaceAndPath(MortalRetribution.MODID, "textures/gui/healthbar.png");

    private final int BAR_WIDTH = 81;
    private final int BAR_HEIGHT = 8;
    private final float BAR_TEXTURE_WIDTH = 180;
    private final float BAR_TEXTURE_HEIGHT = 8;
    private final int FILLED_BAR_WIDTH = 79;
    private final int FILLED_BAR_HEIGHT = 6;
    private final float FILLED_BAR_OFFSET_X = 1;
    private final float FILLED_BAR_OFFSET_Y = 8;
    private final float FILL_OFFSET_U = 1;
    private final float HEALTH_FILL_OFFSET_V = 8;
    private final float FILL_BAR_TEXTURE_WIDTH = 178;
    private final float FILL_BAR_TEXTURE_HEIGHT = 6;
    private final float WITHER_ICON_U = 183;
    private final float WITHER_ICON_V = 1;
    private final float WITHER_ICON_WIDTH = 9;
    private final float WITHER_ICON_HEIGHT = 9;
    Minecraft minecraft = Minecraft.getInstance();
    Player player = minecraft.player;
    private float lasthealth;
    private float healthBlinkTime;

    @Override
    public void render(GuiGraphicsExtractor guiGraphics) {

        Matrix3x2fStack mStack = guiGraphics.pose();
        mStack.pushMatrix();
        if (guiGraphics.partialTicks() == 0) {

            lasthealth = player.getHealth();
            System.out.println("Last Health: " + lasthealth);
        }
        if (guiGraphics.partialTicks() == 20) {

            System.out.println("Next health: " + player.getHealth());

        }




        minecraft = Minecraft.getInstance();
        player = minecraft.player;
        lasthealth = player.getHealth();
        if (player.isCreative()) {

            return;
        }
        float lastHealthTime = 0;
        float healthBlinkTime = guiGraphics.partialTicks() + 20;


        float currentHealth = player.getHealth();
        float maxHealth = player.getMaxHealth();

        float healthPercent = currentHealth / maxHealth;


        boolean highlight = false;


        if (lasthealth < currentHealth) {

            if (lasthealth + player.getAttributeValue(AttributeRegistration.HEALTH_REGENERATION) < currentHealth) {

                highlight = true;

            }


        }

        if (lasthealth > currentHealth) {

            highlight = true;


        }


        float width = guiGraphics.guiWidth();
        float height = guiGraphics.guiHeight();
        float x = width / 2 - 91;
        float y = height - (30 + BAR_HEIGHT);


        guiGraphics.blit(
                GuiPipeline.TEXTURED,
                HEALTH_BAR_TEXTURES,
                (int) x, (int) y,
                0f, 0f,
                BAR_WIDTH, BAR_HEIGHT,
                256, 256
        );

        guiGraphics.blit(
                GuiPipeline.TEXTURED,
                HEALTH_BAR_TEXTURES,
                (int) x + 1, (int) y + 1,
                1f, 8f,
                (int) (FILLED_BAR_WIDTH * healthPercent),
                FILLED_BAR_HEIGHT,
                256, 256
        );

        String healthdata = Math.round (currentHealth) + "/" + (int) (maxHealth);



        int stringx = (int) ((x) + BAR_WIDTH / 2);
        int stringy = (int) ((y) - (BAR_HEIGHT - 8));

        guiGraphics.centeredText(minecraft.font,healthdata,stringx,stringy, Color.WHITE.getRGB());




        mStack.popMatrix();


    }


}
