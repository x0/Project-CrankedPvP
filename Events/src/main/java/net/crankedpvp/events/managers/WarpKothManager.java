package net.crankedpvp.events.managers;

import com.golfing8.kore.FactionsKore;
import com.golfing8.kore.feature.KothFeature;
import com.massivecraft.factions.Faction;
import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.bosses.BossPlugin;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.events.EventsPlugin;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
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


    public void startEvent() {
        if(this.isActive()) return;
        KothFeature kothFeature = FactionsKore.get().getFeature(KothFeature.class);
        kothFeature.startKoth(kothFeature.getKoth("End"));
        this.setActive(true);

        for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {
            onlinePlayer.playSound(onlinePlayer.getLocation(), Sound.ENDERDRAGON_GROWL, 2.0f, 2.0f);
            onlinePlayer.sendMessage(CC.translate(""));
            onlinePlayer.sendMessage(CC.translate("&5&lWarp Koth Event"));
            onlinePlayer.sendMessage(CC.translate("&fA koth event has just started at"));
            onlinePlayer.sendMessage(CC.translate("&5/warp koth&f. In this world, you"));
            onlinePlayer.sendMessage(CC.translate("&fonly get &51 life&f, but you do not"));
            onlinePlayer.sendMessage(CC.translate("&flose any items when you die!"));
            onlinePlayer.sendMessage(CC.translate(""));
        }
    }

}
