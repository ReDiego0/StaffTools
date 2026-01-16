package org.ReDiego0.staffTools.utils
import org.bukkit.ChatColor

object ChatUtil {
    fun format(string: String) : String {
        val formattedText = ChatColor.translateAlternateColorCodes('&', string)
        return formattedText
    }
}