package br.com.mikael8367.importationtech.tile;
import br.com.mikael8367.importationtech.recipe.Recipes;
import net.minecraft.item.ItemStack; import net.minecraft.nbt.NBTTagCompound; import net.minecraft.tileentity.TileEntity; import net.minecraft.util.ITickable;
import net.minecraftforge.items.ItemStackHandler; import net.minecraftforge.items.CapabilityItemHandler; import net.minecraftforge.energy.CapabilityEnergy; import net.minecraftforge.energy.EnergyStorage; import net.minecraftforge.energy.IEnergyStorage; import net.minecraftforge.common.capabilities.Capability; import net.minecraft.util.EnumFacing;
public class TileMachine extends TileEntity implements ITickable {
 protected final ItemStackHandler inventory=new ItemStackHandler(3){@Override protected void onContentsChanged(int slot){markDirty();}};
 protected final EnergyStorage energy=new EnergyStorage(10000,80,80);
 private final IEnergyStorage energyCapability=new IEnergyStorage(){
  public int receiveEnergy(int max,boolean simulate){return energy.receiveEnergy(max,simulate);}
  public int extractEnergy(int max,boolean simulate){return 0;}
  public int getEnergyStored(){return energy.getEnergyStored();}
  public int getMaxEnergyStored(){return energy.getMaxEnergyStored();}
  public boolean canExtract(){return false;}
  public boolean canReceive(){return energy.getEnergyStored()<energy.getMaxEnergyStored();}
 };
 private int progress=0;
 @Override public void update(){ if(world.isRemote)return; ItemStack in=inventory.getStackInSlot(0); ItemStack result=Recipes.output(in);
  if(result.isEmpty()||energy.getEnergyStored()<20){if(progress!=0){progress=0;markDirty();}return;}
  if(!inventory.getStackInSlot(2).isEmpty() && (!ItemStack.areItemsEqual(inventory.getStackInSlot(2),result)||inventory.getStackInSlot(2).getCount()+result.getCount()>inventory.getStackInSlot(2).getMaxStackSize()))return;
  progress++; energy.extractEnergy(20,false); if(progress>=40){inventory.extractItem(0,1,false);inventory.insertItem(2,result,false);progress=0;markDirty();}
 }
 @Override public NBTTagCompound writeToNBT(NBTTagCompound n){super.writeToNBT(n);n.setTag("inv",inventory.serializeNBT());n.setTag("energy",energy.serializeNBT());n.setInteger("progress",progress);return n;}
 @Override public void readFromNBT(NBTTagCompound n){super.readFromNBT(n);inventory.deserializeNBT(n.getCompoundTag("inv"));energy.deserializeNBT(n.getCompoundTag("energy"));progress=n.getInteger("progress");}
 @Override public boolean hasCapability(Capability<?> c,EnumFacing f){return c==CapabilityItemHandler.ITEM_HANDLER_CAPABILITY||c==CapabilityEnergy.ENERGY||super.hasCapability(c,f);}
 @SuppressWarnings("unchecked") @Override public <T>T getCapability(Capability<T> c,EnumFacing f){if(c==CapabilityItemHandler.ITEM_HANDLER_CAPABILITY)return(T)inventory;if(c==CapabilityEnergy.ENERGY)return(T)energyCapability;return super.getCapability(c,f);}
}
