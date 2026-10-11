package com.srcfur.badhygiene.item;

import com.srcfur.badhygiene.BadHygieneConstants;
import com.srcfur.badhygiene.block.BadHygieneBlocks;
import com.srcfur.srclib.utility.BlockHelper;
import com.srcfur.srclib.utility.ItemHelper;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Supplier;

public class BadHygieneItems {
    public static ItemHelper<Item> Biowaste = createHelper("biowaste", ()->new Item(ezKey("biowaste").stacksTo(64)));
    public static ItemHelper<Item> Detergent = createHelper("detergent", ()->new Item(ezKey("detergent").stacksTo(64)));;
    public static ItemHelper<Item> Latrine = createHelper("wooden_latrine", ()->new BlockItem(BadHygieneBlocks.Latrine.get(), ezKey("wooden_latrine").stacksTo(64)));
    public static ItemHelper<BlockItem> Toilet = createHelper("toilet", ()->new BlockItem(BadHygieneBlocks.Toilet.get(), ezKey("toilet").stacksTo(64)));;
    public static ItemHelper<BlockItem> WashingMachine = createHelper("washing_machine", ()->new BlockItem(BadHygieneBlocks.WashingMachine.get(), ezKey("washing_machine").stacksTo(64)));;

    public static ItemHelper<BlockItem> SewagePipe = createHelper("sewage_pipe", ()->new BlockItem(BadHygieneBlocks.SewagePipe.get(), ezKey("sewage_pipe")));
    public static ItemHelper<BlockItem> SepticTank = createHelper("septic_tank", ()->new BlockItem(BadHygieneBlocks.SepticTank.get(), ezKey("septic_tank")));
    public static ItemHelper<BlockItem> SepticFurnace = createHelper("septic_furnace", ()->new BlockItem(BadHygieneBlocks.SepticFurnace.get(), ezKey("septic_furnace")));

    private static Item.Properties ezKey(String Name){
        return new Item.Properties().setId(ResourceKey.create(BuiltInRegistries.ITEM.key(), Identifier.fromNamespaceAndPath(BadHygieneConstants.MOD_ID, Name)));
    }
    private static <T extends Item> ItemHelper<T> createHelper(String name, Supplier<T> supplier){
        return new ItemHelper<>(Identifier.fromNamespaceAndPath(BadHygieneConstants.MOD_ID, name), supplier);
    }
}
