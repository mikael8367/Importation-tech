package br.com.mikael8367.importationtech.item;
import br.com.mikael8367.importationtech.ImportationTech;
import net.minecraft.item.Item;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;
import java.util.ArrayList; import java.util.List;
@Mod.EventBusSubscriber(modid=ImportationTech.MODID)
public final class ModItems {
    public static final List<Item> ITEMS = new ArrayList<>();
    public static final Item COPPER_INGOT = add("copper_ingot");
    public static final Item TIN_INGOT = add("tin_ingot");
    public static final Item LEAD_INGOT = add("lead_ingot");
    public static final Item COPPER_DUST = add("copper_dust");
    public static final Item TIN_DUST = add("tin_dust");
    public static final Item LEAD_DUST = add("lead_dust");
    public static final Item ALLOY_INGOT = add("alloy_ingot");
    public static final Item CIRCUIT = add("basic_circuit");
    public static final Item MACHINE_FRAME = add("machine_frame");
    private static Item add(String name) { Item i = new Item().setRegistryName(ImportationTech.MODID,name).setUnlocalizedName(ImportationTech.MODID+"."+name).setCreativeTab(ImportationTech.CREATIVE_TAB); ITEMS.add(i); return i; }
    public static void init() {}
    @SubscribeEvent public static void register(RegistryEvent.Register<Item> e) { for(Item i:ITEMS)e.getRegistry().register(i); }
}
