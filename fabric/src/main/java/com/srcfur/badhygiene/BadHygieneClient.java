package com.srcfur.badhygiene;

import com.srcfur.badhygiene.client.BadHygieneScreens;
import com.srcfur.badhygiene.client.UrineLegsOverlayLayer;
import com.srcfur.badhygiene.client.WashingMachineScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityRenderLayerRegistrationCallback;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;

public class BadHygieneClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        MenuScreens.register(BadHygieneScreens.WashingMachineMenu, WashingMachineScreen::new);
        LivingEntityRenderLayerRegistrationCallback.EVENT.register(
                (entityType, renderer, helper, context) -> {
                    if (renderer instanceof AvatarRenderer<?> avatarRenderer) {
                        helper.register(new UrineLegsOverlayLayer(avatarRenderer));
                    }
                });
    }
}
