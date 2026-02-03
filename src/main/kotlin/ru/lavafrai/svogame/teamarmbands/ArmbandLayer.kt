package ru.lavafrai.svogame.teamarmbands

import com.mojang.blaze3d.vertex.PoseStack
import net.minecraft.client.model.PlayerModel
import net.minecraft.client.player.AbstractClientPlayer
import net.minecraft.client.renderer.MultiBufferSource
import net.minecraft.client.renderer.RenderType
import net.minecraft.client.renderer.entity.layers.RenderLayer
import net.minecraft.client.renderer.entity.player.PlayerRenderer
import net.minecraft.client.renderer.texture.OverlayTexture
import net.minecraft.resources.ResourceLocation

class ArmbandLayer(
    renderer: PlayerRenderer,
    private val model: ArmbandModel
): RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>>(renderer) {
    override fun render(
        poseStack: PoseStack,
        buffer: MultiBufferSource,
        packedLight: Int,
        entity: AbstractClientPlayer,
        limbSwing: Float,
        limbSwingAmount: Float,
        partialTick: Float,
        ageInTicks: Float,
        netHeadYaw: Float,
        headPitch: Float
    ) {
        if (!ArmbandColorManager.shouldRender(entity)) return

        val parentModel = this.parentModel
        model.setProperties(parentModel.leftArm)
        val vertexConsumer = buffer.getBuffer(RenderType.entityCutoutNoCull(ResourceLocation("minecraft", "textures/block/white_wool.png")))

        val color = ArmbandColorManager.getColor(entity)
        val r = ((color shr 16) and 0xFF) / 255.0f
        val g = ((color shr 8) and 0xFF) / 255.0f
        val b = (color and 0xFF) / 255.0f

        model.renderToBuffer(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY, r, g, b, 1.0f)
    }
}