package ru.matter.visualizer.clipper;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;

public class ClipContext {

    private static final int PADDING = 6;
    private static final double SCROLL_SPEED = 20.0;
    private static final long PAUSE_MS = 1200;

    private static boolean insideButton = false;
    private static int btnX, btnY, btnW, btnH;
    private static String btnText;
    private static Minecraft mc;
    private static boolean scissorActive = false;
    private static float translateDelta = 0;

    public static void enterButton(int x, int y, int w, int h, String text, Minecraft minecraft) {
        insideButton = true;
        btnX = x;
        btnY = y;
        btnW = w;
        btnH = h;
        btnText = text;
        mc = minecraft;
    }

    public static void exitButton() {
        insideButton = false;
        btnText = null;
    }

    public static boolean isInsideButton() {
        return insideButton;
    }

    public static void beforeTextDraw(String text, float x, FontRenderer fr) {
        if (!insideButton || mc == null) return;

        int maxTextWidth = btnW - PADDING * 2;
        int textWidth = fr.getStringWidth(text);

        if (textWidth <= maxTextWidth) return;

        int overflow = textWidth - maxTextWidth;
        float scrollOffset = computeScrollOffset(overflow);

        int scaleFactor = computeScaleFactor(mc);

        GL11.glEnable(GL11.GL_SCISSOR_TEST);
        GL11.glScissor(
                (btnX + PADDING) * scaleFactor,
                mc.displayHeight - (btnY + btnH) * scaleFactor,
                maxTextWidth * scaleFactor,
                btnH * scaleFactor
        );

        float targetX = btnX + PADDING - scrollOffset;
        translateDelta = targetX - x;
        GlStateManager.translate(translateDelta, 0, 0);

        scissorActive = true;
    }

    public static void afterTextDraw() {
        if (scissorActive) {
            GlStateManager.translate(-translateDelta, 0, 0);
            GL11.glDisable(GL11.GL_SCISSOR_TEST);
            scissorActive = false;
            translateDelta = 0;
        }
    }

    private static float computeScrollOffset(int overflow) {
        double scrollDuration = overflow / SCROLL_SPEED;
        double cycleLength = scrollDuration * 2 + PAUSE_MS * 2 / 1000.0;
        double phase = ((System.currentTimeMillis() % (long)(cycleLength * 1000)) / 1000.0);

        double p1 = PAUSE_MS / 1000.0;
        double p2 = p1 + scrollDuration;
        double p3 = p2 + PAUSE_MS / 1000.0;

        int scrollOffset;
        if (phase < p1) {
            scrollOffset = 0;
        } else if (phase < p2) {
            scrollOffset = (int)((phase - p1) * SCROLL_SPEED);
        } else if (phase < p3) {
            scrollOffset = overflow;
        } else {
            scrollOffset = overflow - (int)((phase - p3) * SCROLL_SPEED);
        }
        return Math.max(0, Math.min(scrollOffset, overflow));
    }

    private static int computeScaleFactor(Minecraft mc) {
        int scale = mc.gameSettings.guiScale;
        if (scale == 0) {
            scale = 1000;
            while (scale > 1 && (mc.displayWidth / scale < 320 || mc.displayHeight / scale < 240)) {
                scale--;
            }
        }
        while (mc.displayWidth / scale < 320 || mc.displayHeight / scale < 240) {
            scale--;
        }
        return Math.max(1, scale);
    }
}