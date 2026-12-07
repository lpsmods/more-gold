package dev.lpsmods.moregold.datafixer;

import dev.lpsmods.moregold.Constants;
import net.minecraft.resources.ResourceLocation;

import java.util.List;
import java.util.stream.Stream;

public class LegacyIds {
    public static final List<String> BLOCKS = List.of(
        "golden_fruit_crop",
        "golden_fruit_sapling",
        "golden_log",
        "stripped_golden_log",
        "golden_wood",
        "stripped_golden_wood"
    );
    private static final List<String> STANDALONE_ITEMS = List.of(
        "golden_banana",
        "golden_grape",
        "golden_lemon",
        "golden_orange",
        "golden_strawberry",
        "enchanted_golden_banana",
        "enchanted_golden_grape",
        "enchanted_golden_lemon",
        "enchanted_golden_orange",
        "enchanted_golden_strawberry"
    );
    public static final List<String> ITEMS = Stream.concat(BLOCKS.stream(), STANDALONE_ITEMS.stream()).toList();

    public static ResourceLocation oldId(String path) {
        return ResourceLocation.fromNamespaceAndPath("moregold", path);
    }

    public static ResourceLocation newId(String path) {
        return ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, path);
    }

    private LegacyIds() {}
}
