package com.eloptac.client

import com.eloptac.Eloptac
import com.eloptac.EloptacBlockEntity
import com.geckolib.model.DefaultedBlockGeoModel
import com.geckolib.renderer.base.GeoRenderState

class EloptacModel : DefaultedBlockGeoModel<EloptacBlockEntity>(Eloptac.id("eloptac")) {

    override fun addAdditionalStateData(
        animatable: EloptacBlockEntity,
        relatedObject: Any?,
        renderState: GeoRenderState
    ) {
        renderState.addGeckolibData(EloptacBlockEntity.NEAREST_PLAYER_DIR,animatable.nearestPlayerDir)
        renderState.addGeckolibData(EloptacBlockEntity.ACTIVE, animatable.active)
        renderState.addGeckolibData(EloptacBlockEntity.ACTIVED_ONCE, animatable.activatedOnce)
    }

}