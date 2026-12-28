package br.com.mikael8367.importationtech.block;
import br.com.mikael8367.importationtech.ImportationTech;
import br.com.mikael8367.importationtech.tile.TileMachine;
import net.minecraft.block.Block; import net.minecraft.block.material.Material; import net.minecraft.block.state.IBlockState; import net.minecraft.entity.player.EntityPlayer; import net.minecraft.tileentity.TileEntity; import net.minecraft.util.EnumFacing; import net.minecraft.util.math.BlockPos; import net.minecraft.world.World;
public class BlockMachine extends Block {
 private final int guiId;
 public BlockMachine(String id, Material material){super(material);setRegistryName(ImportationTech.MODID,id);setUnlocalizedName(ImportationTech.MODID+"."+id);setHardness(3F);setResistance(8F);setCreativeTab(net.minecraft.creativetab.CreativeTabs.REDSTONE);guiId=id.equals("crusher")?br.com.mikael8367.importationtech.gui.ModGuis.CRUSHER:(id.equals("alloy_furnace")?br.com.mikael8367.importationtech.gui.ModGuis.ALLOY_FURNACE:br.com.mikael8367.importationtech.gui.ModGuis.ELECTRIC_FURNACE);}
 @Override public boolean hasTileEntity(IBlockState s){return true;}
 @Override public TileEntity createTileEntity(World w,IBlockState s){return new TileMachine();}
 @Override public boolean onBlockActivated(World world,BlockPos pos,IBlockState state,EntityPlayer player,net.minecraft.util.EnumHand hand,EnumFacing side,float hitX,float hitY,float hitZ){if(!world.isRemote)player.openGui(ImportationTech.INSTANCE,guiId,world,pos.getX(),pos.getY(),pos.getZ());return true;}
}
