package br.com.mikael8367.importationtech.block;

import br.com.mikael8367.importationtech.ImportationTech;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;

public class BlockMineralOre extends Block {
    public BlockMineralOre(String name) {
        super(Material.ROCK);
        setRegistryName(ImportationTech.MODID, name);
        setUnlocalizedName(ImportationTech.MODID + "." + name);
        setHardness(3.0F);
        setResistance(5.0F);
        setHarvestLevel("pickaxe", 1);
        setCreativeTab(CreativeTabs.BUILDING_BLOCKS);
    }
}
