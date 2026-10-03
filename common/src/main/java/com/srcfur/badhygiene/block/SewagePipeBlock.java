package com.srcfur.badhygiene.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.apache.commons.lang3.tuple.ImmutablePair;

import javax.swing.text.html.Option;
import java.util.HashSet;
import java.util.Optional;

public class SewagePipeBlock extends Block {
    private static final int MAX_SEARCH_DEPTH = 16;
    public SewagePipeBlock(Properties properties) {
        super(properties);
    }

    public static HashSet<ImmutablePair<BlockPos, BlockState>> SeakConnectBlock(Block block, Level level, BlockPos starting){
        HashSet<ImmutablePair<BlockPos, BlockState>> connected = new HashSet<>();
        RecursiveSearchForConnectedBlock(block, level, starting, new HashSet<>(), connected, 0);
        return connected;
    }
    private static void RecursiveSearchForConnectedBlock(Block search, Level level, BlockPos position, HashSet<BlockPos> visitedPositions, HashSet<ImmutablePair<BlockPos, BlockState>> found, int depth){
        if(depth >= MAX_SEARCH_DEPTH){
            return;
        }
        for (int i = 0; i < Direction.values().length; i++){
            Direction dir = Direction.values()[i];
            BlockPos newPos = position.offset(dir.getUnitVec3i());
            if(!visitedPositions.contains(newPos) && level.getBlockState(newPos).getBlock() instanceof SewagePipeBlock) {
                visitedPositions.add(newPos);
                RecursiveSearchForConnectedBlock(search, level, newPos, visitedPositions, found, depth + 1);
            }
            if(level.getBlockState(newPos).getBlock() == search){
                found.add(new ImmutablePair<>(newPos, level.getBlockState(newPos)));
            }
        }
    }
}
