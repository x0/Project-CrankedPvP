package net.crankedpvp.crankedcore.listeners;

import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.language.Language;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class MOTDListener implements Listener {
    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        Bukkit.getScheduler().runTaskLaterAsynchronously(CrankedCore.getInstance(), ()-> {
            for (String line : Language.MOTD.getValuesAsList()) {
                line = line.replace("{player}", player.getDisplayName());
                line = line.replace("{online}", String.valueOf(Bukkit.getOnlinePlayers().size()));
                player.sendMessage(CC.translate(line));
            }
        }, 10L);
    }
}
