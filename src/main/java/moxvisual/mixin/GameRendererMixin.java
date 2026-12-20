package moxvisual.mixin;

import moxvisual.Zoom;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameRenderer.class)
public class GameRendererMixin {
    // В Minecraft 1.21.4 getFov возвращает float. Любая ошибка внутри перехватывается, чтобы игра не падала.
    @Inject(method = "getFov", at = @At("RETURN"), cancellable = true)
    private void moxZoom(Camera camera, float tickDelta, boolean changingFov, CallbackInfoReturnable<Float> cir) {
        try {
            if (changingFov) {
                float base = cir.getReturnValue();
                cir.setReturnValue((float) Zoom.fov(base));
            }
        } catch (Throwable ignored) {
            // зум просто не применится
        }
    }
}
