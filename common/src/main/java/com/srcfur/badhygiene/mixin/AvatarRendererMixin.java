package com.srcfur.badhygiene.mixin;

import com.srcfur.badhygiene.BadHygieneCommon;
import com.srcfur.badhygiene.client.BadHygieneAvatarAccess;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AvatarRenderer.class)
public class AvatarRendererMixin {
    @Inject(
            method = "extractRenderState(Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V",
            at = @At("TAIL"))
    private void badhygiene$extract(Avatar avatar, AvatarRenderState state, float partialTick, CallbackInfo ci) {
        if(avatar instanceof Player){
            Player plr = (Player) avatar;
            if(BadHygieneCommon.API.getHygienePlayer(plr).getHasBladderStain()){
                ((BadHygieneAvatarAccess)state).SetHasUrineOnLegs(true);
                return;
            }
        }

        ((BadHygieneAvatarAccess)state).SetHasUrineOnLegs(false);
    }
}