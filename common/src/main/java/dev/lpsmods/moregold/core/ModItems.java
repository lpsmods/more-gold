package dev.lpsmods.moregold.core;

import com.mrcrayfish.framework.api.registry.RegistryContainer;
import com.mrcrayfish.framework.api.registry.RegistryEntry;
import dev.lpsmods.moregold.Constants;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.food.Foods;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

import java.util.function.Supplier;

// TODO
// - Golden crop should only drop 1 item
// - Golden Logs should have a chance to drop a nugget instead of log?
@RegistryContainer
public class ModItems {
    public static final RegistryEntry<Item> GOLDEN_BANANA;
    public static final RegistryEntry<Item> GOLDEN_GRAPE;
    public static final RegistryEntry<Item> GOLDEN_LEMON;
    public static final RegistryEntry<Item> GOLDEN_ORANGE;
    public static final RegistryEntry<Item> GOLDEN_STRAWBERRY;
    public static final RegistryEntry<Item> ENCHANTED_GOLDEN_BANANA;
    public static final RegistryEntry<Item> ENCHANTED_GOLDEN_GRAPE;
    public static final RegistryEntry<Item> ENCHANTED_GOLDEN_LEMON;
    public static final RegistryEntry<Item> ENCHANTED_GOLDEN_ORANGE;
    public static final RegistryEntry<Item> ENCHANTED_GOLDEN_STRAWBERRY;

    private static RegistryEntry<Item> createItem(String name, Supplier<Item> item) {
        return RegistryEntry.item(ModUtils.id(name), item);
    }

    private static RegistryEntry<Item> createNotch(String name, Item.Properties properties) {
        return createItem(name, () -> new Item(properties.component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true).rarity(Rarity.EPIC)));
    }

    public static void init() {}

    static {
        GOLDEN_BANANA = createItem("golden_banana", () -> new Item(new Item.Properties().food(Foods.GOLDEN_APPLE).rarity(Rarity.RARE)));
        GOLDEN_GRAPE = createItem("golden_grape", () -> new Item(new Item.Properties().food(Foods.GOLDEN_APPLE).rarity(Rarity.RARE)));
        GOLDEN_LEMON = createItem("golden_lemon", () -> new Item(new Item.Properties().food(Foods.GOLDEN_APPLE).rarity(Rarity.RARE)));
        GOLDEN_ORANGE = createItem("golden_orange", () -> new Item(new Item.Properties().food(Foods.GOLDEN_APPLE).rarity(Rarity.RARE)));
        GOLDEN_STRAWBERRY = createItem("golden_strawberry", () -> new Item(new Item.Properties().food(Foods.GOLDEN_APPLE).rarity(Rarity.RARE)));
        ENCHANTED_GOLDEN_BANANA = createNotch("enchanted_golden_banana", new Item.Properties().food(Foods.ENCHANTED_GOLDEN_APPLE));
        ENCHANTED_GOLDEN_GRAPE = createNotch("enchanted_golden_grape", new Item.Properties().food(Foods.ENCHANTED_GOLDEN_APPLE));
        ENCHANTED_GOLDEN_LEMON = createNotch("enchanted_golden_lemon", new Item.Properties().food(Foods.ENCHANTED_GOLDEN_APPLE));
        ENCHANTED_GOLDEN_ORANGE = createNotch("enchanted_golden_orange", new Item.Properties().food(Foods.ENCHANTED_GOLDEN_APPLE));
        ENCHANTED_GOLDEN_STRAWBERRY = createNotch("enchanted_golden_strawberry", new Item.Properties().food(Foods.ENCHANTED_GOLDEN_APPLE));
    }
}
