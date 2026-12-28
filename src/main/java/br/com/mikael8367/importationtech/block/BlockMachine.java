package br.com.mikael8367.importationtech.block;
import br.com.mikael8367.importationtech.ImportationTech;
import br.com.mikael8367.importationtech.tile.TileMachine;
import net.minecraft.block.Block; import net.minecraft.block.material.Material; import net.minecraft.block.state.IBlockState; import net.minecraft.tileentity.TileEntity; import net.minecraft.world.World;
public class BlockMachine extends Block {
 public BlockMachine(String id, Material material){super(material);setRegistryName(ImportationTech.MODID,id);setUnlocalizedName(ImportationTech.MODID+"."+id);setHardness(3F);setResistance(8F);setCreativeTab(net.minecraft.creativetab.CreativeTabs.REDSTONE);}
 @Override public boolean hasTileEntity(IBlockState s){return true;}
 @Override public TileEntity createTileEntity(World w,IBlockState s){return new TileMachine();}
}
