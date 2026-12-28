package br.com.mikael8367.importationtech.tile;
import net.minecraft.item.ItemStack; import net.minecraft.item.Item; import net.minecraft.init.Items; import net.minecraft.nbt.NBTTagCompound; import net.minecraft.tileentity.TileEntity; import net.minecraft.util.ITickable; import net.minecraftforge.items.ItemStackHandler; import net.minecraftforge.items.CapabilityItemHandler; import net.minecraftforge.energy.CapabilityEnergy; import net.minecraftforge.energy.EnergyStorage; import net.minecraftforge.energy.IEnergyStorage; import net.minecraftforge.common.capabilities.Capability; import net.minecraft.util.EnumFacing;
public class TileGenerator extends TileEntity implements ITickable {
 private final ItemStackHandler inv=new ItemStackHandler(1){@Override protected void onContentsChanged(int s){markDirty();}}; private final EnergyStorage energy=new EnergyStorage(20000,100,100);
 private final IEnergyStorage energyCapability=new IEnergyStorage(){
  public int receiveEnergy(int max,boolean simulate){return 0;}
  public int extractEnergy(int max,boolean simulate){return energy.extractEnergy(max,simulate);}
  public int getEnergyStored(){return energy.getEnergyStored();}
  public int getMaxEnergyStored(){return energy.getMaxEnergyStored();}
  public boolean canExtract(){return energy.getEnergyStored()>0;}
  public boolean canReceive(){return false;}
 }; private int burn=0,maxBurn=0;
 @Override public void update(){if(world.isRemote)return;if(burn<=0&&!inv.getStackInSlot(0).isEmpty()){ItemStack fuel=inv.getStackInSlot(0);int ticks= fuel.getItem()==Items.COAL?1600:fuel.getItem()==Items.COAL_BLOCK?16000:0;if(ticks>0){inv.extractItem(0,1,false);burn=maxBurn=ticks;}}
 if(burn>0&&energy.getEnergyStored()<energy.getMaxEnergyStored()){burn--;energy.receiveEnergy(20,false);markDirty();}}
 @Override public NBTTagCompound writeToNBT(NBTTagCompound n){super.writeToNBT(n);n.setTag("inv",inv.serializeNBT());n.setTag("energy",energy.serializeNBT());n.setInteger("burn",burn);n.setInteger("maxBurn",maxBurn);return n;}
 @Override public void readFromNBT(NBTTagCompound n){super.readFromNBT(n);inv.deserializeNBT(n.getCompoundTag("inv"));energy.deserializeNBT(n.getCompoundTag("energy"));burn=n.getInteger("burn");maxBurn=n.getInteger("maxBurn");}
 @Override public boolean hasCapability(Capability<?> c,EnumFacing f){return c==CapabilityItemHandler.ITEM_HANDLER_CAPABILITY||c==CapabilityEnergy.ENERGY||super.hasCapability(c,f);}
 @SuppressWarnings("unchecked") @Override public <T>T getCapability(Capability<T> c,EnumFacing f){if(c==CapabilityItemHandler.ITEM_HANDLER_CAPABILITY)return(T)inv;if(c==CapabilityEnergy.ENERGY)return(T)energyCapability;return super.getCapability(c,f);}
}
