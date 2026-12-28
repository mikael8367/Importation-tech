package br.com.mikael8367.importationtech.tile;

import br.com.mikael8367.importationtech.MekanismEnergyCapabilities;

import br.com.mikael8367.importationtech.recipe.Recipes;
import br.com.mikael8367.importationtech.block.ModBlocks;
import mekanism.api.energy.IStrictEnergyAcceptor;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ITickable;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemStackHandler;

public class TileMachine extends TileEntity implements ITickable, IStrictEnergyAcceptor {
    private int progress = 0;
    protected final ItemStackHandler inventory = new ItemStackHandler(3) {
        @Override
        protected void onContentsChanged(int slot) {
            // Any real input edit starts a fresh processing cycle. This prevents
            // progress earned by one set of ingredients from carrying over.
            if ((slot == 0 || slot == 1) && progress != 0) progress = 0;
            markDirty();
        }
    };

    private final IItemHandler automationInventory = new IItemHandler() {
        @Override
        public int getSlots() {
            return inventory.getSlots();
        }

        @Override
        public ItemStack getStackInSlot(int slot) {
            return inventory.getStackInSlot(slot);
        }

        @Override
        public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
            if (!isItemValid(slot, stack)) return stack;
            return inventory.insertItem(slot, stack, simulate);
        }

        @Override
        public ItemStack extractItem(int slot, int amount, boolean simulate) {
            if (slot != 2) {
                return ItemStack.EMPTY;
            }
            return inventory.extractItem(slot, amount, simulate);
        }

        @Override
        public int getSlotLimit(int slot) {
            return inventory.getSlotLimit(slot);
        }

        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            ResourceLocation machineId = world == null ? null : world.getBlockState(pos).getBlock().getRegistryName();
            return Recipes.validInput(machineId, slot, stack);
        }
    };

    // Mekanism Joules are the source of truth. At Mekanism's default 2.5 J/FE,
    // this preserves the prototype's former 10,000 FE capacity and 80 FE/t input.
    private static final double MAX_ENERGY = 25000.0D;
    private static final double FE_TO_JOULES = 2.5D;
    private static final double MAX_FE_INPUT = 80.0D;
    private double energyJoules = 0.0D;
    private final IEnergyStorage energyCapability = new IEnergyStorage() {
        @Override
        public int receiveEnergy(int maxReceive, boolean simulate) {
            if (maxReceive <= 0) return 0;
            int requested = (int) Math.min(maxReceive, MAX_FE_INPUT);
            int wholeFeAvailable = (int) Math.floor((MAX_ENERGY - energyJoules) / FE_TO_JOULES);
            int acceptedFe = Math.min(requested, wholeFeAvailable);
            if (acceptedFe <= 0) return 0;
            acceptEnergy(null, acceptedFe * FE_TO_JOULES, simulate);
            return acceptedFe;
        }

        @Override
        public int extractEnergy(int maxExtract, boolean simulate) {
            return 0;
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
            return false;
        }

        @Override
        public boolean canReceive() {
            return energyJoules < MAX_ENERGY;
        }
    };
    public ItemStackHandler getInventory() { return inventory; }

    public boolean isValidInput(int slot, ItemStack stack) {
        ResourceLocation machineId = world == null ? null : world.getBlockState(pos).getBlock().getRegistryName();
        return Recipes.validInput(machineId, slot, stack);
    }

    public int getEnergyFe() { return (int) Math.floor(energyJoules / FE_TO_JOULES); }
    public int getMaxEnergyFe() { return (int) Math.floor(MAX_ENERGY / FE_TO_JOULES); }
    public int getProgress() { return progress; }

    public boolean isAlloyFurnace() {
        return world != null && ModBlocks.ALLOY_FURNACE.getRegistryName().equals(world.getBlockState(pos).getBlock().getRegistryName());
    }

    public int getInputSlot(ItemStack stack) {
        ResourceLocation machineId = world == null ? null : world.getBlockState(pos).getBlock().getRegistryName();
        if (Recipes.validInput(machineId, 0, stack)) return 0;
        if (Recipes.validInput(machineId, 1, stack)) return 1;
        return -1;
    }

    @Override
    public void update() {
        if (world.isRemote) return;
        ResourceLocation machineId = world.getBlockState(pos).getBlock().getRegistryName();
        ItemStack in = inventory.getStackInSlot(0);
        ItemStack result = Recipes.output(machineId, in, inventory.getStackInSlot(1));
        if (result.isEmpty() || energyJoules < 50.0D) {
            if (progress != 0) {
                progress = 0;
                markDirty();
            }
            return;
        }
        if (!inventory.getStackInSlot(2).isEmpty()
                && (!ItemStack.areItemsEqual(inventory.getStackInSlot(2), result)
                || inventory.getStackInSlot(2).getCount() + result.getCount()
                > inventory.getStackInSlot(2).getMaxStackSize())) return;
        boolean alloyRecipe = Recipes.isAlloyMachine(machineId);
        if (alloyRecipe && (in.getCount() < 2 || inventory.getStackInSlot(1).getCount() < 1)) return;
        progress++;
        energyJoules -= 50.0D;
        // Persist the updated energy and progress if the chunk is saved mid-cycle.
        markDirty();
        if (progress >= 40) {
            inventory.extractItem(0, alloyRecipe ? 2 : 1, false);
            if (alloyRecipe) inventory.extractItem(1, 1, false);
            inventory.insertItem(2, result, false);
            progress = 0;
            markDirty();
        }
    }

    @Override
    public double acceptEnergy(EnumFacing side, double amount, boolean simulate) {
        if (amount <= 0.0D || Double.isNaN(amount)) return 0.0D;
        double accepted = Math.min(amount, MAX_ENERGY - energyJoules);
        if (!simulate && accepted > 0.0D) {
            energyJoules += accepted;
            markDirty();
        }
        return accepted;
    }

    @Override
    public boolean canReceiveEnergy(EnumFacing side) {
        return energyJoules < MAX_ENERGY;
    }

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound n) {
        super.writeToNBT(n);
        n.setTag("inv", inventory.serializeNBT());
        n.setDouble("energyJoules", energyJoules);
        n.setInteger("progress", progress);
        return n;
    }

    @Override
    public void readFromNBT(NBTTagCompound n) {
        super.readFromNBT(n);
        inventory.deserializeNBT(n.getCompoundTag("inv"));
        // Migrate prototype saves, which stored this value as Forge Energy.
        double savedEnergy = n.hasKey("energyJoules") ? n.getDouble("energyJoules")
                : n.getInteger("energy") * FE_TO_JOULES;
        energyJoules = Double.isNaN(savedEnergy) ? 0.0D : Math.max(0.0D, Math.min(MAX_ENERGY, savedEnergy));
        progress = Math.max(0, Math.min(39, n.getInteger("progress")));
    }

    @Override
    public boolean hasCapability(Capability<?> c, EnumFacing f) {
        return (c == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY && f != null)
                || c == CapabilityEnergy.ENERGY
                || c == MekanismEnergyCapabilities.ENERGY_ACCEPTOR
                || super.hasCapability(c, f);
    }

    @SuppressWarnings("unchecked")
    @Override
    public <T> T getCapability(Capability<T> c, EnumFacing f) {
        if (c == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) return (T) automationInventory;
        if (c == CapabilityEnergy.ENERGY) return (T) energyCapability;
        if (c == MekanismEnergyCapabilities.ENERGY_ACCEPTOR) return (T) this;
        return super.getCapability(c, f);
    }
}
