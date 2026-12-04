package dev.lpsmods.moregold.block;


import net.minecraft.world.level.block.CropBlock;

public class GoldenFruitCropBlock extends CropBlock {
    public GoldenFruitCropBlock(Settings settings) {
        super(settings);
    }

    public ItemStack getPickStack(BlockView world, BlockPos pos, BlockState state) {
        return new ItemStack(this);
    }
}
