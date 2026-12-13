package com.srcfur.badhygiene.compat.toughasnails;

import com.srcfur.badhygiene.BadHygieneCommon;
import com.srcfur.badhygiene.api.AbstractHygienePlayer;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import toughasnails.api.thirst.IThirst;
import toughasnails.api.thirst.ThirstHelper;
import toughasnails.init.ModConfig;
import toughasnails.thirst.ThirstHandler;

@Mixin(ThirstHandler.class)
public class ThirstHandlerMixin {
    @Inject(method="onPlayerTick", at=@At("HEAD"))
    private static void onPlayerTick(Player player, CallbackInfo ci) {
        if(ModConfig.thirst.enableThirst && !player.level().isClientSide()){
            IThirst thirst = ThirstHelper.getThirst(player);
            double exhaustionThreshold = ModConfig.thirst.thirstExhaustionThreshold;
            if ((double)thirst.getExhaustion() > exhaustionThreshold) {
                thirst.addExhaustion((float)(-exhaustionThreshold));
                AbstractHygienePlayer hygiene = BadHygieneCommon.API.getHygienePlayer(player);
                hygiene.setBladder(hygiene.getBladder() + 1);
            }
        }
    }
}
