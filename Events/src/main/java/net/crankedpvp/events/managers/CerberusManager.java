package net.crankedpvp.events.managers;

import com.massivecraft.factions.Faction;
import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.bosses.BossPlugin;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.events.EventsPlugin;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

public class CerberusManager {

    private final static Location spawnLocation = new Location(Bukkit.getWorld("world_nether"), -8, 36, -124);
    private final EventsPlugin plugin;
    public CerberusManager(EventsPlugin plugin) {
        this.plugin = plugin;
        this.active = false;
    }

    @Getter
    @Setter
    private Faction lastFactionCaptured;

    @Getter @Setter
    private boolean active;


    public void startEvent() {
        if(this.isActive()) return;
        BossPlugin.getInstance().getBossRegister().getBossFromID("cerberus").spawnBoss(spawnLocation);
        this.setActive(true);
        for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {
            onlinePlayer.playSound(onlinePlayer.getLocation(), Sound.ENDERDRAGON_GROWL, 2.0f, 2.0f);
            onlinePlayer.sendMessage(CC.translate(""));
            onlinePlayer.sendMessage(CC.translate("&6&lCerberus Boss"));
            onlinePlayer.sendMessage(CC.translate("&fThe &6Cerberus &fhas just spawned"));
            onlinePlayer.sendMessage(CC.translate("&fin the &6Nether &fat &6x: -8, y: 36, z: -124"));
            onlinePlayer.sendMessage(CC.translate(""));
        }
    }

}
