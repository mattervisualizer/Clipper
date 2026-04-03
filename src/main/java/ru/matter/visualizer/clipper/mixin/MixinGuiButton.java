package ru.matter.visualizer.clipper.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.matter.visualizer.clipper.ClipContext;

@Mixin(GuiButton.class)
public abstract class MixinGuiButton {

    @Shadow public int x;
    @Shadow public int y;
    @Shadow public int width;
    @Shadow public int height;
    @Shadow public String displayString;

    @Inject(method = "drawButton", at = @At("HEAD"))
    private void clipper$drawButtonHead(Minecraft mc, int mouseX, int mouseY, float partialTicks, CallbackInfo ci) {
        if (width > 24 && displayString != null && !displayString.isEmpty()) {
            ClipContext.enterButton(x, y, width, height, displayString, mc);
        }
    }

    @Inject(method = "drawButton", at = @At("RETURN"))
    private void clipper$drawButtonReturn(Minecraft mc, int mouseX, int mouseY, float partialTicks, CallbackInfo ci) {
        ClipContext.exitButton();
    }
}