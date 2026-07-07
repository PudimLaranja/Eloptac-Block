package com.eloptac.client;

import com.eloptac.ModBlocks;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;

public class ModRenderers {
    public static void register() {
        BlockEntityRenderers.register(ModBlocks.ELOPTAC_BLOCK_ENTITY, EloptacBlockEntityRenderer::new);
    }
}
