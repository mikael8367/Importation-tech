package br.com.mikael8367.importationtech.tile;

import br.com.mikael8367.importationtech.recipe.Recipes;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ITickable;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.energy.EnergyStorage;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemStackHandler;

public class TileMachine extends TileEntity implements ITickable {
    protected final ItemStackHandler inventory = new ItemStackHandler(3) {
        @Override
        protected void onContentsChanged(int slot) {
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
            if (slot != 0 || !isItemValid(slot, stack)) {
                return stack;
            }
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
            if (slot != 0 || stack.isEmpty()) {
                return false;
            }
            ResourceLocation machineId = world == null ? null : world.getBlockState(pos).getBlock().getRegistryName();
            return !Recipes.output(machineId, stack).isEmpty();
        }
    };

    // The backing store supports internal consumption; the exposed capability is input-only.
    protected EnergyStorage energy = new EnergyStorage(10000, 80, 80);
    private final IEnergyStorage energyCapability = new IEnergyStorage() {
        @Override
        public int receiveEnergy(int maxReceive, boolean simulate) {
            int received = energy.receiveEnergy(maxReceive, simulate);
            if (!simulate && received > 0) {
                markDirty();
            }
            return received;
        }

        @Override
        public int extractEnergy(int maxExtract, boolean simulate) {
            return 0;
        }

        @Override
        public int getEnergyStored() {
            return energy.getEnergyStored();
        }

        @Override
        public int getMaxEnergyStored() {
            return energy.getMaxEnergyStored();
        }

        @Override
        public boolean canExtract() {
            return false;
        }

        @Override
        public boolean canReceive() {
            return energy.canReceive();
        }
    };
    private int progress = 0;

    @Override
    public void update() {
        if (world.isRemote) return;
        ResourceLocation machineId = world.getBlockState(pos).getBlock().getRegistryName();
        ItemStack in = inventory.getStackInSlot(0);
        ItemStack result = Recipes.output(machineId, in);
        if (result.isEmpty() || energy.getEnergyStored() < 20) {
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
        progress++;
        energy.extractEnergy(20, false);
        // Persist the updated energy and progress if the chunk is saved mid-cycle.
        markDirty();
        if (progress >= 40) {
            inventory.extractItem(0, 1, false);
            inventory.insertItem(2, result, false);
            progress = 0;
            markDirty();
        }
    }

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound n) {
        super.writeToNBT(n);
        n.setTag("inv", inventory.serializeNBT());
        n.setInteger("energy", energy.getEnergyStored());
        n.setInteger("progress", progress);
        return n;
    }

    @Override
    public void readFromNBT(NBTTagCompound n) {
        super.readFromNBT(n);
        inventory.deserializeNBT(n.getCompoundTag("inv"));
        energy = new EnergyStorage(10000, 80, 80, n.getInteger("energy"));
        progress = n.getInteger("progress");
    }

    @Override
    public boolean hasCapability(Capability<?> c, EnumFacing f) {
        return c == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY
                || c == CapabilityEnergy.ENERGY || super.hasCapability(c, f);
    }

    @SuppressWarnings("unchecked")
    @Override
    public <T> T getCapability(Capability<T> c, EnumFacing f) {
        if (c == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) return (T) automationInventory;
        if (c == CapabilityEnergy.ENERGY) return (T) energyCapability;
        return super.getCapability(c, f);
    }
}
