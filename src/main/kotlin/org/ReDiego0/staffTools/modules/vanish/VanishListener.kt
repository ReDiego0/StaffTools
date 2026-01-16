package org.ReDiego0.staffTools.modules.vanish

import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerJoinEvent

class VanishListener(private val vanishManager: VanishManager) : Listener {
    @EventHandler
    fun onJoin(event: PlayerJoinEvent) {
        vanishManager.hideVanishedFrom(event.player)
    }

}