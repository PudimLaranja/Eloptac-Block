package com.eloptac.client;

import com.eloptac.EloptacBlockEntity;
import com.eloptac.MathUtil;
import com.geckolib.animation.state.BoneSnapshot;
import com.geckolib.renderer.GeoBlockRenderer;
import com.geckolib.renderer.base.BoneSnapshots;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.renderer.base.RenderPassInfo;
import com.geckolib.renderer.layer.builtin.AutoGlowingGeoLayer;
import net.minecraft.advancements.criterion.BrewedPotionTrigger;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Objects;
import java.util.Optional;

public class EloptacBlockEntityRenderer<R extends BlockEntityRenderState & GeoRenderState>
        extends GeoBlockRenderer<EloptacBlockEntity, @NonNull R>
{
    private static final Logger log = LoggerFactory.getLogger(EloptacBlockEntityRenderer.class);

    public EloptacBlockEntityRenderer(BlockEntityRendererProvider.Context context) {

        super(context, new EloptacModel());

        withRenderLayer(new AutoGlowingGeoLayer(this));

    }

    @Override
    public void applyAnimationControllers(RenderPassInfo<@NonNull R> renderPassInfo, BoneSnapshots boneSnapshots) {

        renderPassInfo.addBoneUpdater((renderInfo, snapshots) -> {
            if (Boolean.FALSE.equals(renderInfo.getGeckolibData(EloptacBlockEntity.ACTIVE))) {
                snapshots.get("root").ifPresent((root) -> {
                    float playerRot = Objects.requireNonNull(renderPassInfo.getGeckolibData(EloptacBlockEntity.NEAREST_PLAYER_DIR));


                    root.setRotation(0, playerRot, 0);
                });
            }

        });

        super.applyAnimationControllers(renderPassInfo, boneSnapshots);
    }

    @Override
    public @Nullable RenderType getRenderType(@NonNull R renderState, Identifier texture) {
        return RenderTypes.entityTranslucentEmissive(texture);
    }
}
