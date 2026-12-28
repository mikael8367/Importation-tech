package br.com.mikael8367.importationtech.gui;

import br.com.mikael8367.importationtech.tile.TileSolarGenerator;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.inventory.Slot;

public class ContainerSolarGenerator extends Container {
    private final TileSolarGenerator tile;
    private int syncedEnergy;
    private boolean initialized;

    public ContainerSolarGenerator(InventoryPlayer inventory, TileSolarGenerator tile) {
        this.tile = tile;
        for (int row=0; row<3; row++) for (int col=0; col<9; col++)
            addSlotToContainer(new Slot(inventory, col+row*9+9, 8+col*18, 84+row*18));
        for (int col=0; col<9; col++) addSlotToContainer(new Slot(inventory,col,8+col*18,142));
    }
    @Override public boolean canInteractWith(EntityPlayer player) { return !tile.isInvalid() && player.getDistanceSq(tile.getPos())<=64.0D; }
    @Override public void addListener(IContainerListener listener) {
        super.addListener(listener); syncedEnergy=tile.getStoredJoules(); initialized=true; listener.sendWindowProperty(this,0,syncedEnergy);
    }
    @Override public void detectAndSendChanges() {
        super.detectAndSendChanges(); int value=tile.getStoredJoules();
        if(!initialized||value!=syncedEnergy) { for(IContainerListener listener:listeners) listener.sendWindowProperty(this,0,value); syncedEnergy=value; initialized=true; }
    }
    @Override public void updateProgressBar(int id,int value) { if(id==0) syncedEnergy=value; }
    public int getSyncedEnergy() { return syncedEnergy; }
}
