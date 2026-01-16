package org.ReDiego0.staffTools

import org.ReDiego0.staffTools.modules.vanish.VanishCommand
import org.ReDiego0.staffTools.modules.vanish.VanishListener
import org.ReDiego0.staffTools.modules.vanish.VanishManager
import org.bukkit.plugin.java.JavaPlugin

class StaffTools : JavaPlugin() {

    override fun onEnable() {
        saveDefaultConfig()
        val vanishManager = VanishManager(this)

        val vanishCommand = VanishCommand(vanishManager, this)
        getCommand("vanish")?.setExecutor(vanishCommand)

        val vanishListener = VanishListener(vanishManager)
        server.pluginManager.registerEvents(vanishListener, this)

    }

    override fun onDisable() {
    }
}
