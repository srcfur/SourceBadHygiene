package com.srcfur.badhygiene.mixin;

import com.srcfur.badhygiene.client.BadHygieneAvatarAccess;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(AvatarRenderState.class)
public class AvatarRenderStateMixin implements BadHygieneAvatarAccess {
    @Unique
    private boolean urineOnLegs;

    @Override public boolean HasUrineOnLegs() { return urineOnLegs; }
    @Override public void SetHasUrineOnLegs(boolean v) { urineOnLegs = v; }
}