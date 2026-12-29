package br.com.mikael8367.importationtech.recipe;

import br.com.mikael8367.importationtech.block.ModBlocks;
import br.com.mikael8367.importationtech.item.ModItems;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public final class Recipes {
    private Recipes() {}
    public static boolean isAlloyMachine(ResourceLocation machine) {
        return machine != null && ModBlocks.ALLOY_FURNACE.getRegistryName().equals(machine);
    }
    public static boolean validInput(ResourceLocation machine, int slot, ItemStack stack) {
        if (machine == null || stack.isEmpty()) return false;
        Item item = stack.getItem();
        if (isAlloyMachine(machine)) {
            return slot == 0 ? item == ModItems.COPPER_INGOT : slot == 1 && item == ModItems.TIN_INGOT;
        }
        if (slot != 0) return false;
        if (ModBlocks.CRUSHER.getRegistryName().equals(machine)) {
            return item == Item.getItemFromBlock(ModBlocks.COPPER_ORE)
                    || item == Item.getItemFromBlock(ModBlocks.TIN_ORE)
                    || item == Item.getItemFromBlock(ModBlocks.LEAD_ORE)
                    || item == Item.getItemFromBlock(ModBlocks.SILVER_ORE)
                    || item == Item.getItemFromBlock(ModBlocks.NICKEL_ORE)
                    || item == ModItems.COPPER_INGOT || item == ModItems.TIN_INGOT
                    || item == ModItems.LEAD_INGOT || item == ModItems.SILVER_INGOT
                    || item == ModItems.NICKEL_INGOT || item == ModItems.ALLOY_INGOT;
        }
        if (ModBlocks.ELECTRIC_FURNACE.getRegistryName().equals(machine)) {
            return item == Item.getItemFromBlock(ModBlocks.COPPER_ORE)
                    || item == Item.getItemFromBlock(ModBlocks.TIN_ORE)
                    || item == Item.getItemFromBlock(ModBlocks.LEAD_ORE)
                    || item == Item.getItemFromBlock(ModBlocks.SILVER_ORE)
                    || item == Item.getItemFromBlock(ModBlocks.NICKEL_ORE)
                    || item == ModItems.COPPER_DUST || item == ModItems.TIN_DUST || item == ModItems.LEAD_DUST
                    || item == ModItems.SILVER_DUST || item == ModItems.NICKEL_DUST;
        }
        return false;
    }
    public static ItemStack output(ResourceLocation machine, ItemStack in) {
        if (machine == null || in.isEmpty()) return ItemStack.EMPTY;
        Item item = in.getItem();
        if (ModBlocks.CRUSHER.getRegistryName().equals(machine)) {
            if (item == Item.getItemFromBlock(ModBlocks.COPPER_ORE)) return new ItemStack(ModItems.COPPER_DUST, 2);
            if (item == Item.getItemFromBlock(ModBlocks.TIN_ORE)) return new ItemStack(ModItems.TIN_DUST, 2);
            if (item == Item.getItemFromBlock(ModBlocks.LEAD_ORE)) return new ItemStack(ModItems.LEAD_DUST, 2);
            if (item == Item.getItemFromBlock(ModBlocks.SILVER_ORE)) return new ItemStack(ModItems.SILVER_DUST, 2);
            if (item == Item.getItemFromBlock(ModBlocks.NICKEL_ORE)) return new ItemStack(ModItems.NICKEL_DUST, 2);
            if (item == ModItems.COPPER_INGOT) return new ItemStack(ModItems.COPPER_NUGGET, 9);
            if (item == ModItems.TIN_INGOT) return new ItemStack(ModItems.TIN_NUGGET, 9);
            if (item == ModItems.LEAD_INGOT) return new ItemStack(ModItems.LEAD_NUGGET, 9);
            if (item == ModItems.SILVER_INGOT) return new ItemStack(ModItems.SILVER_NUGGET, 9);
            if (item == ModItems.NICKEL_INGOT) return new ItemStack(ModItems.NICKEL_NUGGET, 9);
            if (item == ModItems.ALLOY_INGOT) return new ItemStack(ModItems.ALLOY_NUGGET, 9);
        }
        if (ModBlocks.ELECTRIC_FURNACE.getRegistryName().equals(machine)) {
            if (item == Item.getItemFromBlock(ModBlocks.COPPER_ORE) || item == ModItems.COPPER_DUST) return new ItemStack(ModItems.COPPER_INGOT);
            if (item == Item.getItemFromBlock(ModBlocks.TIN_ORE) || item == ModItems.TIN_DUST) return new ItemStack(ModItems.TIN_INGOT);
            if (item == Item.getItemFromBlock(ModBlocks.LEAD_ORE) || item == ModItems.LEAD_DUST) return new ItemStack(ModItems.LEAD_INGOT);
            if (item == Item.getItemFromBlock(ModBlocks.SILVER_ORE) || item == ModItems.SILVER_DUST) return new ItemStack(ModItems.SILVER_INGOT);
            if (item == Item.getItemFromBlock(ModBlocks.NICKEL_ORE) || item == ModItems.NICKEL_DUST) return new ItemStack(ModItems.NICKEL_INGOT);
        }
        return ItemStack.EMPTY;
    }
    public static ItemStack output(ResourceLocation machine, ItemStack first, ItemStack second) {
        if (!isAlloyMachine(machine)) return output(machine, first);
        if (!first.isEmpty() && first.getItem() == ModItems.COPPER_INGOT && first.getCount() >= 2
                && !second.isEmpty() && second.getItem() == ModItems.TIN_INGOT && second.getCount() >= 1) {
            return new ItemStack(ModItems.ALLOY_INGOT);
        }
        return ItemStack.EMPTY;
    }
}
