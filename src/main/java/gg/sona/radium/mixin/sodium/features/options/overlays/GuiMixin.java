package gg.sona.radium.mixin.sodium.features.options.overlays;

import net.caffeinemc.mods.sodium.client.SodiumClientMod;
import net.minecraft.client.gui.GuiIngame;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(GuiIngame.class)
public class GuiMixin {
    // Some 1.8.9 rendering mods replace/remove this call. Keep the
    // vignette override when the target is present, but don't fail startup
    // when another mod has changed GuiIngame#renderGameOverlay.
    @Redirect(
        method = "renderGameOverlay",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/Minecraft;func_71375_t()Z",
            remap = false
        ),
        require = 0
    )
    private boolean redirectFancyGraphicsVignette() {
        return SodiumClientMod.options().quality.enableVignette;
    }
}
