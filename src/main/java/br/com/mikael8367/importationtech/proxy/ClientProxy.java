package br.com.mikael8367.importationtech.proxy;
import br.com.mikael8367.importationtech.block.ModBlocks;
import br.com.mikael8367.importationtech.item.ModItems;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
public class ClientProxy extends CommonProxy {
    @Override public void preInit() {
        for (Item item : ModItems.ITEMS) ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation(item.getRegistryName(), "inventory"));
        for (Item item : ModBlocks.ITEMS) ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation(item.getRegistryName(), "inventory"));
    }
}
