/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.Listener
 *  org.bukkit.event.player.PlayerJoinEvent
 *  org.bukkit.event.player.PlayerQuitEvent
 */
package net.crankedpvp.gambling.coinflip.listeners;

import net.crankedpvp.gambling.GamblingPlugin;
import net.crankedpvp.gambling.coinflip.struct.CoinFlipManager;
import net.crankedpvp.gambling.coinflip.struct.CoinFlipMatch;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class PlayerListener
implements Listener {
    public static Map<UUID, String> ipAddresses = new HashMap<>();

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        ipAddresses.put(event.getPlayer().getUniqueId(), event.getPlayer().getAddress().getHostString());
    }

    @EventHandler
    public void onPlayerLeave(PlayerQuitEvent event) {
        CoinFlipManager coinFlipManager = GamblingPlugin.getInstance().getCoinFlipManager();
        CoinFlipMatch match = coinFlipManager.getMatch(event.getPlayer());
        if (match != null) {
            match.onPlayerLogout(event.getPlayer());
        }
    }

    public static boolean hasSameIP(UUID uuid, UUID other) {
        String first = ipAddresses.get(uuid);
        String second = ipAddresses.get(other);
        return first != null && first.equals(second);
    }
}

