package br.com.mikael8367.importationtech.world;

import java.util.Random;
import br.com.mikael8367.importationtech.block.ModBlocks;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.gen.feature.WorldGenMinable;
import net.minecraftforge.fml.common.IWorldGenerator;

public class OreWorldGenerator implements IWorldGenerator {
    private static final IBlockState COPPER_ORE = ModBlocks.COPPER_ORE.getDefaultState();
    private static final IBlockState TIN_ORE = ModBlocks.TIN_ORE.getDefaultState();
    private static final IBlockState LEAD_ORE = ModBlocks.LEAD_ORE.getDefaultState();
    private static final IBlockState SILVER_ORE = ModBlocks.SILVER_ORE.getDefaultState();
    private static final IBlockState SILVER_ORE = ModBlocks.SILVER_ORE.getDefaultState();
    private static final WorldGenMinable COPPER_VEIN = new WorldGenMinable(COPPER_ORE, 7, state -> state.getBlock() == Blocks.STONE);
    private static final WorldGenMinable TIN_VEIN = new WorldGenMinable(TIN_ORE, 6, state -> state.getBlock() == Blocks.STONE);
    private static final WorldGenMinable LEAD_VEIN = new WorldGenMinable(LEAD_ORE, 5, state -> state.getBlock() == Blocks.STONE);
    private static final WorldGenMinable SILVER_VEIN = new WorldGenMinable(SILVER_ORE, 4, state -> state.getBlock() == Blocks.STONE);
    private static final WorldGenMinable SILVER_VEIN = new WorldGenMinable(SILVER_ORE, 4, state -> state.getBlock() == Blocks.STONE);

    @Override
    public void generate(Random random, int chunkX, int chunkZ, World world,
                         IChunkGenerator chunkGenerator, IChunkProvider chunkProvider) {
        if (world.provider.getDimension() != 0) {
            return;
        }
        generateVeins(COPPER_VEIN, world, random, chunkX, chunkZ, 7, 8, 48);
        generateVeins(TIN_VEIN, world, random, chunkX, chunkZ, 6, 6, 40);
        generateVeins(LEAD_VEIN, world, random, chunkX, chunkZ, 4, 5, 32);
        generateVeins(SILVER_VEIN, world, random, chunkX, chunkZ, 3, 12, 36);
        generateVeins(SILVER_VEIN, world, random, chunkX, chunkZ, 3, 12, 36);
    }

    private void generateVeins(WorldGenMinable generator, World world, Random random,
                               int chunkX, int chunkZ, int attempts, int minY, int maxY) {
        int heightRange = maxY - minY + 1;
        for (int i = 0; i < attempts; i++) {
            int x = (chunkX << 4) + random.nextInt(16);
            int y = minY + random.nextInt(heightRange);
            int z = (chunkZ << 4) + random.nextInt(16);
            generator.generate(world, random, new BlockPos(x, y, z));
        }
    }
}
