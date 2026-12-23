package com.lowrender.mixin;

import com.lowrender.LowRender;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(targets = "net.caffeinemc.mods.sodium.client.render.chunk.RenderSection", remap = false)
public abstract class RenderSectionMixin {
    @Shadow(remap = false)
    public abstract int getChunkX();

    @Shadow(remap = false)
    public abstract int getChunkZ();

    // Sodium draws a section only if its flags say there is something to draw
    @Inject(method = "getFlags", at = @At("HEAD"), cancellable = true, remap = false)
    private void lowrender$hideFar(CallbackInfoReturnable<Integer> cir) {
        if (LowRender.isHidden(this.getChunkX(), this.getChunkZ())) {
            cir.setReturnValue(0);
        }
    }
}
