package br.com.mikael8367.importationtech.block;
import br.com.mikael8367.importationtech.ImportationTech;
import br.com.mikael8367.importationtech.block.BlockSolarGenerator;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.registries.IForgeRegistry;
import java.util.ArrayList; import java.util.List;
@Mod.EventBusSubscriber(modid=ImportationTech.MODID)
public final class ModBlocks {
    public static final List<Block> BLOCKS = new ArrayList<>();
    public static final List<Item> ITEMS = new ArrayList<>();
    public static final Block GENERATOR=add(new BlockGenerator());
    public static final Block SOLAR_GENERATOR=add(new BlockSolarGenerator());
    public static final Block CRUSHER=add(new BlockMachine("crusher", Material.IRON));
    public static final Block ALLOY_FURNACE=add(new BlockMachine("alloy_furnace", Material.IRON));
    public static final Block ELECTRIC_FURNACE=add(new BlockMachine("electric_furnace", Material.IRON));
    public static final Block COPPER_ORE=add(new BlockMineralOre("copper_ore"));
    public static final Block TIN_ORE=add(new BlockMineralOre("tin_ore"));
    public static final Block LEAD_ORE=add(new BlockMineralOre("lead_ore"));
    public static final Block SILVER_ORE=add(new BlockMineralOre("silver_ore"));
    public static final Block SILVER_ORE=add(new BlockMineralOre("silver_ore"));
    private static Block add(Block b){b.setCreativeTab(ImportationTech.CREATIVE_TAB); BLOCKS.add(b); ITEMS.add(new ItemBlock(b).setRegistryName(b.getRegistryName()).setCreativeTab(ImportationTech.CREATIVE_TAB)); return b;}
    public static void init() {}
    @SubscribeEvent public static void register(RegistryEvent.Register<Block> e){for(Block b:BLOCKS)e.getRegistry().register(b);}
    @SubscribeEvent public static void registerItems(RegistryEvent.Register<Item> e){for(Item i:ITEMS)e.getRegistry().register(i);}
}
