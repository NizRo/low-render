package com.lowrender.mixin;

import com.lowrender.LowRender;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.chunk.LevelChunk;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LevelChunk.class)
public abstract class LevelChunkMixin {
    // Client only: block entities outside the radius stop ticking,
    // so they also disappear from the F3 pie chart
    @Inject(method = "isTicking", at = @At("HEAD"), cancellable = true)
    private void lowrender$skipFar(BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
        if (((LevelChunk) (Object) this).getLevel() instanceof ClientLevel
                && LowRender.isHidden(pos.getX() >> 4, pos.getZ() >> 4)) {
            cir.setReturnValue(false);
        }
    }
}
