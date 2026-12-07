package dev.lpsmods.bright;

import com.mrcrayfish.framework.FrameworkSetup;
import dev.lpsmods.bright.datafixer.FabricLegacyIds;
import net.fabricmc.api.ModInitializer;

public class BrightMod implements ModInitializer {
    
    @Override
    public void onInitialize() {
        FrameworkSetup.run();
        FabricLegacyIds.registerLegacyAliases();
    }
}
