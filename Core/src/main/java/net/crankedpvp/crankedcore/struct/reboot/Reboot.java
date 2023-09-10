package net.crankedpvp.crankedcore.struct.reboot;

import net.crankedpvp.combatlog.CombatTagAPI;
import net.crankedpvp.crankedcore.language.Language;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.Arrays;
import java.util.List;

public class Reboot extends BukkitRunnable {

    private static final List<Integer> BROADCAST_TIMES = Arrays.asList(3600, 1800, 900, 600, 300, 180, 120, 60, 45, 30, 15, 10, 5, 4, 3, 2, 1);
    private int secondsUntilShutdown;

    public Reboot(int secondsUntilShutdown) {
        this.secondsUntilShutdown = secondsUntilShutdown;
    }

    public void setSecondsUntilShutdown(int secondsUntilShutdown) {
        this.secondsUntilShutdown = secondsUntilShutdown;
    }


    public int getSecondsUntilShutdown() {
        return this.secondsUntilShutdown;
    }

    @Override
    public void run() {

        if (BROADCAST_TIMES.contains(this.secondsUntilShutdown)) {
            Bukkit.getServer().broadcastMessage(" ");
            Bukkit.getServer().broadcastMessage(Language.REBOOT_IN.getMessage().replace("%time%", String.valueOf(secondsUntilShutdown)));
            Bukkit.getServer().broadcastMessage(" ");
        }

        if (this.secondsUntilShutdown <= 0) {
            for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {
                CombatTagAPI.removePlayerFromCombat(onlinePlayer);
            }
            Bukkit.getServer().shutdown();
            return;
        }
        this.secondsUntilShutdown--;
    }
}