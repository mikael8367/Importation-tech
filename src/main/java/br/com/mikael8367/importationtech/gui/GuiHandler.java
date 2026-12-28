package br.com.mikael8367.importationtech.gui;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import br.com.mikael8367.importationtech.gui.ModGuis;
import br.com.mikael8367.importationtech.tile.TileSolarGenerator;
import net.minecraftforge.fml.common.network.IGuiHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;

public class GuiHandler implements IGuiHandler {
    public static void register() {
        NetworkRegistry.INSTANCE.registerGuiHandler(br.com.mikael8367.importationtech.ImportationTech.INSTANCE, new GuiHandler());
    }
    @Override
    public Object getServerGuiElement(int id, EntityPlayer player, World world, int x, int y, int z) {
        BlockPos pos=new BlockPos(x,y,z);
        if(id==ModGuis.SOLAR_GENERATOR && world.getTileEntity(pos) instanceof TileSolarGenerator)
            return new ContainerSolarGenerator(player.inventory,(TileSolarGenerator)world.getTileEntity(pos));
        if(id==ModGuis.COAL_GENERATOR && world.getTileEntity(pos) instanceof br.com.mikael8367.importationtech.tile.TileGenerator)
            return new ContainerCoalGenerator(player.inventory,(br.com.mikael8367.importationtech.tile.TileGenerator)world.getTileEntity(pos));
        if((id==ModGuis.CRUSHER||id==ModGuis.ALLOY_FURNACE||id==ModGuis.ELECTRIC_FURNACE) && world.getTileEntity(pos) instanceof br.com.mikael8367.importationtech.tile.TileMachine)
            return new ContainerMachine(player.inventory,(br.com.mikael8367.importationtech.tile.TileMachine)world.getTileEntity(pos));
        return null;
    }
    @Override
    public Object getClientGuiElement(int id, EntityPlayer player, World world, int x, int y, int z) {
        return br.com.mikael8367.importationtech.ImportationTech.proxy.createClientGui(id, player, world, x, y, z);
    }
}
