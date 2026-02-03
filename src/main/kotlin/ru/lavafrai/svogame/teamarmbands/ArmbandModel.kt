package ru.lavafrai.svogame.teamarmbands

import com.mojang.blaze3d.vertex.PoseStack
import com.mojang.blaze3d.vertex.VertexConsumer
import net.minecraft.client.model.EntityModel
import net.minecraft.client.model.geom.ModelLayerLocation
import net.minecraft.client.model.geom.ModelPart
import net.minecraft.client.model.geom.PartPose
import net.minecraft.client.model.geom.builders.CubeDeformation
import net.minecraft.client.model.geom.builders.CubeListBuilder
import net.minecraft.client.model.geom.builders.LayerDefinition
import net.minecraft.client.model.geom.builders.MeshDefinition
import net.minecraft.client.player.AbstractClientPlayer
import net.minecraft.client.renderer.RenderType
import net.minecraft.resources.ResourceLocation

class ArmbandModel(root: ModelPart) : EntityModel<AbstractClientPlayer>(RenderType::entityCutoutNoCull) {
    private val armband: ModelPart = root.getChild("armband")

    companion object {
        val LAYER_LOCATION = ModelLayerLocation(ResourceLocation("teamarmbands", "armband"), "main")
        val LAYER_LOCATION_SLIM = ModelLayerLocation(ResourceLocation("teamarmbands", "armband_slim"), "main")

        const val TOP_OFFSET = 3.0f
        const val RADIUS = 0.6f
        const val LENGTH = 1.0f

        fun createBodyLayer(slim: Boolean): LayerDefinition {
            val meshDefinition = MeshDefinition()
            val partDefinition = meshDefinition.root

            val width = if (slim) 3.0f else 4.0f
            val armTopY = -2.0f

            partDefinition.addOrReplaceChild(
                "armband",
                CubeListBuilder.create().texOffs(0, 0)
                    .addBox(
                        -1.0f,
                        armTopY + TOP_OFFSET,
                        -2.0f,
                        width,
                        LENGTH,
                        4.0f,
                        CubeDeformation(RADIUS)
                    ),
                PartPose.ZERO
            )

            return LayerDefinition.create(meshDefinition, 64, 64)
        }
    }

    override fun setupAnim(
        entity: AbstractClientPlayer,
        limbSwing: Float,
        limbSwingAmount: Float,
        ageInTicks: Float,
        netHeadYaw: Float,
        headPitch: Float
    ) {

    }

    override fun renderToBuffer(
        poseStack: PoseStack,
        vertexConsumer: VertexConsumer,
        packedLight: Int,
        packedOverlay: Int,
        red: Float,
        green: Float,
        blue: Float,
        alpha: Float
    ) {
        armband.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha)
    }

    fun setProperties(arm: ModelPart) {
        armband.copyFrom(arm)
    }
}