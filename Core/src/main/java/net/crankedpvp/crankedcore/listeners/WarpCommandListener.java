package net.crankedpvp.crankedcore.listeners;

import net.crankedpvp.crankedcore.guis.WarpGUI;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;

public class WarpCommandListener implements Listener {
    @EventHandler(priority = EventPriority.LOWEST)
    public void warpCMD(PlayerCommandPreprocessEvent e) {
        String cmd = e.getMessage().toLowerCase();
        if (cmd.equals("/warp") || cmd.equals("/ewarp") || cmd.equals("/warps") || cmd.equals("/ewarps")) {
            e.setCancelled(true);
            Player p = e.getPlayer();
            WarpGUI warpGUI = new WarpGUI(p);
            warpGUI.getWarpUI().open(p);
        }
    }
}
