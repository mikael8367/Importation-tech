package br.com.mikael8367.importationtech.block;
import br.com.mikael8367.importationtech.ImportationTech; import br.com.mikael8367.importationtech.tile.TileGenerator;
import net.minecraft.block.Block; import net.minecraft.block.material.Material; import net.minecraft.block.state.IBlockState; import net.minecraft.entity.player.EntityPlayer; import net.minecraft.tileentity.TileEntity; import net.minecraft.util.EnumFacing; import net.minecraft.util.math.BlockPos; import net.minecraft.world.World;
public class BlockGenerator extends Block { public BlockGenerator(){super(Material.IRON);setRegistryName(ImportationTech.MODID,"coal_generator");setUnlocalizedName(ImportationTech.MODID+".coal_generator");setHardness(3F);setCreativeTab(net.minecraft.creativetab.CreativeTabs.REDSTONE);}
 @Override public boolean hasTileEntity(IBlockState s){return true;} @Override public TileEntity createTileEntity(World w,IBlockState s){return new TileGenerator();}
 @Override public boolean onBlockActivated(World world,BlockPos pos,IBlockState state,EntityPlayer player,net.minecraft.util.EnumHand hand,EnumFacing side,float hitX,float hitY,float hitZ){if(!world.isRemote)player.openGui(ImportationTech.INSTANCE,0,world,pos.getX(),pos.getY(),pos.getZ());return true;}
}
