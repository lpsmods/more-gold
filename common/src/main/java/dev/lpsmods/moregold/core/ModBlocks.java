package dev.lpsmods.moregold.core;

import com.mrcrayfish.framework.api.registry.RegistryContainer;
import com.mrcrayfish.framework.api.registry.RegistryEntry;
import dev.lpsmods.moregold.Constants;
import dev.lpsmods.moregold.block.GoldenFruitCropBlock;
import dev.lpsmods.moregold.world.tree.GoldenFruitSaplingGenerator;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;

@RegistryContainer
public class ModBlocks {
    public static final RegistryEntry<Block> GOLDEN_WOOD;
    public static final RegistryEntry<Block> STRIPPED_GOLDEN_WOOD;
    public static final RegistryEntry<Block> GOLDEN_LOG;
    public static final RegistryEntry<Block> STRIPPED_GOLDEN_LOG;
    public static final RegistryEntry<Block> GOLDEN_FRUIT_SAPLING;
    public static final RegistryEntry<Block> GOLDEN_FRUIT_CROP;
    public static final RegistryEntry<Block> GOLDEN_FRUIT_SEEDS;

    private static RegistryEntry<Block> createBlockItem(String name) {
        return RegistryEntry.blockWithItem(ModUtils.id(name), () -> new Block(BlockBehaviour.Properties.of().instrument(NoteBlockInstrument.HAT).strength(0.3f).sound(SoundType.WOOD)));
    }

    static {
        GOLDEN_WOOD = createBlockItem("golden_wood");
        STRIPPED_GOLDEN_WOOD = createBlockItem("stripped_golden_wood");
        GOLDEN_LOG = createBlockItem("golden_log");
        STRIPPED_GOLDEN_LOG = createBlockItem("stripped_golden_log");
        GOLDEN_FRUIT_SAPLING = createBlockItem("golden_fruit_sapling");
        GOLDEN_FRUIT_CROP = createBlockItem("golden_fruit_crop");
        GOLDEN_FRUIT_SEEDS = createBlockItem("golden_fruit_seeds");
    }
}
