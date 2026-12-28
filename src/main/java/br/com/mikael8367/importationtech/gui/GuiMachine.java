package br.com.mikael8367.importationtech.gui;

import br.com.mikael8367.importationtech.ImportationTech;
import br.com.mikael8367.importationtech.tile.TileMachine;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.inventory.IInventory;

public class GuiMachine extends GuiContainer {
    private static final ResourceLocation TEXTURE = new ResourceLocation(ImportationTech.MODID, "textures/gui/machine.png");
    private final TileMachine tile;
    private final net.minecraft.util.text.ITextComponent title;
    private final ContainerMachine machineContainer;

    public GuiMachine(InventoryPlayer player, TileMachine tile, int guiId) {
        super(new ContainerMachine(player, tile)); this.machineContainer=(ContainerMachine)inventorySlots; this.tile = tile;
        this.xSize = 176; this.ySize = 166;
        this.title = new TextComponentTranslation(guiId == ModGuis.CRUSHER ? "gui.importationtech.crusher" : (guiId == ModGuis.ELECTRIC_FURNACE ? "gui.importationtech.electric_furnace" : "gui.importationtech.alloy_furnace"));
    }

    @Override protected void drawGuiContainerForegroundLayer(int mouseX, int mouseY) {
        fontRenderer.drawString(title.getUnformattedText(), 8, 6, 0x3E3328);
        fontRenderer.drawString(new TextComponentTranslation("container.inventory").getUnformattedText(), 8, ySize - 94, 0x3E3328);
        fontRenderer.drawString("J", 8, 61, 0x3E3328);
        fontRenderer.drawString(" " + (machineContainer.getSyncedEnergy() * 2.5D) + " / " + (tile.getMaxEnergyFe() * 2.5D), 28, 61, 0x555047);
        String progress = Math.min(100, machineContainer.getSyncedProgress() * 100 / 40) + "%";
        fontRenderer.drawString(progress, 92, 59, 0x555047);
        if (tile.isAlloyFurnace()) fontRenderer.drawString(new TextComponentTranslation("gui.importationtech.alloy_furnace.recipe").getUnformattedText(), 84, 59, 0x555047);
    }

    @Override protected void drawGuiContainerBackgroundLayer(float partialTicks, int mouseX, int mouseY) {
        GlStateManager.color(1,1,1,1); mc.getTextureManager().bindTexture(TEXTURE);
        int x=(width-xSize)/2, y=(height-ySize)/2; drawTexturedModalRect(x,y,0,0,xSize,ySize);
        int energyHeight=(int)(48.0F * machineContainer.getSyncedEnergy() / Math.max(1,tile.getMaxEnergyFe()));
        if (energyHeight>0) drawTexturedModalRect(x+13,y+77-energyHeight,208,48-energyHeight,8,energyHeight);
        int progressWidth=32*machineContainer.getSyncedProgress()/40;
        if (progressWidth>0) drawTexturedModalRect(x+91,y+35,176,0,progressWidth,14);
    }
}
