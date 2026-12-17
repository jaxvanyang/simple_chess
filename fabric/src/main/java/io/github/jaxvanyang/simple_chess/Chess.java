package io.github.jaxvanyang.simple_chess;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.ResourceLocation;

import static io.github.jaxvanyang.simple_chess.Const.MOD_ID;

public class Chess implements ModInitializer {

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        ModBlocks.initialize();
    }
}
