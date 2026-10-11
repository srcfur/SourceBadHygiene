package com.srcfur.badhygiene;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public class BadHygieneEnergyStorage {
    private long energy;
    private final long capacity, maxInsert, maxExtract;
    private final Runnable onChanged;

    public BadHygieneEnergyStorage(long capacity, long maxInsert, long maxExtract, Runnable onChanged) {
        this.capacity = capacity; this.maxInsert = maxInsert;
        this.maxExtract = maxExtract; this.onChanged = onChanged;
    }

    public long insert(long amount, boolean simulate) {
        long accepted = Math.min(Math.min(amount, maxInsert), capacity - energy);
        if (!simulate && accepted > 0) { energy += accepted; onChanged.run(); }
        return accepted;
    }

    public long extract(long amount, boolean simulate) {
        long out = Math.min(Math.min(amount, maxExtract), energy);
        if (!simulate && out > 0) { energy -= out; onChanged.run(); }
        return out;
    }

    public long getAmount()   { return energy; }
    public long getCapacity() { return capacity; }
    public boolean canInsert()  { return maxInsert > 0; }
    public boolean canExtract() { return maxExtract > 0; }

    public void save(ValueOutput tag) { tag.putLong("Energy", energy); }
    public void load(ValueInput tag) { tag.getLong("Energy").ifPresent(e-> energy = e); }

    public void setAmountUnchecked(Long snapshot) {
        energy = snapshot;
    }
}
