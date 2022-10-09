package net.crankedpvp.underworld.listeners;

import net.crankedpvp.bosses.events.BossDeathEvent;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.struct.levels.UnderworldLevel;
import net.crankedpvp.underworld.struct.levels.UnderworldLevelManager;
import net.crankedpvp.underworld.struct.levels.UnderworldPlayer;
import net.crankedpvp.underworld.struct.levels.UnderworldPlayerManager;
import net.crankedpvp.underworld.struct.mobs.UnderworldBoss;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

import java.util.concurrent.ThreadLocalRandom;

public class UnderworldMobListener implements Listener {

    private final UnderworldPlayerManager underworldPlayerManager;
    private final UnderworldLevelManager underworldLevelManager;

    public UnderworldMobListener(UnderworldPlugin plugin) {
        this.underworldPlayerManager = plugin.getUnderworldPlayerManager();
        this.underworldLevelManager = plugin.getUnderworldLevelManager();
    }

    @EventHandler
    public void onBossKill(BossDeathEvent event) {
        if (!(event.getBoss() instanceof UnderworldBoss)) return;

        UnderworldBoss underworldBoss = ((UnderworldBoss) event.getBoss());

        if (event.getKiller() == null) return;

        double exp = ThreadLocalRandom.current().nextDouble(underworldBoss.getMinExp(), underworldBoss.getMaxExp());
        UnderworldPlayer underworldPlayer = underworldPlayerManager.getOrCreate(event.getKiller());
        UnderworldLevel underworldLevel = this.underworldLevelManager.getFromCache(underworldPlayer.getNextLevel());

        System.out.println("given exp:" + exp);

        this.updatePlayerExpAndLevel(underworldPlayer, underworldLevel, exp);
    }


    public void updatePlayerExpAndLevel(UnderworldPlayer underworldPlayer, UnderworldLevel underworldLevel, double exp) {
        if (underworldPlayer.getLevel() == 100) return;
        double finalExp = underworldPlayer.getExp() + exp;
        double requiredExp = underworldLevel.getRequiredExp();

        if (finalExp >= requiredExp) {
            underworldPlayer.setExp(0);
            underworldPlayer.incrementLevel();

            if (this.underworldLevelManager.getFromCache(underworldPlayer.getLevel()).hasReward()) {
                underworldPlayer.addRewardToClaim(underworldPlayer.getLevel());
            }

            if (finalExp - requiredExp > 0) {
                this.updatePlayerExpAndLevel(underworldPlayer, this.underworldLevelManager.getFromCache(underworldPlayer.getNextLevel()), finalExp - requiredExp);
            }
            return;
        }

        underworldPlayer.setExp(finalExp);
    }
}
