package dev.lpsmods.moregold.core;


import com.mrcrayfish.framework.api.registry.RegistryContainer;
import com.mrcrayfish.framework.api.registry.RegistryEntry;
import dev.lpsmods.moregold.Constants;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

@RegistryContainer
public class ModCreativeModeTabs {
    public static final RegistryEntry<CreativeModeTab> MAIN;

    static {
        MAIN = RegistryEntry.creativeModeTab(ModUtils.id("main"), builder -> {
            builder.title(Component.translatable("itemGroup."+Constants.MOD_ID));
            builder.icon(() -> new ItemStack(Items.GOLD_INGOT));
            builder.displayItems((CreativeModeTab.ItemDisplayParameters params, CreativeModeTab.Output out) -> {
                out.accept(ModBlocks.GOLDEN_LOG.get());
                out.accept(ModBlocks.STRIPPED_GOLDEN_LOG.get());
                out.accept(ModBlocks.GOLDEN_WOOD.get());
                out.accept(ModBlocks.STRIPPED_GOLDEN_WOOD.get());
                out.accept(ModBlocks.GOLDEN_FRUIT_SAPLING.get());
                out.accept(ModBlocks.GOLDEN_FRUIT_SEEDS.get());
                out.accept(ModItems.GOLDEN_BANANA.get());
                out.accept(ModItems.GOLDEN_GRAPE.get());
                out.accept(ModItems.GOLDEN_LEMON.get());
                out.accept(ModItems.GOLDEN_ORANGE.get());
                out.accept(ModItems.GOLDEN_STRAWBERRY.get());
                out.accept(ModItems.ENCHANTED_GOLDEN_BANANA.get());
                out.accept(ModItems.ENCHANTED_GOLDEN_GRAPE.get());
                out.accept(ModItems.ENCHANTED_GOLDEN_LEMON.get());
                out.accept(ModItems.ENCHANTED_GOLDEN_ORANGE.get());
                out.accept(ModItems.ENCHANTED_GOLDEN_STRAWBERRY.get());
            });
        });
    }
}
