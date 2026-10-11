package com.srcfur.badhygiene.energy;// neoforge
import com.srcfur.badhygiene.BadHygieneEnergyStorage;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import net.neoforged.neoforge.transfer.transaction.SnapshotJournal;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;

public class NeoEnergyAdapter extends SnapshotJournal<Long> implements EnergyHandler {
    private final BadHygieneEnergyStorage s;

    public NeoEnergyAdapter(BadHygieneEnergyStorage s) { this.s = s; }

    @Override
    public int insert(int amount, TransactionContext tx) {
        int accepted = (int) s.insert(amount, true);   // simulate first
        if (accepted > 0) {
            updateSnapshots(tx);                        // take a checkpoint
            s.insert(accepted, false);                  // then actually apply
        }
        return accepted;
    }

    @Override
    public int extract(int amount, TransactionContext tx) {
        int taken = (int) s.extract(amount, true);
        if (taken > 0) {
            updateSnapshots(tx);
            s.extract(taken, false);
        }
        return taken;
    }

    @Override public long getAmountAsLong()   { return s.getAmount(); }
    @Override public long getCapacityAsLong() { return s.getCapacity(); }
    @Override public int  getAmountAsInt()    { return (int) Math.min(s.getAmount(), Integer.MAX_VALUE); }
    @Override public int  getCapacityAsInt()  { return (int) Math.min(s.getCapacity(), Integer.MAX_VALUE); }

    // Transaction rollback support
    @Override protected Long createSnapshot() { return s.getAmount(); }
    @Override protected void revertToSnapshot(Long snapshot) { s.setAmountUnchecked(snapshot); }
}