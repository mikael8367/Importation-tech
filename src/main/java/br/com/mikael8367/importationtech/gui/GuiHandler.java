package br.com.mikael8367.importationtech.gui;

import br.com.mikael8367.importationtech.block.ModBlocks;
import br.com.mikael8367.importationtech.tile.TileGenerator;
import br.com.mikael8367.importationtech.tile.TileMachine;
import br.com.mikael8367.importationtech.tile.TileSolarGenerator;
import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.IGuiHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;

public class GuiHandler implements IGuiHandler {
    public static void register() {
        NetworkRegistry.INSTANCE.registerGuiHandler(
                br.com.mikael8367.importationtech.ImportationTech.INSTANCE, new GuiHandler());
    }

    @Override
    public Object getServerGuiElement(int id, EntityPlayer player, World world, int x, int y, int z) {
        if (world == null || player == null || player.world != world) return null;
        BlockPos pos = new BlockPos(x, y, z);
        if (!world.isBlockLoaded(pos)) return null;

        Block expectedBlock;
        Class<? extends TileEntity> expectedTile;
        if (id == ModGuis.SOLAR_GENERATOR) {
            expectedBlock = ModBlocks.SOLAR_GENERATOR;
            expectedTile = TileSolarGenerator.class;
        } else if (id == ModGuis.COAL_GENERATOR) {
            expectedBlock = ModBlocks.GENERATOR;
            expectedTile = TileGenerator.class;
        } else if (id == ModGuis.CRUSHER) {
            expectedBlock = ModBlocks.CRUSHER;
            expectedTile = TileMachine.class;
        } else if (id == ModGuis.ALLOY_FURNACE) {
            expectedBlock = ModBlocks.ALLOY_FURNACE;
            expectedTile = TileMachine.class;
        } else if (id == ModGuis.ELECTRIC_FURNACE) {
            expectedBlock = ModBlocks.ELECTRIC_FURNACE;
            expectedTile = TileMachine.class;
        } else {
            return null;
        }

        // Do not expose a container for a mismatched GUI ID, stale tile, or unrelated block.
        if (world.getBlockState(pos).getBlock() != expectedBlock) return null;
        TileEntity tile = world.getTileEntity(pos);
        if (tile == null || tile.isInvalid() || !expectedTile.isInstance(tile)
                || player.getDistanceSq(pos) > 64.0D) return null;

        if (id == ModGuis.SOLAR_GENERATOR)
            return new ContainerSolarGenerator(player.inventory, (TileSolarGenerator) tile);
        if (id == ModGuis.COAL_GENERATOR)
            return new ContainerCoalGenerator(player.inventory, (TileGenerator) tile);
        return new ContainerMachine(player.inventory, (TileMachine) tile);
    }

    @Override
    public Object getClientGuiElement(int id, EntityPlayer player, World world, int x, int y, int z) {
        return br.com.mikael8367.importationtech.ImportationTech.proxy
                .createClientGui(id, player, world, x, y, z);
    }
}
