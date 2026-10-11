package com.srcfur.badhygiene.block.entity;

import com.srcfur.badhygiene.BadHygieneConstants;
import com.srcfur.badhygiene.block.BadHygieneBlocks;
import com.srcfur.srclib.utility.BlockEntityHelper;
import com.srcfur.srclib.utility.BlockHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;
import java.util.function.BiFunction;

public class BadHygieneBlockEntities {
    public static BlockEntityHelper<AbstractToiletBlockEntity> Toilet = createHelper("toilet", ToiletBlockEntity::new, List.of(BadHygieneBlocks.Toilet, BadHygieneBlocks.Latrine));
    public static BlockEntityHelper<WashingMachineEntity> WashingMachine = createHelper("washing_machine", WashingMachineEntity::new, List.of(BadHygieneBlocks.WashingMachine));
    public static BlockEntityHelper<SepticFurnaceBlockEntity> SepticFurnace = createHelper("septic_furnace", SepticFurnaceBlockEntity::new, List.of(BadHygieneBlocks.SepticFurnace));
    private static <R extends BlockEntity> BlockEntityHelper<R> createHelper(String name, BiFunction<BlockPos, BlockState, R> factory, List<BlockHelper<?>> blocks){
        return new BlockEntityHelper<>(Identifier.fromNamespaceAndPath(BadHygieneConstants.MOD_ID, name), factory, blocks);
    }
}
