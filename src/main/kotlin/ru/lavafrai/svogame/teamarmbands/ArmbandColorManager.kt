package ru.lavafrai.svogame.teamarmbands

import net.minecraft.world.entity.player.Player
import java.util.WeakHashMap

object ArmbandColorManager {
    private val colorCache = WeakHashMap<Player, CachedValue<Int>>()
    private val shouldRenderCache = WeakHashMap<Player, CachedValue<Boolean>>()
    private const val CACHE_DURATION = 2000L // ~100 frames at 60 FPS

    private data class CachedValue<T>(val value: T, val timestamp: Long)

    fun getColor(player: Player): Int {
        val now = System.currentTimeMillis()
        val cached = colorCache[player]
        if (cached != null && now - cached.timestamp < CACHE_DURATION) {
            return cached.value
        }
        val result = calculateColor(player)
        colorCache[player] = CachedValue(result, now)
        return result
    }

    fun shouldRender(player: Player): Boolean {
        val now = System.currentTimeMillis()
        val cached = shouldRenderCache[player]
        if (cached != null && now - cached.timestamp < CACHE_DURATION) {
            return cached.value
        }
        val result = calculateShouldRender(player)
        shouldRenderCache[player] = CachedValue(result, now)
        return result
    }

    fun refreshColor(player: Player) {
        colorCache.remove(player)
        shouldRenderCache.remove(player)
    }

    fun refreshAll() {
        colorCache.clear()
        shouldRenderCache.clear()
    }

    private fun calculateColor(player: Player): Int {
        val team = player.team
        if (team != null) {
            val color = team.color
            if (color.color != null) {
                return color.color!!
            }
        }
        return 0xFF0000
    }

    private fun calculateShouldRender(player: Player): Boolean {
        val team = player.team ?: return false
        return team.color.color != null
    }
}
