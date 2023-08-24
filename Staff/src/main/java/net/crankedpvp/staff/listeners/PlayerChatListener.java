package net.crankedpvp.staff.listeners;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.staff.StaffPlugin;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

public class PlayerChatListener implements Listener {

    private final StaffPlugin plugin;
    public PlayerChatListener(StaffPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void playerChat(AsyncPlayerChatEvent event) {
        if(this.plugin.getGhostMuteManager().isPlayerInGhostMute(event.getPlayer())) {
            event.setCancelled(true);
            for(Player onlinePlayer : this.plugin.getServer().getOnlinePlayers()) {
                if(onlinePlayer.hasPermission("ghostmute.see")) {
                    onlinePlayer.sendMessage(CC.translate("&d&l[GM] &fThe player &5" + event.getPlayer().getName() + " &ftried to say: " + event.getMessage()));
                }
            }
        }
    }
}
