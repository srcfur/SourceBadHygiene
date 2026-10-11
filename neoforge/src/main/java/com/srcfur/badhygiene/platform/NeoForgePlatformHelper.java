package com.srcfur.badhygiene.platform;

import com.srcfur.badhygiene.platform.services.IPlatformHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.FMLLoader;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.transaction.Transaction;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;

public class NeoForgePlatformHelper implements IPlatformHelper {

    @Override
    public String getPlatformName() {

        return "NeoForge";
    }

    @Override
    public boolean isModLoaded(String modId) {

        return ModList.get().isLoaded(modId);
    }

    @Override
    public int insertInto(Level level, BlockPos pos, Direction side, int amount) {
        try (Transaction tx = Transaction.openRoot()){
            var energy = level.getCapability(Capabilities.Energy.BLOCK, pos, side);
            if(energy == null){
                return 0;
            }
            int moved = energy.insert(amount, tx);
            if(moved > 0) tx.commit();
            return moved;
        }
    }

    @Override
    public boolean isDevelopmentEnvironment() {

        return !FMLLoader.getCurrent().isProduction();
    }
}