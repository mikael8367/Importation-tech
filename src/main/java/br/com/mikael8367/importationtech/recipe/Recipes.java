package br.com.mikael8367.importationtech.recipe;
import br.com.mikael8367.importationtech.block.ModBlocks; import br.com.mikael8367.importationtech.item.ModItems; import net.minecraft.item.ItemStack; import net.minecraft.item.Item; import net.minecraft.init.Items; import net.minecraft.util.ResourceLocation;
public final class Recipes {private Recipes(){} public static ItemStack output(ResourceLocation machine,ItemStack in){if(in.isEmpty()||machine==null)return ItemStack.EMPTY;Item i=in.getItem();
 if(ModBlocks.CRUSHER.getRegistryName().equals(machine)&&i==Items.IRON_INGOT)return new ItemStack(ModItems.CIRCUIT);
 if(ModBlocks.ELECTRIC_FURNACE.getRegistryName().equals(machine)){if(i==Item.getItemFromBlock(ModBlocks.COPPER_ORE))return new ItemStack(ModItems.COPPER_INGOT);if(i==Item.getItemFromBlock(ModBlocks.TIN_ORE))return new ItemStack(ModItems.TIN_INGOT);if(i==Item.getItemFromBlock(ModBlocks.LEAD_ORE))return new ItemStack(ModItems.LEAD_INGOT);}
 if(ModBlocks.ALLOY_FURNACE.getRegistryName().equals(machine)){if(i==Items.REDSTONE)return new ItemStack(ModItems.COPPER_INGOT);if(i==Items.GOLD_INGOT)return new ItemStack(ModItems.TIN_INGOT);}
 return ItemStack.EMPTY;}}
