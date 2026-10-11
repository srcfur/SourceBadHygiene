package com.srcfur.badhygiene.mixin;

import com.srcfur.badhygiene.BadHygieneConstants;
import com.srcfur.badhygiene.block.SepticFurnaceBlock;
import com.srcfur.badhygiene.block.entity.SepticFurnaceBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SepticFurnaceBlock.class)
public class SepticFurnaceEntityExtension {
    @Inject(method = "onPlace", at = @At("HEAD"))
    private void NFonPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston, CallbackInfo ci) {
        level.invalidateCapabilities(pos);
    }
}
