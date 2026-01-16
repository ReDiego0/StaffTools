package org.ReDiego0.staffTools.modules.vanish

import org.ReDiego0.staffTools.utils.ChatUtil
import org.bukkit.command.Command
import org.bukkit.command.CommandExecutor
import org.bukkit.command.CommandSender
import org.bukkit.entity.Player
import org.bukkit.plugin.java.JavaPlugin

class VanishCommand (private val vanishManager : VanishManager, private val plugin : JavaPlugin) : CommandExecutor{

    override fun onCommand(sender: CommandSender, command: Command, label: String, args: Array<out String>): Boolean {
        if (sender !is Player) {

            sender.sendMessage(ChatUtil.format(plugin.config.getString("strings.only-players") ?: "Error de configuración (15:124)"))
            return true
        }
        if (!sender.hasPermission("StaffTools.vanish")) {
            sender.sendMessage(ChatUtil.format(plugin.config.getString("strings.dont-have-permission") ?: "Error de configuración (19:132)"))
            return true
        }

        if (vanishManager.isVanished(sender)) {
            vanishManager.setVanished(sender, false)
            sender.sendMessage(ChatUtil.format(plugin.config.getString("strings.disabled") ?: "Error de configuración (25:120)"))
        } else {
            vanishManager.setVanished(sender, true)
            sender.sendMessage(ChatUtil.format(plugin.config.getString("strings.enabled") ?: "Error de configuración (28:119)"))
        }

        return true
    }
}