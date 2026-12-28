package br.com.mikael8367.importationtech.block;
import br.com.mikael8367.importationtech.ImportationTech; import br.com.mikael8367.importationtech.tile.TileGenerator;
import net.minecraft.block.Block; import net.minecraft.block.material.Material; import net.minecraft.block.state.IBlockState; import net.minecraft.tileentity.TileEntity; import net.minecraft.world.World;
public class BlockGenerator extends Block { public BlockGenerator(){super(Material.IRON);setRegistryName(ImportationTech.MODID,"coal_generator");setUnlocalizedName(ImportationTech.MODID+".coal_generator");setHardness(3F);setCreativeTab(net.minecraft.creativetab.CreativeTabs.REDSTONE);}
 @Override public boolean hasTileEntity(IBlockState s){return true;} @Override public TileEntity createTileEntity(World w,IBlockState s){return new TileGenerator();} }
