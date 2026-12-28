package br.com.mikael8367.importationtech.gui;

import br.com.mikael8367.importationtech.ImportationTech;
import br.com.mikael8367.importationtech.tile.TileGenerator;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.client.renderer.GlStateManager;

public class GuiCoalGenerator extends GuiContainer {
    private static final ResourceLocation TEXTURE = new ResourceLocation(ImportationTech.MODID, "textures/gui/coal_generator.png");
    private final TileGenerator tile;
    private final ContainerCoalGenerator generatorContainer;

    public GuiCoalGenerator(InventoryPlayer player, TileGenerator tile) {
        super(new ContainerCoalGenerator(player, tile)); this.generatorContainer=(ContainerCoalGenerator)inventorySlots; this.tile=tile; this.xSize=176; this.ySize=166;
    }

    @Override protected void drawGuiContainerForegroundLayer(int mouseX, int mouseY) {
        fontRenderer.drawString(new TextComponentTranslation("gui.importationtech.coal_generator").getUnformattedText(),8,6,0x3E3328);
        fontRenderer.drawString(new TextComponentTranslation("container.inventory").getUnformattedText(),8,ySize-94,0x3E3328);
        fontRenderer.drawString("J",12,65,0x3E3328);
        fontRenderer.drawString((generatorContainer.getSyncedEnergy()*2.5D)+" / "+(tile.getMaxEnergyFe()*2.5D),32,65,0x555047);
    }

    @Override protected void drawGuiContainerBackgroundLayer(float partialTicks,int mouseX,int mouseY) {
        GlStateManager.color(1,1,1,1);mc.getTextureManager().bindTexture(TEXTURE);
        int x=(width-xSize)/2,y=(height-ySize)/2;drawTexturedModalRect(x,y,0,0,xSize,ySize);
        if(generatorContainer.getSyncedMaxBurn()>0 && generatorContainer.getSyncedBurn()>0) {
            int h=Math.min(13,generatorContainer.getSyncedBurn()*13/Math.max(1,generatorContainer.getSyncedMaxBurn()));
            drawTexturedModalRect(x+80,y+35+13-h,176,16+13-h,12,h);
        }
        int eh=(int)(48.0F*generatorContainer.getSyncedEnergy()/Math.max(1,tile.getMaxEnergyFe()));
        if(eh>0)drawTexturedModalRect(x+13,y+77-eh,208,48-eh,8,eh);
    }
}
