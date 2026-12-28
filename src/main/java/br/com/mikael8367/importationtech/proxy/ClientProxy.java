package br.com.mikael8367.importationtech.proxy;
import br.com.mikael8367.importationtech.block.ModBlocks;
import br.com.mikael8367.importationtech.item.ModItems;
import br.com.mikael8367.importationtech.gui.*;
import br.com.mikael8367.importationtech.tile.TileGenerator;
import br.com.mikael8367.importationtech.tile.TileMachine;
import br.com.mikael8367.importationtech.tile.TileSolarGenerator;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
public class ClientProxy extends CommonProxy {
    @Override public void preInit() {
        for (Item item : ModItems.ITEMS) ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation(item.getRegistryName(), "inventory"));
        for (Item item : ModBlocks.ITEMS) ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation(item.getRegistryName(), "inventory"));
    }
    @Override public Object createClientGui(int id, EntityPlayer player, World world, int x, int y, int z) {
        BlockPos pos = new BlockPos(x, y, z);
        if (id == ModGuis.SOLAR_GENERATOR && world.getTileEntity(pos) instanceof TileSolarGenerator)
            return new GuiSolarGenerator(player.inventory, (TileSolarGenerator) world.getTileEntity(pos));
        if (id == ModGuis.COAL_GENERATOR && world.getTileEntity(pos) instanceof TileGenerator)
            return new GuiCoalGenerator(player.inventory, (TileGenerator) world.getTileEntity(pos));
        if ((id == ModGuis.CRUSHER || id == ModGuis.ALLOY_FURNACE || id == ModGuis.ELECTRIC_FURNACE) && world.getTileEntity(pos) instanceof TileMachine)
            return new GuiMachine(player.inventory, (TileMachine) world.getTileEntity(pos), id);
        return null;
    }

}

