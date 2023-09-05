package net.crankedpvp.events.managers;

import com.massivecraft.factions.Faction;
import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.events.EventsPlugin;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class WarpKothManager {

    private final EventsPlugin plugin;
    public WarpKothManager(EventsPlugin plugin) {
        this.plugin = plugin;
        this.active = false;
        this.blockedIPs = new ArrayList<>();
        this.blockedPlayers = new ArrayList<>();
    }

    @Getter
    private final List<Player> recentlyDied = new ArrayList<>();

    private final List<String> blockedIPs;
    private final List<UUID> blockedPlayers;

    public void banPlayerFromWarpKoth(Player player) {
        this.blockedIPs.add(player.getAddress().getAddress().getHostAddress());
        this.blockedPlayers.add(player.getUniqueId());
    }

    public void unbanPlayerFromWarpKoth(Player player) {
        this.blockedIPs.remove(player.getAddress().getAddress().getHostAddress());
        this.blockedPlayers.remove(player.getUniqueId());
    }

    public boolean isPlayerBannedFromWarpKoth(Player player) {
        return blockedIPs.contains(player.getAddress().getAddress().getHostAddress()) || blockedPlayers.contains(player.getUniqueId());
    }

    @Getter @Setter
    private Faction lastFactionCaptured;

    @Getter
    private boolean active;

    public void setActive(boolean active) {
        this.active = active;
        this.blockedIPs.clear();
    }

}
