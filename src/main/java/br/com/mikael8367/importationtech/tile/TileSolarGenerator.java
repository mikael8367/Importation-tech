package br.com.mikael8367.importationtech.tile;

import br.com.mikael8367.importationtech.MekanismEnergyCapabilities;
import mekanism.api.energy.IStrictEnergyOutputter;
import mekanism.api.energy.IStrictEnergyStorage;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ITickable;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.energy.IEnergyStorage;

/** Simple daylight generator: 10 J/t in direct sky light, bounded storage and output. */
public class TileSolarGenerator extends TileEntity implements ITickable, IStrictEnergyOutputter, IStrictEnergyStorage {
    private static final double CAPACITY = 10000.0D;
    private static final double GENERATION_PER_TICK = 10.0D;
    private static final double FE_PER_JOULE = 0.4D;
    private static final int MAX_FE_OUTPUT = 20;
    private double energy;

    private final IEnergyStorage forgeEnergy = new IEnergyStorage() {
        @Override public int receiveEnergy(int maxReceive, boolean simulate) { return 0; }
        @Override public int extractEnergy(int maxExtract, boolean simulate) {
            if (maxExtract <= 0) return 0;
            int available = (int)Math.floor(energy * FE_PER_JOULE);
            int amount = Math.min(Math.min(maxExtract, MAX_FE_OUTPUT), available);
            if (!simulate && amount > 0) pullEnergy(null, amount / FE_PER_JOULE, false);
            return amount;
        }
        @Override public int getEnergyStored() { return (int)Math.floor(energy * FE_PER_JOULE); }
        @Override public int getMaxEnergyStored() { return (int)Math.floor(CAPACITY * FE_PER_JOULE); }
        @Override public boolean canExtract() { return energy > 0.0D; }
        @Override public boolean canReceive() { return false; }
    };

    @Override public void update() {
        if (world == null || world.isRemote || energy >= CAPACITY) return;
        if (world.isDaytime() && world.canSeeSky(pos.up()) && world.getLight(pos.up()) >= 12) {
            energy = Math.min(CAPACITY, energy + GENERATION_PER_TICK);
            markDirty();
        }
    }

    @Override public double pullEnergy(EnumFacing side, double amount, boolean simulate) {
        if (amount <= 0.0D || Double.isNaN(amount)) return 0.0D;
        double extracted = Math.min(amount, energy);
        if (!simulate && extracted > 0.0D) { energy -= extracted; markDirty(); }
        return extracted;
    }
    @Override public boolean canOutputEnergy(EnumFacing side) { return energy > 0.0D; }
    @Override public double getEnergy() { return energy; }
    @Override public void setEnergy(double value) {
        energy = Double.isNaN(value) ? 0.0D : Math.max(0.0D, Math.min(CAPACITY, value));
        markDirty();
    }
    @Override public double getMaxEnergy() { return CAPACITY; }
    public int getStoredJoules() { return (int)Math.floor(energy); }
    public int getCapacityJoules() { return (int)CAPACITY; }

    @Override public NBTTagCompound writeToNBT(NBTTagCompound tag) {
        super.writeToNBT(tag); tag.setDouble("energyJoules", energy); return tag;
    }
    @Override public void readFromNBT(NBTTagCompound tag) {
        super.readFromNBT(tag); double saved=tag.getDouble("energyJoules");
        energy=Double.isNaN(saved)?0.0D:Math.max(0.0D,Math.min(CAPACITY,saved));
    }

    @Override public boolean hasCapability(Capability<?> capability, EnumFacing side) {
        return capability == CapabilityEnergy.ENERGY
                || capability == MekanismEnergyCapabilities.ENERGY_OUTPUTTER
                || super.hasCapability(capability, side);
    }
    @SuppressWarnings("unchecked")
    @Override public <T> T getCapability(Capability<T> capability, EnumFacing side) {
        if (capability == CapabilityEnergy.ENERGY) return (T)forgeEnergy;
        if (capability == MekanismEnergyCapabilities.ENERGY_OUTPUTTER) return (T)this;
        return super.getCapability(capability, side);
    }
}
