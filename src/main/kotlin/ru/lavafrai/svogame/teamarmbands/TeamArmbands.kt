@file:Suppress("DEPRECATION", "removal")

package ru.lavafrai.svogame.teamarmbands

import com.mojang.logging.LogUtils
import net.minecraft.client.renderer.entity.player.PlayerRenderer
import net.minecraftforge.client.event.EntityRenderersEvent
import net.minecraftforge.eventbus.api.SubscribeEvent
import net.minecraftforge.fml.common.Mod
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent
import net.minecraftforge.api.distmarker.Dist
import net.minecraft.world.entity.player.Player
import net.minecraft.client.renderer.entity.EntityRenderer
import thedarkcolour.kotlinforforge.forge.MOD_BUS


@Mod(TeamArmbands.MODID)
class TeamArmbands {
    companion object {
        const val MODID = "teamarmbands"
        private val LOGGER = LogUtils.getLogger()
        private lateinit var instance: TeamArmbands

        @JvmStatic
        fun getInstance(): TeamArmbands {
            return instance
        }
    }


    init {
        initializeMod()
    }

    fun initializeMod() {
        instance = this
        MOD_BUS.addListener(this::commonSetup)
    }

    private fun commonSetup(@Suppress("UNUSED_PARAMETER") event: FMLCommonSetupEvent) {
        LOGGER.info("Team Armbands mod started.")
    }
}

@Mod.EventBusSubscriber(modid = TeamArmbands.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = [Dist.CLIENT])
object ClientModEvents {
    @SubscribeEvent
    fun registerLayerDefinitions(event: EntityRenderersEvent.RegisterLayerDefinitions) {
        event.registerLayerDefinition(ArmbandModel.LAYER_LOCATION, { ArmbandModel.createBodyLayer(false) })
        event.registerLayerDefinition(ArmbandModel.LAYER_LOCATION_SLIM, { ArmbandModel.createBodyLayer(true) })
    }

    @SubscribeEvent
    fun addLayers(event: EntityRenderersEvent.AddLayers) {
        for (skinName in event.skins) {
            val renderer: EntityRenderer<out Player>? = event.getSkin(skinName)
            if (renderer is PlayerRenderer) {
                val layerLocation = if (skinName == "slim") ArmbandModel.LAYER_LOCATION_SLIM else ArmbandModel.LAYER_LOCATION
                renderer.addLayer(ArmbandLayer(renderer, ArmbandModel(event.entityModels.bakeLayer(layerLocation))))
            }
        }
    }
}
