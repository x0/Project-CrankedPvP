package net.crankedpvp.scoreboard.tasks;

import net.crankedpvp.scoreboard.listeners.ForceUpdatePlaceholderListener;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public class UpdateHealthTask extends BukkitRunnable {

    @Override
    public void run() {
        for(Player onlinePlayer : Bukkit.getOnlinePlayers()) {
            ForceUpdatePlaceholderListener.updateHealthObjective(onlinePlayer);
        }
    }
}
