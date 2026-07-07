package com.eloptac

import net.minecraft.core.BlockPos
import net.minecraft.world.phys.Vec3
import kotlin.math.PI

object MathUtil {

    const val TAU = PI * 2

    @JvmStatic
    fun lerpAngle (fromRadians:Double, toRadians:Double, progress:Double):Double {
        val from = fromRadians % TAU
        val to = toRadians % TAU

        val shortest_angle=((((to - from) % TAU) + 3 * PI) % TAU) - PI;
        return shortest_angle * progress

    }

    fun BlockPos.toVec3() = Vec3(this.x.toDouble(), this.y.toDouble(), this.z.toDouble())

}