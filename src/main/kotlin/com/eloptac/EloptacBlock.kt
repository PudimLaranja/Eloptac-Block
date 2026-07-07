package com.eloptac

import com.eloptac.MathUtil.toVec3
import com.mojang.serialization.MapCodec
import net.minecraft.core.BlockPos
import net.minecraft.core.particles.ParticleOptions
import net.minecraft.core.particles.ParticleTypes
import net.minecraft.server.level.ParticleStatus
import net.minecraft.world.entity.MoverType
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.BaseEntityBlock
import net.minecraft.world.level.block.EntityBlock
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.entity.BlockEntityTicker
import net.minecraft.world.level.block.entity.BlockEntityType
import net.minecraft.world.level.block.state.BlockBehaviour
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.phys.Vec3
import kotlin.random.Random

class EloptacBlock(properties: BlockBehaviour.Properties) : BaseEntityBlock(properties), EntityBlock {

    private val logger = Eloptac.LOGGER


    override fun newBlockEntity(pos: BlockPos, state: BlockState): BlockEntity {
        return ModBlocks.ELOPTAC_BLOCK_ENTITY.create(pos,state)
    }

    override fun <T : BlockEntity> getTicker(
        level: Level,
        blockState: BlockState,
        type: BlockEntityType<T>
    ): BlockEntityTicker<T>? {
        return createTickerHelper(type, ModBlocks.ELOPTAC_BLOCK_ENTITY) {
            level, blockPos, blockState, entity ->
            blockTick(level, blockPos, blockState, entity)
        }
    }

    fun blockTick(level: Level, blockPos: BlockPos, blockState: BlockState, entity: EloptacBlockEntity) {

        val pos = blockPos.toVec3().add(0.5, 0.0, 0.5)
        val nearestPlayer = entity.nearestPlayer ?: return

        val playerPos = nearestPlayer.position()

        val xzDistance = pos.run { Vec3(x,0.0, z) } .distanceTo(playerPos.run { Vec3(x,0.0,z) })

        val yDistance = playerPos.y - pos.y

        entity.active = xzDistance <= 3 && yDistance <= EloptacBlockEntity.BOOST_HEIGHT


        if (entity.active) {
            var random = Vec3(0.0,0.0, Random.nextDouble())
                .yRot((MathUtil.TAU * Random.nextDouble()).toFloat())
                .add(pos)

            with(random) {level.addParticle(ParticleTypes.SMALL_GUST, true,false, x,y,z, 0.0,0.0,0.0)}

            random = Vec3(0.0,0.0, Random.nextDouble())
                .yRot((MathUtil.TAU * Random.nextDouble()).toFloat())
                .add(pos)

            with(random) {level.addParticle(ParticleTypes.CLOUD, true,false, x,y,z, 0.0,3.0,0.0)}


            entity.level?.players()?.forEach { player ->
                val playerPos = player.position()

                val xzDistance = pos.run { Vec3(x, 0.0, z) } .distanceTo(playerPos.run { Vec3(x,0.0,z) })
                val yDistance = playerPos.y - pos.y

                if (xzDistance <= 0.6 && yDistance <= EloptacBlockEntity.BOOST_HEIGHT) {

                    player.push(0.0,.1,0.0)
                    player.fallDistance = 0.0
                }
            }
        }

    }



    override fun codec(): MapCodec<out BaseEntityBlock> = simpleCodec { EloptacBlock(it) }

}