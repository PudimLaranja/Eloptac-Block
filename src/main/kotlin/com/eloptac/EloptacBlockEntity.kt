package com.eloptac

import com.eloptac.MathUtil.toVec3
import com.geckolib.animatable.GeoBlockEntity
import com.geckolib.animatable.instance.AnimatableInstanceCache
import com.geckolib.animatable.manager.AnimatableManager
import com.geckolib.animation.AnimationController
import com.geckolib.animation.RawAnimation
import com.geckolib.animation.`object`.PlayState
import com.geckolib.animation.state.AnimationTest
import com.geckolib.constant.dataticket.DataTicket
import com.geckolib.util.GeckoLibUtil
import net.minecraft.core.BlockPos
import net.minecraft.world.entity.Crackiness
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.state.BlockState
import kotlin.math.PI
import kotlin.math.atan2

class EloptacBlockEntity(pos: BlockPos, blockState: BlockState)
: BlockEntity(ModBlocks.ELOPTAC_BLOCK_ENTITY,pos,blockState), GeoBlockEntity
{

    private val logger = Eloptac.LOGGER

    private val geoCache = GeckoLibUtil.createInstanceCache(this)

    companion object Static {
        @JvmField val NEAREST_PLAYER_DIR = DataTicket.create("eloptac_nearest_player", Float::class.java)
        @JvmField val ACTIVE = DataTicket.create("eloptac_active", Boolean::class.java)
        @JvmField val ACTIVED_ONCE = DataTicket.create("eloptac_actived_once", Boolean::class.java)

        @JvmField val INITIALIZATION_IDLE = RawAnimation.begin().thenLoop("idle")
        @JvmField val IDLE = RawAnimation.begin().thenPlay("stopspin").thenLoop("idle")
        @JvmField val BOOST = RawAnimation.begin().thenPlay("startspin").thenLoop("boost")

        const val BOOST_HEIGHT = 45.0
    }

    val position get() = this.worldPosition.toVec3().add(0.5, 0.5, 0.5)


    val nearestPlayer get() = with(position) {
        level!!.getNearestPlayer(x,y,z,45.0,false)
    }

    var nearestPlayerDir: Float = 0.0f
        get() {
            val nearestPlayer = nearestPlayer ?: return field

            val playerPos = nearestPlayer.position()

            val dirToPlayer = position.subtract(playerPos).normalize().yRot(0.4f)

            val angleToPlayer = atan2(dirToPlayer.z, dirToPlayer.x) + PI + PI/2

            field = -angleToPlayer.toFloat()

            return field
        }

    var active = false
        set(value) {
            field = value
            if (value) activatedOnce = true
        }

    var activatedOnce = false
        private set

    override fun registerControllers(controllers: AnimatableManager.ControllerRegistrar) {
        controllers.addAnimation {


            if (it.getData(ACTIVED_ONCE) == false) {
                it.setAndContinue(INITIALIZATION_IDLE)
            }
            else if (it.getData(ACTIVE) == true) {
                it.setAndContinue(BOOST)
            }
            else {
                it.setAndContinue(IDLE)
            }

        }
    }


    override fun getAnimatableInstanceCache(): AnimatableInstanceCache {
        return this.geoCache
    }

    fun AnimatableManager.ControllerRegistrar.addAnimation(stateHandler: (test: AnimationTest<EloptacBlockEntity>) -> PlayState) {
       this.add(AnimationController(stateHandler))
    }

}