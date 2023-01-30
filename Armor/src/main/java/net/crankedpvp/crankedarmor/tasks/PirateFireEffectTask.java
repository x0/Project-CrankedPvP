package net.crankedpvp.crankedarmor.tasks;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import xyz.xenondevs.particle.ParticleBuilder;
import xyz.xenondevs.particle.ParticleEffect;
import xyz.xenondevs.particle.utils.ParticleUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class PirateFireEffectTask extends BukkitRunnable {
    public static List<UUID> firePlayers = new ArrayList<>();
    @Override
    public void run() {
        for (UUID uuid : firePlayers) {
            Player player = Bukkit.getPlayer(uuid);
            if (player == null || !player.isOnline()) {
                firePlayers.remove(uuid);
                continue;
            }
            new ParticleBuilder(ParticleEffect.FLAME, player.getLocation()).setAmount(100).setSpeed(0.15F).display();
        }
    }
}
