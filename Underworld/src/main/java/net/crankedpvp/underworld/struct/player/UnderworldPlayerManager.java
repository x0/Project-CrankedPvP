package net.crankedpvp.underworld.struct.player;

import net.crankedpvp.storageutils.struct.NewSaveLoadManager;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawnerTier;
import org.bukkit.entity.Player;

import java.util.UUID;

public class UnderworldPlayerManager extends NewSaveLoadManager<UUID, UnderworldPlayer> {

    public UnderworldPlayerManager() {
        super(UnderworldPlugin.getInstance(), UnderworldPlugin.getInstance().getGson(), "/player-data", UnderworldPlayer.class);
    }

    public UnderworldPlayer getOrCreate(Player player) {
        if (this.getFromCache(player.getUniqueId()) == null) {
            this.addToCache(new UnderworldPlayer(player.getUniqueId(), 0, 0, WaveSpawnerTier.TIER_I, 0, new UnderworldPlayerGear()));
        }

        return this.getFromCache(player.getUniqueId());
    }

    @Override
    public String serialize(UUID uuid) {
        return uuid.toString();
    }

    @Override
    public UUID deserialize(String s) {
        return UUID.fromString(s);
    }
}
