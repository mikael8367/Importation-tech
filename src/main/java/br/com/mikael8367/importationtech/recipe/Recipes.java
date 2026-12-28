package br.com.mikael8367.importationtech.recipe;
import br.com.mikael8367.importationtech.block.ModBlocks;
import br.com.mikael8367.importationtech.item.ModItems;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import net.minecraft.init.Items;
import net.minecraft.util.ResourceLocation;
public final class Recipes {
 private Recipes() {}
 public static boolean isAlloyMachine(ResourceLocation machine) { return machine != null && ModBlocks.ALLOY_FURNACE.getRegistryName().equals(machine); }
 public static boolean validInput(ResourceLocation machine, int slot, ItemStack in) {
  if (machine == null || in.isEmpty()) return false;
  if (isAlloyMachine(machine)) return slot == 0 ? in.getItem() == ModItems.COPPER_INGOT : slot == 1 && in.getItem() == ModItems.TIN_INGOT;
  return slot == 0 && !output(machine,in).isEmpty();
 }
 public static ItemStack output(ResourceLocation machine, ItemStack in) {
  if (in.isEmpty() || machine == null) return ItemStack.EMPTY;
  Item i=in.getItem();
  if(ModBlocks.CRUSHER.getRegistryName().equals(machine) && i==Items.IRON_INGOT) return new ItemStack(ModItems.CIRCUIT);
  if(ModBlocks.ELECTRIC_FURNACE.getRegistryName().equals(machine)) {
   if(i==Item.getItemFromBlock(ModBlocks.COPPER_ORE)) return new ItemStack(ModItems.COPPER_INGOT);
   if(i==Item.getItemFromBlock(ModBlocks.TIN_ORE)) return new ItemStack(ModItems.TIN_INGOT);
   if(i==Item.getItemFromBlock(ModBlocks.LEAD_ORE)) return new ItemStack(ModItems.LEAD_INGOT);
  }
  return ItemStack.EMPTY;
 }
 public static ItemStack output(ResourceLocation machine, ItemStack first, ItemStack second) {
  if (!isAlloyMachine(machine)) return output(machine,first);
  if (!first.isEmpty() && first.getItem()==ModItems.COPPER_INGOT && first.getCount()>=2
      && !second.isEmpty() && second.getItem()==ModItems.TIN_INGOT && second.getCount()>=1)
    return new ItemStack(ModItems.ALLOY_INGOT);
  return ItemStack.EMPTY;
 }
}
