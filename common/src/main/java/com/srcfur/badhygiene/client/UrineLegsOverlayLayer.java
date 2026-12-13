package com.srcfur.badhygiene.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.srcfur.badhygiene.BadHygieneConstants;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;

public class UrineLegsOverlayLayer extends RenderLayer<AvatarRenderState, PlayerModel> {
    private static final Identifier OVERLAY =
            Identifier.fromNamespaceAndPath(BadHygieneConstants.MOD_ID, "textures/entity/urine_overlay.png");

    public UrineLegsOverlayLayer(RenderLayerParent<AvatarRenderState, PlayerModel> parent) {
        super(parent);
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector collector, int lightCoords,
                       AvatarRenderState state, float yRot, float xRot) {
        if (state.isInvisible) return;
        if (!((BadHygieneAvatarAccess)state).HasUrineOnLegs()) return;

        collector.order(1).submitModel(
                getParentModel(),                          // already posed from the render state
                state,
                poseStack,
                RenderTypes.entityTranslucent(OVERLAY),    // alpha-blended
                lightCoords,
                OverlayTexture.NO_OVERLAY,
                -1,                                        // ARGB tint; use e.g. 0x80FFFFFF for 50% opacity overall
                null,                                      // no sprite
                state.outlineColor,
                null                                       // no crumbling overlay
        );
    }
}
