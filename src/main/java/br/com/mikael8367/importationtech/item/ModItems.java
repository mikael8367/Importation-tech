package br.com.mikael8367.importationtech.item;
import br.com.mikael8367.importationtech.ImportationTech;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemHoe;
import net.minecraft.item.ItemShears;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.init.SoundEvents;
import net.minecraftforge.common.util.EnumHelper;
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
    public static final Item SILVER_INGOT = add("silver_ingot");
    public static final Item COPPER_DUST = add("copper_dust");
    public static final Item TIN_DUST = add("tin_dust");
    public static final Item LEAD_DUST = add("lead_dust");
    public static final Item SILVER_DUST = add("silver_dust");
    public static final Item NICKEL_INGOT = add("nickel_ingot");
    public static final Item NICKEL_DUST = add("nickel_dust");
    public static final Item NICKEL_NUGGET = add("nickel_nugget");
    public static final Item COPPER_NUGGET = add("copper_nugget");
    public static final Item TIN_NUGGET = add("tin_nugget");
    public static final Item LEAD_NUGGET = add("lead_nugget");
    public static final Item SILVER_NUGGET = add("silver_nugget");
    public static final Item ALLOY_NUGGET = add("alloy_nugget");
    public static final Item ALLOY_INGOT = add("alloy_ingot");
    public static final Item CIRCUIT = add("basic_circuit");
    public static final Item MACHINE_FRAME = add("machine_frame");
    public static final Item.ToolMaterial ALLOY_TOOL = EnumHelper.addToolMaterial("ALLOY", 2, 650, 8.0F, 3.0F, 14);
    public static final Item ALLOY_SWORD = addSword("alloy_sword");
    public static final Item ALLOY_PICKAXE = addPickaxe("alloy_pickaxe");
    public static final Item ALLOY_SHOVEL = addShovel("alloy_shovel");
    public static final Item ALLOY_AXE = addAxe("alloy_axe");
    public static final Item ALLOY_HOE = addHoe("alloy_hoe");
    public static final Item ALLOY_SHEARS = addShears("alloy_shears");
    public static final ItemArmor.ArmorMaterial ALLOY_ARMOR = EnumHelper.addArmorMaterial("ALLOY", ImportationTech.MODID + ":alloy", 34, new int[]{3, 8, 6, 3}, 12, SoundEvents.ITEM_ARMOR_EQUIP_IRON, 1.0F);
    public static final Item ALLOY_HELMET = addArmor("alloy_helmet", EntityEquipmentSlot.HEAD);
    public static final Item ALLOY_CHESTPLATE = addArmor("alloy_chestplate", EntityEquipmentSlot.CHEST);
    public static final Item ALLOY_LEGGINGS = addArmor("alloy_leggings", EntityEquipmentSlot.LEGS);
    public static final Item ALLOY_BOOTS = addArmor("alloy_boots", EntityEquipmentSlot.FEET);
    private static Item addShears(String name) {
        Item item = new ItemShears().setRegistryName(ImportationTech.MODID, name)
                .setUnlocalizedName(ImportationTech.MODID + "." + name).setCreativeTab(ImportationTech.CREATIVE_TAB);
        ITEMS.add(item);
        return item;
    }
    private static Item addHoe(String name) {
        Item item = new ItemHoe(ALLOY_TOOL).setRegistryName(ImportationTech.MODID, name)
                .setUnlocalizedName(ImportationTech.MODID + "." + name).setCreativeTab(ImportationTech.CREATIVE_TAB);
        ITEMS.add(item);
        return item;
    }
    private static final class AlloyAxe extends ItemAxe {
        private AlloyAxe() { super(ALLOY_TOOL, 7.0F, -3.0F); }
    }
    private static Item addAxe(String name) {
        Item item = new AlloyAxe().setRegistryName(ImportationTech.MODID, name)
                .setUnlocalizedName(ImportationTech.MODID + "." + name).setCreativeTab(ImportationTech.CREATIVE_TAB);
        ITEMS.add(item);
        return item;
    }
    private static final class AlloyShovel extends ItemSpade {
        private AlloyShovel() { super(ALLOY_TOOL); }
    }
    private static Item addShovel(String name) {
        Item item = new AlloyShovel().setRegistryName(ImportationTech.MODID, name)
                .setUnlocalizedName(ImportationTech.MODID + "." + name).setCreativeTab(ImportationTech.CREATIVE_TAB);
        ITEMS.add(item);
        return item;
    }
    private static final class AlloyPickaxe extends ItemPickaxe {
        private AlloyPickaxe() { super(ALLOY_TOOL); }
    }
    private static Item addPickaxe(String name) {
        Item item = new AlloyPickaxe().setRegistryName(ImportationTech.MODID, name)
                .setUnlocalizedName(ImportationTech.MODID + "." + name).setCreativeTab(ImportationTech.CREATIVE_TAB);
        ITEMS.add(item);
        return item;
    }
    private static Item addSword(String name) {
        Item item = new ItemSword(ALLOY_TOOL).setRegistryName(ImportationTech.MODID, name)
                .setUnlocalizedName(ImportationTech.MODID + "." + name).setCreativeTab(ImportationTech.CREATIVE_TAB);
        ITEMS.add(item);
        return item;
    }
    private static Item addArmor(String name, EntityEquipmentSlot slot) {
        Item item = new ItemArmor(ALLOY_ARMOR, 0, slot).setRegistryName(ImportationTech.MODID, name)
                .setUnlocalizedName(ImportationTech.MODID + "." + name).setCreativeTab(ImportationTech.CREATIVE_TAB);
        ITEMS.add(item);
        return item;
    }
    private static Item add(String name) { Item i = new Item().setRegistryName(ImportationTech.MODID,name).setUnlocalizedName(ImportationTech.MODID+"."+name).setCreativeTab(ImportationTech.CREATIVE_TAB); ITEMS.add(i); return i; }
    public static void init() {}
    @SubscribeEvent public static void register(RegistryEvent.Register<Item> e) { for(Item i:ITEMS)e.getRegistry().register(i); }
}
