package net.crankedpvp.crankedenchants.struct.cache.enchantscache;

import net.crankedpvp.crankedutils.utils.cache.Cache;
import lombok.Getter;
import org.bukkit.entity.Player;

import java.util.HashSet;
import java.util.Set;

public class AegisCache extends Cache {

    @Getter
    private long lastHitTime;
    private final Set<Player> playerHits;

    public AegisCache() {
        super("aegis");
        this.updateHitTime();
        playerHits = new HashSet<>();
    }

    public void updateHitTime() {
        this.lastHitTime = System.currentTimeMillis();
    }

    public boolean isStillActive() {
        return lastHitTime + 20000L > System.currentTimeMillis();
    }

    public void addPlayerToList(Player player) {
        if (playerHits.contains(player)) return;
        this.playerHits.add(player);
    }

    public void clearPlayers() {
        this.playerHits.clear();
    }

    public boolean isPlayerAlreadyInList(Player player) {
        return this.playerHits.contains(player);
    }

    public int getAmountOfPlayers() {
        int players = this.playerHits.size();
        if(players > 5) players = 5;
        return players;
    }
}
