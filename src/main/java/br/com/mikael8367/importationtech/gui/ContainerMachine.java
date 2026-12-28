package br.com.mikael8367.importationtech.gui;

import br.com.mikael8367.importationtech.tile.TileMachine;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.SlotItemHandler;

public class ContainerMachine extends Container {
    private final TileMachine tile;
    private final int machineSlotCount;
    private final int outputContainerSlot;
    private int syncedEnergy;
    private int syncedProgress;
    private boolean syncInitialized;

    public ContainerMachine(InventoryPlayer player, TileMachine tile) {
        this.tile = tile;
        this.machineSlotCount = tile.isAlloyFurnace() ? 3 : 2;
        this.outputContainerSlot = tile.isAlloyFurnace() ? 2 : 1;
        addSlotToContainer(new SlotItemHandler(tile.getInventory(), 0, 56, 35) {
            @Override public boolean isItemValid(ItemStack stack) { return tile.isValidInput(0, stack); }
        });
        if (tile.isAlloyFurnace()) {
            addSlotToContainer(new SlotItemHandler(tile.getInventory(), 1, 80, 35) {
                @Override public boolean isItemValid(ItemStack stack) { return tile.isValidInput(1, stack); }
            });
        }
        addSlotToContainer(new SlotItemHandler(tile.getInventory(), 2, 116, 35) {
            @Override public boolean isItemValid(ItemStack stack) { return false; }
        });
        for (int row=0; row<3; row++) for (int col=0; col<9; col++)
            addSlotToContainer(new Slot(player,col+row*9+9,8+col*18,84+row*18));
        for (int col=0; col<9; col++) addSlotToContainer(new Slot(player,col,8+col*18,142));
    }
    @Override public void addListener(IContainerListener listener) {
        super.addListener(listener);
        syncedEnergy=tile.getEnergyFe(); syncedProgress=tile.getProgress(); syncInitialized=true;
        listener.sendWindowProperty(this, 0, syncedEnergy);
        listener.sendWindowProperty(this, 1, syncedProgress);
    }
    @Override public void detectAndSendChanges() {
        super.detectAndSendChanges();
        int energy=tile.getEnergyFe(), progress=tile.getProgress();
        if(!syncInitialized || energy!=syncedEnergy || progress!=syncedProgress) {
            for(IContainerListener listener:listeners) {
                if(energy!=syncedEnergy) listener.sendWindowProperty(this,0,energy);
                if(progress!=syncedProgress) listener.sendWindowProperty(this,1,progress);
            }
            syncedEnergy=energy; syncedProgress=progress; syncInitialized=true;
        }
    }
    @Override public void updateProgressBar(int id,int data) {
        if(id==0) syncedEnergy=data; else if(id==1) syncedProgress=data;
    }
    public int getSyncedEnergy(){return syncedEnergy;}
    public int getSyncedProgress(){return syncedProgress;}
    @Override public boolean canInteractWith(EntityPlayer player) { return !tile.isInvalid() && player.getDistanceSq(tile.getPos())<=64.0D; }
    @Override public ItemStack transferStackInSlot(EntityPlayer player,int index) {
        ItemStack empty=ItemStack.EMPTY;
        if(index<0||index>=inventorySlots.size()) return empty;
        Slot slot=inventorySlots.get(index);
        if(slot==null||!slot.getHasStack()) return empty;
        ItemStack stack=slot.getStack(), original=stack.copy();
        if(index < machineSlotCount) {
            if(index == outputContainerSlot) {
                if(!mergeItemStack(stack,machineSlotCount,inventorySlots.size(),true)) return empty;
            } else {
                return empty;
            }
        } else {
            int inputSlot=tile.getInputSlot(stack);
            if(inputSlot<0) return empty;
            int inputContainerSlot = tile.isAlloyFurnace() && inputSlot == 1 ? 1 : 0;
            if(!mergeItemStack(stack,inputContainerSlot,inputContainerSlot+1,false)) return empty;
        }
        if(stack.getCount()==original.getCount()) return empty;
        if(stack.isEmpty()) slot.putStack(ItemStack.EMPTY); else slot.onSlotChanged();
        slot.onTake(player,stack);
        return original;
    }
}
