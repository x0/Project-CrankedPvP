package net.crankedpvp.arcade.tasks;

import net.crankedpvp.arcade.ArcadeAPI;
import net.crankedpvp.arcade.ArcadePlugin;
import net.crankedpvp.arcade.struct.ArcadeMatch;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import net.crankedpvp.crankedutils.utils.WorldGuardUtils;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public class ArcadeHiderTask extends BukkitRunnable {
    @Override
    public void run() {
        for (ArcadeMatch arcadeMatch : ArcadePlugin.getInstance().getArcadeManager().getMatches()) {
            Player player1 = Bukkit.getPlayer(arcadeMatch.getPlayers().getLeft());
            Player player2 = Bukkit.getPlayer(arcadeMatch.getPlayers().getRight());
            for (Player player : Bukkit.getWorld(ArcadeAPI.WORLD_NAME).getPlayers()) {

            }
        }
    }
}
