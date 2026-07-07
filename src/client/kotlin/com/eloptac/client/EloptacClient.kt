package com.eloptac.client

import com.eloptac.ModBlocks
import net.fabricmc.api.ClientModInitializer
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers

object EloptacClient : ClientModInitializer {
	override fun onInitializeClient() {
		ModRenderers.register()
	}
}