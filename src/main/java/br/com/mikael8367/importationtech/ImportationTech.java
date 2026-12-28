package br.com.mikael8367.importationtech;

import br.com.mikael8367.importationtech.block.ModBlocks;
import br.com.mikael8367.importationtech.item.ModItems;
import net.minecraft.item.ItemStack;
import br.com.mikael8367.importationtech.proxy.CommonProxy;
import br.com.mikael8367.importationtech.tile.TileMachine;
import br.com.mikael8367.importationtech.tile.TileGenerator;
import br.com.mikael8367.importationtech.tile.TileSolarGenerator;
import br.com.mikael8367.importationtech.world.OreWorldGenerator;
import br.com.mikael8367.importationtech.gui.GuiHandler;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

@Mod(modid = ImportationTech.MODID, name = ImportationTech.NAME, version = ImportationTech.VERSION, acceptedMinecraftVersions = "[1.12.2]", dependencies = "required-after:mekanism")
public class ImportationTech {
    public static final String MODID = "importationtech";
    public static final String NAME = "Importation Tech";
    public static final String VERSION = "0.1.0";
    public static final net.minecraft.creativetab.CreativeTabs CREATIVE_TAB = new net.minecraft.creativetab.CreativeTabs("importationtech") {
        @Override public ItemStack getTabIconItem() { return new ItemStack(ModItems.MACHINE_FRAME); }
    };
    @Mod.Instance(MODID) public static ImportationTech INSTANCE;
    @SidedProxy(clientSide = "br.com.mikael8367.importationtech.proxy.ClientProxy", serverSide = "br.com.mikael8367.importationtech.proxy.CommonProxy")
    public static CommonProxy proxy;

    @Mod.EventHandler public void preInit(FMLPreInitializationEvent event) { ModItems.init(); ModBlocks.init(); GameRegistry.registerTileEntity(TileGenerator.class, MODID + ":coal_generator");
        GameRegistry.registerTileEntity(TileSolarGenerator.class, MODID + ":solar_generator"); GameRegistry.registerTileEntity(TileMachine.class, MODID + ":machine"); GameRegistry.registerWorldGenerator(new OreWorldGenerator(), 0);
        GuiHandler.register();
        proxy.preInit(); }
    @Mod.EventHandler public void init(FMLInitializationEvent event) {
        GameRegistry.addSmelting(ModBlocks.COPPER_ORE, new ItemStack(ModItems.COPPER_INGOT), 0.7F);
        GameRegistry.addSmelting(ModBlocks.TIN_ORE, new ItemStack(ModItems.TIN_INGOT), 0.7F);
        GameRegistry.addSmelting(ModBlocks.LEAD_ORE, new ItemStack(ModItems.LEAD_INGOT), 0.7F);
        GameRegistry.addSmelting(ModBlocks.SILVER_ORE, new ItemStack(ModItems.SILVER_INGOT), 0.7F);
        GameRegistry.addSmelting(ModItems.COPPER_DUST, new ItemStack(ModItems.COPPER_INGOT), 0.35F);
        GameRegistry.addSmelting(ModItems.TIN_DUST, new ItemStack(ModItems.TIN_INGOT), 0.35F);
        GameRegistry.addSmelting(ModItems.LEAD_DUST, new ItemStack(ModItems.LEAD_INGOT), 0.35F);
        GameRegistry.addSmelting(ModItems.SILVER_DUST, new ItemStack(ModItems.SILVER_INGOT), 0.35F);
        registerAlloyArmorRecipes();
        proxy.init();
    }
    private static void registerAlloyArmorRecipes() {
        GameRegistry.addShapedRecipe(new net.minecraft.util.ResourceLocation(MODID, "alloy_helmet"), null,
                new ItemStack(ModItems.ALLOY_HELMET), "AAA", "A A", 'A', ModItems.ALLOY_INGOT);
        GameRegistry.addShapedRecipe(new net.minecraft.util.ResourceLocation(MODID, "alloy_chestplate"), null,
                new ItemStack(ModItems.ALLOY_CHESTPLATE), "A A", "AAA", "AAA", 'A', ModItems.ALLOY_INGOT);
        GameRegistry.addShapedRecipe(new net.minecraft.util.ResourceLocation(MODID, "alloy_leggings"), null,
                new ItemStack(ModItems.ALLOY_LEGGINGS), "AAA", "A A", "A A", 'A', ModItems.ALLOY_INGOT);
        GameRegistry.addShapedRecipe(new net.minecraft.util.ResourceLocation(MODID, "alloy_boots"), null,
                new ItemStack(ModItems.ALLOY_BOOTS), "A A", "A A", 'A', ModItems.ALLOY_INGOT);
    }

}
