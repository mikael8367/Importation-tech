package br.com.mikael8367.importationtech.gui;

import br.com.mikael8367.importationtech.tile.TileGenerator;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.SlotItemHandler;

public class ContainerCoalGenerator extends Container {
    private final TileGenerator tile;
    private int syncedEnergy;
    private int syncedBurn;
    private int syncedMaxBurn;
    private boolean syncInitialized;

    public ContainerCoalGenerator(InventoryPlayer player, TileGenerator tile) {
        this.tile = tile;
        addSlotToContainer(new SlotItemHandler(tile.getInventory(), 0, 56, 35) {
            @Override public boolean isItemValid(ItemStack stack) { return tile.isFuel(stack); }
        });
        for (int row = 0; row < 3; row++) for (int col = 0; col < 9; col++)
            addSlotToContainer(new Slot(player, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
        for (int col = 0; col < 9; col++) addSlotToContainer(new Slot(player, col, 8 + col * 18, 142));
    }

    @Override public void addListener(IContainerListener listener) {
        super.addListener(listener);
        syncedEnergy=tile.getEnergyFe(); syncedBurn=tile.getBurnTime(); syncedMaxBurn=tile.getMaxBurnTime(); syncInitialized=true;
        listener.sendWindowProperty(this,0,syncedEnergy);
        listener.sendWindowProperty(this,1,syncedBurn);
        listener.sendWindowProperty(this,2,syncedMaxBurn);
    }
    @Override public void detectAndSendChanges() {
        super.detectAndSendChanges(); int energy=tile.getEnergyFe(), burn=tile.getBurnTime();
        int maxBurn=tile.getMaxBurnTime();
        if(!syncInitialized || energy!=syncedEnergy || burn!=syncedBurn || maxBurn!=syncedMaxBurn) {
            for(IContainerListener listener:listeners) { if(energy!=syncedEnergy)listener.sendWindowProperty(this,0,energy);if(burn!=syncedBurn)listener.sendWindowProperty(this,1,burn);if(maxBurn!=syncedMaxBurn)listener.sendWindowProperty(this,2,maxBurn); }
            syncedEnergy=energy; syncedBurn=burn; syncedMaxBurn=maxBurn; syncInitialized=true;
        }
    }
    @Override public void updateProgressBar(int id,int data) { if(id==0)syncedEnergy=data;else if(id==1)syncedBurn=data;else if(id==2)syncedMaxBurn=data; }
    public int getSyncedEnergy(){return syncedEnergy;}
    public int getSyncedBurn(){return syncedBurn;}
    public int getSyncedMaxBurn(){return syncedMaxBurn;}
    @Override public boolean canInteractWith(EntityPlayer player) { return !tile.isInvalid() && player.getDistanceSq(tile.getPos()) <= 64.0D; }

    @Override public ItemStack transferStackInSlot(EntityPlayer player, int index) {
        ItemStack result = ItemStack.EMPTY; Slot slot = inventorySlots.get(index);
        if (slot != null && slot.getHasStack()) {
            ItemStack stack = slot.getStack(); result = stack.copy();
            if (index == 0) { if (!mergeItemStack(stack, 1, inventorySlots.size(), true)) return ItemStack.EMPTY; }
            else if (tile.isFuel(stack)) { if (!mergeItemStack(stack, 0, 1, false)) return ItemStack.EMPTY; }
            else return ItemStack.EMPTY;
            if (stack.getCount() == result.getCount()) return ItemStack.EMPTY;
            if (stack.isEmpty()) slot.putStack(ItemStack.EMPTY); else slot.onSlotChanged();
            slot.onTake(player, stack);
        }
        return result;
    }
}
