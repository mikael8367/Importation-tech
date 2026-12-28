package br.com.mikael8367.importationtech.tile;

import br.com.mikael8367.importationtech.MekanismEnergyCapabilities;

import mekanism.api.energy.IStrictEnergyOutputter;
import mekanism.api.energy.IStrictEnergyStorage;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ITickable;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.ItemStackHandler;

public class TileGenerator extends TileEntity implements ITickable, IStrictEnergyOutputter, IStrictEnergyStorage {
    private final Item coalBlockItem = Item.getItemFromBlock(Blocks.COAL_BLOCK);
    private final ItemStackHandler inv = new ItemStackHandler(1) {
        @Override
        protected void onContentsChanged(int slot) {
            markDirty();
        }

        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            return slot == 0 && !stack.isEmpty()
                    && (stack.getItem() == Items.COAL || stack.getItem() == coalBlockItem);
        }
    };

    // Mekanism Joules are authoritative; Forge Energy remains a compatibility wrapper.
    private static final double MAX_ENERGY = 50000.0D;
    private static final double FE_TO_JOULES = 2.5D;
    private static final double MAX_FE_OUTPUT = 100.0D;
    private double energyJoules = 0.0D;
    private final IEnergyStorage energyCapability = new IEnergyStorage() {
        @Override
        public int receiveEnergy(int max, boolean simulate) {
            return 0;
        }

        @Override
        public int extractEnergy(int max, boolean simulate) {
            if (max <= 0) return 0;
            int requested = (int) Math.min(max, MAX_FE_OUTPUT);
            int wholeFeAvailable = (int) Math.floor(energyJoules / FE_TO_JOULES);
            int extractedFe = Math.min(requested, wholeFeAvailable);
            if (extractedFe <= 0) return 0;
            pullEnergy(null, extractedFe * FE_TO_JOULES, simulate);
            return extractedFe;
        }

        @Override
        public int getEnergyStored() {
            return (int) Math.floor(energyJoules / FE_TO_JOULES);
        }

        @Override
        public int getMaxEnergyStored() {
            return (int) Math.floor(MAX_ENERGY / FE_TO_JOULES);
        }

        @Override
        public boolean canExtract() {
            return energyJoules > 0.0D;
        }

        @Override
        public boolean canReceive() {
            return false;
        }
    };
    private int burn = 0;
    private int maxBurn = 0;

    public ItemStackHandler getInventory() { return inv; }
    public boolean isFuel(ItemStack stack) { return !stack.isEmpty() && (stack.getItem() == Items.COAL || stack.getItem() == coalBlockItem); }
    public int getEnergyFe() { return (int) Math.floor(energyJoules / FE_TO_JOULES); }
    public int getMaxEnergyFe() { return (int) Math.floor(MAX_ENERGY / FE_TO_JOULES); }
    public int getBurnTime() { return burn; }
    public int getMaxBurnTime() { return maxBurn; }

    @Override
    public void update() {
        if (world.isRemote) return;
        if (burn <= 0 && energyJoules < MAX_ENERGY && !inv.getStackInSlot(0).isEmpty()) {
            ItemStack fuel = inv.getStackInSlot(0);
            int ticks = fuel.getItem() == Items.COAL ? 1600
                    : fuel.getItem() == coalBlockItem ? 16000 : 0;
            if (ticks > 0) {
                inv.extractItem(0, 1, false);
                burn = maxBurn = ticks;
            }
        }
        if (burn > 0 && energyJoules < MAX_ENERGY) {
            burn--;
            energyJoules = Math.min(MAX_ENERGY, energyJoules + 50.0D);
            markDirty();
        }
    }

    @Override
    public double pullEnergy(EnumFacing side, double amount, boolean simulate) {
        if (amount <= 0.0D || Double.isNaN(amount)) return 0.0D;
        double extracted = Math.min(amount, energyJoules);
        if (!simulate && extracted > 0.0D) {
            energyJoules -= extracted;
            markDirty();
        }
        return extracted;
    }

    @Override
    public boolean canOutputEnergy(EnumFacing side) {
        return energyJoules > 0.0D;
    }

    @Override
    public double getEnergy() {
        return energyJoules;
    }

    @Override
    public void setEnergy(double energy) {
        energyJoules = Double.isNaN(energy) ? 0.0D : Math.max(0.0D, Math.min(MAX_ENERGY, energy));
        markDirty();
    }

    @Override
    public double getMaxEnergy() {
        return MAX_ENERGY;
    }

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound n) {
        super.writeToNBT(n);
        n.setTag("inv", inv.serializeNBT());
        n.setDouble("energyJoules", energyJoules);
        n.setInteger("burn", burn);
        n.setInteger("maxBurn", maxBurn);
        return n;
    }

    @Override
    public void readFromNBT(NBTTagCompound n) {
        super.readFromNBT(n);
        inv.deserializeNBT(n.getCompoundTag("inv"));
        // Migrate prototype saves, whose energy value was stored in Forge Energy.
        double savedEnergy = n.hasKey("energyJoules") ? n.getDouble("energyJoules")
                : n.getInteger("energy") * FE_TO_JOULES;
        energyJoules = Double.isNaN(savedEnergy) ? 0.0D : Math.max(0.0D, Math.min(MAX_ENERGY, savedEnergy));
        burn = Math.max(0, n.getInteger("burn"));
        maxBurn = Math.max(0, n.getInteger("maxBurn"));
    }

    @Override
    public boolean hasCapability(Capability<?> c, EnumFacing f) {
        return (c == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY && f != null)
                || c == CapabilityEnergy.ENERGY
                || c == MekanismEnergyCapabilities.ENERGY_OUTPUTTER
                || super.hasCapability(c, f);
    }

    @SuppressWarnings("unchecked")
    @Override
    public <T> T getCapability(Capability<T> c, EnumFacing f) {
        if (c == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) return (T) inv;
        if (c == CapabilityEnergy.ENERGY) return (T) energyCapability;
        if (c == MekanismEnergyCapabilities.ENERGY_OUTPUTTER) return (T) this;
        return super.getCapability(c, f);
    }
}
