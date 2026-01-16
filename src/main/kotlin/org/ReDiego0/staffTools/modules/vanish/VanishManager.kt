package org.ReDiego0.staffTools.modules.vanish

import org.bukkit.Bukkit
import org.bukkit.entity.Player
import org.bukkit.plugin.java.JavaPlugin
import java.util.UUID

class VanishManager (private val plugin: JavaPlugin){
    private val uuidList: MutableSet<UUID> = mutableSetOf()

    fun hideVanishedFrom(observer: Player) {
        uuidList.forEach { uuid ->
            val vanishedPlayer = Bukkit.getPlayer(uuid)
            if (vanishedPlayer != null) {
                observer.hidePlayer(this.plugin, vanishedPlayer)
            }
        }
    }

    fun setVanished(player: Player, state: Boolean) {
        if (state) {
            uuidList.add(player.uniqueId)
            vanish(player)

        } else {
            uuidList.remove(player.uniqueId)
            unVanish(player)
        }
    }

    fun isVanished(player: Player) = uuidList.contains(player.uniqueId)

    private fun vanish(player: Player) {
        Bukkit.getOnlinePlayers().forEach { onlinePlayer ->
            onlinePlayer.hidePlayer(this.plugin, player)
        }
    }

    private fun unVanish(player: Player) {
        Bukkit.getOnlinePlayers().forEach { onlinePlayer ->
            onlinePlayer.showPlayer(this.plugin, player)
        }
    }
}