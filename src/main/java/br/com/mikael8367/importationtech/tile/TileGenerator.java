package br.com.mikael8367.importationtech.tile;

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
import net.minecraftforge.energy.EnergyStorage;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.ItemStackHandler;

public class TileGenerator extends TileEntity implements ITickable {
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

    private EnergyStorage energy = new EnergyStorage(20000, 100, 100);
    private final IEnergyStorage energyCapability = new IEnergyStorage() {
        @Override
        public int receiveEnergy(int max, boolean simulate) {
            return 0;
        }

        @Override
        public int extractEnergy(int max, boolean simulate) {
            int extracted = energy.extractEnergy(max, simulate);
            if (!simulate && extracted > 0) {
                markDirty();
            }
            return extracted;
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
            return energy.getEnergyStored() > 0;
        }

        @Override
        public boolean canReceive() {
            return false;
        }
    };
    private int burn = 0;
    private int maxBurn = 0;

    @Override
    public void update() {
        if (world.isRemote) return;
        if (burn <= 0 && !inv.getStackInSlot(0).isEmpty()) {
            ItemStack fuel = inv.getStackInSlot(0);
            int ticks = fuel.getItem() == Items.COAL ? 1600
                    : fuel.getItem() == coalBlockItem ? 16000 : 0;
            if (ticks > 0) {
                inv.extractItem(0, 1, false);
                burn = maxBurn = ticks;
            }
        }
        if (burn > 0 && energy.getEnergyStored() < energy.getMaxEnergyStored()) {
            burn--;
            energy.receiveEnergy(20, false);
            markDirty();
        }
    }

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound n) {
        super.writeToNBT(n);
        n.setTag("inv", inv.serializeNBT());
        n.setInteger("energy", energy.getEnergyStored());
        n.setInteger("burn", burn);
        n.setInteger("maxBurn", maxBurn);
        return n;
    }

    @Override
    public void readFromNBT(NBTTagCompound n) {
        super.readFromNBT(n);
        inv.deserializeNBT(n.getCompoundTag("inv"));
        energy = new EnergyStorage(20000, 100, 100, n.getInteger("energy"));
        burn = n.getInteger("burn");
        maxBurn = n.getInteger("maxBurn");
    }

    @Override
    public boolean hasCapability(Capability<?> c, EnumFacing f) {
        return c == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY
                || c == CapabilityEnergy.ENERGY || super.hasCapability(c, f);
    }

    @SuppressWarnings("unchecked")
    @Override
    public <T> T getCapability(Capability<T> c, EnumFacing f) {
        if (c == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) return (T) inv;
        if (c == CapabilityEnergy.ENERGY) return (T) energyCapability;
        return super.getCapability(c, f);
    }
}
