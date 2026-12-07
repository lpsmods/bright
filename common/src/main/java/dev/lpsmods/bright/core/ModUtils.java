package dev.lpsmods.bright.core;

import dev.lpsmods.bright.Constants;
import net.minecraft.resources.ResourceLocation;

/**
 * Author: legopitstop
 */
public class ModUtils {
    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, path);
    }
}
