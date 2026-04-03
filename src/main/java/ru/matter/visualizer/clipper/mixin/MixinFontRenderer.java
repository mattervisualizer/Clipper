package ru.matter.visualizer.clipper.mixin;

import net.minecraft.client.gui.FontRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.matter.visualizer.clipper.ClipContext;

@Mixin(FontRenderer.class)
public abstract class MixinFontRenderer {

    @Inject(method = "drawString(Ljava/lang/String;FFIZ)I", at = @At("HEAD"))
    private void clipper$beforeDrawString(String text, float x, float y, int color, boolean shadow, CallbackInfoReturnable<Integer> cir) {
        ClipContext.beforeTextDraw(text, x, (FontRenderer)(Object)this);
    }

    @Inject(method = "drawString(Ljava/lang/String;FFIZ)I", at = @At("RETURN"))
    private void clipper$afterDrawString(String text, float x, float y, int color, boolean shadow, CallbackInfoReturnable<Integer> cir) {
        ClipContext.afterTextDraw();
    }
}