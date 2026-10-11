package com.srcfur.badhygiene.block.entity;

import com.srcfur.badhygiene.BadHygieneEnergyStorage;
import com.srcfur.badhygiene.block.BadHygieneBlockProperties;
import com.srcfur.badhygiene.block.BadHygieneBlocks;
import com.srcfur.badhygiene.block.SepticFurnaceBlock;
import com.srcfur.badhygiene.platform.Services;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

import java.util.List;

public class SepticFurnaceBlockEntity extends BlockEntity {
    public SepticFurnaceBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(BadHygieneBlockEntities.SepticFurnace.getType(), worldPosition, blockState);
        energyStorage = new BadHygieneEnergyStorage(200, 20, 20, ()->{});
    }
    public BadHygieneEnergyStorage energyStorage;
    public int burnTime = 0;

    public static void tick(Level level, BlockPos pos, BlockState state, SepticFurnaceBlockEntity blockEntity) {
        if(blockEntity.burnTime > 0){
            List.of(Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST).forEach(direction -> {
                Services.PLATFORM.insertInto(level, pos.offset(direction.getUnitVec3i()), direction.getOpposite(), 20);
            });
            blockEntity.burnTime--;
        }else{
            BlockState septic = level.getBlockState(pos.below());
            if(septic.getBlock() == BadHygieneBlocks.SepticTank.get() && septic.getValue(BadHygieneBlockProperties.SEPTIC_USAGE) > 0){
                blockEntity.burnTime = 200;
                level.setBlockAndUpdate(pos.below(), septic.setValue(BadHygieneBlockProperties.SEPTIC_USAGE, septic.getValue(BadHygieneBlockProperties.SEPTIC_USAGE) - 1));
            }
        }
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        energyStorage.save(output);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        energyStorage.load(input);
    }
}
