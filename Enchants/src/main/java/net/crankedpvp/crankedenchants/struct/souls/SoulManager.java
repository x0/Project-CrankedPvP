package net.crankedpvp.crankedenchants.struct.souls;

import net.crankedpvp.crankedenchants.language.Language;
import net.crankedpvp.crankedenchants.struct.cache.SoulModeCache;
import net.crankedpvp.crankedenchants.struct.items.SoulGemBuilder;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class SoulManager {

    private final Map<UUID, SoulModeCache> soulModePlayers;

    public SoulManager() {
        this.soulModePlayers = new HashMap<>();
    }

    public void enableSoulMode(Player player, SoulGemBuilder soulGemBuilder, int slot) {
        if (isInSoulMode(player)) return;
        soulModePlayers.put(player.getUniqueId(), new SoulModeCache(player, soulGemBuilder, slot));
        Language.SOUL_MODE_ENABLE.send(player);
        player.playSound(player.getLocation(), Sound.ORB_PICKUP, 1.0F, 1.2F);
    }

    public void disableSoulMode(Player player) {
        if (!isInSoulMode(player)) return;
        soulModePlayers.remove(player.getUniqueId());
        Language.SOUL_MODE_DISABLE.send(player);
        player.playSound(player.getLocation(), Sound.BAT_TAKEOFF, 1.0F, 1.2F);
    }

    public void toggleSoulMode(Player player, SoulGemBuilder soulGemBuilder, int slot) {
        if (isInSoulMode(player)) {
            disableSoulMode(player);
            return;
        }
        enableSoulMode(player, soulGemBuilder, slot);
    }

    public boolean isInSoulMode(Player player) {
        return soulModePlayers.containsKey(player.getUniqueId());
    }

    public Collection<SoulModeCache> getPlayersInSoulMode() {
        return this.soulModePlayers.values();
    }

    public SoulModeCache getSoulModeCache(Player player) {
        return this.soulModePlayers.get(player.getUniqueId());
    }
}
