package br.com.mikael8367.importationtech.gui;

import br.com.mikael8367.importationtech.ImportationTech;
import br.com.mikael8367.importationtech.tile.TileSolarGenerator;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.TextComponentTranslation;

public class GuiSolarGenerator extends GuiContainer {
    private static final ResourceLocation TEXTURE = new ResourceLocation(ImportationTech.MODID,"textures/gui/solar_generator.png");
    private final TileSolarGenerator tile;
    private final ContainerSolarGenerator container;
    public GuiSolarGenerator(InventoryPlayer player, TileSolarGenerator tile) {
        super(new ContainerSolarGenerator(player,tile)); this.container=(ContainerSolarGenerator)inventorySlots;this.tile=tile;this.xSize=176;this.ySize=166;
    }
    @Override protected void drawGuiContainerForegroundLayer(int mouseX,int mouseY) {
        fontRenderer.drawString(new TextComponentTranslation("gui.importationtech.solar_generator").getUnformattedText(),8,6,0x3E3328);
        fontRenderer.drawString(new TextComponentTranslation("container.inventory").getUnformattedText(),8,ySize-94,0x3E3328);
        fontRenderer.drawString("J",15,45,0x3E3328);
        String energy=container.getSyncedEnergy()+" / "+tile.getCapacityJoules();
        fontRenderer.drawString(energy,30,45,0x555047);
        fontRenderer.drawString(new TextComponentTranslation("gui.importationtech.solar_generator.info").getUnformattedText(),30,62,0x4E493F);
    }
    @Override protected void drawGuiContainerBackgroundLayer(float partialTicks,int mouseX,int mouseY) {
        GlStateManager.color(1,1,1,1);mc.getTextureManager().bindTexture(TEXTURE);int x=(width-xSize)/2,y=(height-ySize)/2;
        drawTexturedModalRect(x,y,0,0,xSize,ySize);
        int fill=(int)(48.0F*container.getSyncedEnergy()/Math.max(1,tile.getCapacityJoules()));
        if(fill>0)drawTexturedModalRect(x+14,y+77-fill,208,48-fill,8,fill);
    }
}
