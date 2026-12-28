package br.com.mikael8367.importationtech.block;

import br.com.mikael8367.importationtech.ImportationTech;
import br.com.mikael8367.importationtech.tile.TileSolarGenerator;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;

public class BlockSolarGenerator extends Block {
    public BlockSolarGenerator() {
        super(Material.IRON);
        setRegistryName(ImportationTech.MODID, "solar_generator");
        setUnlocalizedName(ImportationTech.MODID + ".solar_generator");
        setHardness(2.5F);
        setResistance(6.0F);
        setCreativeTab(net.minecraft.creativetab.CreativeTabs.REDSTONE);
    }
    @Override public boolean hasTileEntity(IBlockState state) { return true; }
    @Override public TileEntity createTileEntity(World world, IBlockState state) { return new TileSolarGenerator(); }
    @Override public boolean onBlockActivated(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing side, float hitX, float hitY, float hitZ) {
        if (!world.isRemote) player.openGui(ImportationTech.INSTANCE, br.com.mikael8367.importationtech.gui.ModGuis.SOLAR_GENERATOR, world, pos.getX(), pos.getY(), pos.getZ());
        return true;
    }
}
