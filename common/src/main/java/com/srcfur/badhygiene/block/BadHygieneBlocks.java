package com.srcfur.badhygiene.block;

import com.srcfur.badhygiene.BadHygieneConstants;
import com.srcfur.srclib.utility.BlockHelper;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Supplier;

public class BadHygieneBlocks {
    public static BlockHelper<ToiletBlock> Latrine = createHelper("wooden_latrine", ()->new ToiletBlock(ezKey("latrine").noOcclusion()));
    public static BlockHelper<ToiletBlock> Toilet = createHelper("toilet", ()->new ToiletBlock(ezKey("toilet").noOcclusion()));;
    public static BlockHelper<UrinePuddleBlock> UrinePuddle = createHelper("urine_puddle", ()->new UrinePuddleBlock(ezKey("urine_puddle").noOcclusion()));;
    public static BlockHelper<WashingMachineBlock> WashingMachine = createHelper("washing_machine", ()->new WashingMachineBlock(ezKey("washing_machine")));;
    public static BlockHelper<SewagePipeBlock> SewagePipe = createHelper("sewage_pipe", ()->new SewagePipeBlock(ezKey("sewage_pipe")));
    public static BlockHelper<SepticTankBlock> SepticTank = createHelper("septic_tank", ()-> new SepticTankBlock(ezKey("septic_tank")));
    public static BlockHelper<SepticFurnaceBlock> SepticFurnace = createHelper("septic_furnace", ()->new SepticFurnaceBlock(ezKey("septic_furnace")));

    private static BlockBehaviour.Properties ezKey(String Name){
        return BlockBehaviour.Properties.of().setId(ResourceKey.create(BuiltInRegistries.BLOCK.key(), Identifier.fromNamespaceAndPath(BadHygieneConstants.MOD_ID, Name)));
    }
    private static <T extends Block> BlockHelper<T> createHelper(String name, Supplier<T> supplier){
        return new BlockHelper<T>(Identifier.fromNamespaceAndPath(BadHygieneConstants.MOD_ID, name), supplier);
    }
}
