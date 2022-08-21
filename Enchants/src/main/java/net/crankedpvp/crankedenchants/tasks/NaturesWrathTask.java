package net.crankedpvp.crankedenchants.tasks;

import net.crankedpvp.crankedenchants.events.NaturesLightningHitEvent;
import net.crankedpvp.crankedenchants.struct.cache.enchantscache.NaturesWrathCache;
import net.crankedpvp.crankedenchants.utils.CacheUtils;
import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.WorldGuardUtils;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.List;

public class NaturesWrathTask extends BukkitRunnable {

    private final List<Player> affectedPlayers;
    private final int level;
    private int timeLeft;

    public NaturesWrathTask(List<Player> affectedPlayers, int level) {
        this.affectedPlayers = affectedPlayers;
        this.level = level;
        this.timeLeft = 5;
    }

    @Override
    public void run() {
        if (this.timeLeft <= 0) {
            for (Player victim : this.affectedPlayers) {
                if (victim != null) {
                    NaturesWrathCache naturesWrathCache = CacheUtils.getNaturesWrathCache(victim);
                    naturesWrathCache.removeNaturesWrathEffect(victim);
                }
            }
            this.cancel();
            return;
        }

        for (Player victim : this.affectedPlayers) {
            if (victim != null && !victim.isDead()) {

                if (!WorldGuardUtils.canPvPInRegion(victim)) {
                    continue;
                }

                NaturesLightningHitEvent event = new NaturesLightningHitEvent(victim, this.level, this.timeLeft);

                Bukkit.getPluginManager().callEvent(event);

                if(event.isCancelled()) return;
                this.applyNaturesWrathDamage(victim);
            }
        }
        this.timeLeft--;
    }

    public void applyNaturesWrathDamage(Player player) {
        player.getWorld().strikeLightningEffect(player.getLocation());
        player.damage(this.level);
        player.playSound(player.getLocation(), Sound.GHAST_SCREAM2, 2.0f, 2.0f);
        player.sendMessage(CC.translate("&2&l** NATURES **"));

    }
}
