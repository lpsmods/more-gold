package dev.lpsmods.moregold;

import dev.lpsmods.moregold.datafixer.FabricLegacyIds;
import net.fabricmc.api.ModInitializer;

public class MoreGold implements ModInitializer {
    
    @Override
    public void onInitialize() {
        Bootstrap.init();
        FabricLegacyIds.registerLegacyAliases();
    }
}
