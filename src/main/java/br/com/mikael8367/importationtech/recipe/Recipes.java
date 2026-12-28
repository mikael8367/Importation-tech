package br.com.mikael8367.importationtech.recipe;
import br.com.mikael8367.importationtech.item.ModItems; import net.minecraft.item.ItemStack; import net.minecraft.item.Item; import net.minecraft.init.Items; import net.minecraft.init.Blocks;
public final class Recipes {private Recipes(){} public static ItemStack output(ItemStack in){if(in.isEmpty())return ItemStack.EMPTY;Item i=in.getItem();
 if(i==Items.IRON_INGOT)return new ItemStack(ModItems.CIRCUIT); if(i==Items.REDSTONE)return new ItemStack(ModItems.COPPER_INGOT); if(i==Items.GOLD_INGOT)return new ItemStack(ModItems.TIN_INGOT); return ItemStack.EMPTY;}}
