package net.crankedpvp.events.listeners;

import com.massivecraft.factions.Faction;
import net.crankedpvp.bosses.bosses.Cerberus;
import net.crankedpvp.bosses.events.BossDeathEvent;
import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.FactionUtils;
import net.crankedpvp.events.EventsPlugin;
import net.crankedpvp.pvptop.PvPTopAPI;
import net.crankedpvp.pvptop.data.FactionData;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public class CerberusDeathListener implements Listener {

    private final EventsPlugin plugin;
    public CerberusDeathListener(EventsPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onBossDeath(BossDeathEvent event) {
        if(event.getEntity() == null) return;

        Boss boss = event.getBoss();
        if(!(boss instanceof Cerberus)) return;

        if(event.getKiller() == null) {
            event.setCancelled(true);
            return;
        }

        Player killer = event.getKiller();
        Faction killerFaction = FactionUtils.getFaction(killer);
        this.plugin.getCerberusManager().setLastFactionCaptured(killerFaction);
        this.plugin.getCerberusManager().setActive(false);

        for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {
            onlinePlayer.playSound(onlinePlayer.getLocation(), Sound.ZOMBIE_DEATH, 3.0f, 2.0f);
            onlinePlayer.sendMessage(CC.translate(""));
            onlinePlayer.sendMessage(CC.translate("&6&lCerberus has been Slain"));
            onlinePlayer.sendMessage(CC.translate(" &f• Slain By: &6" + killer.getName()));
            onlinePlayer.sendMessage(CC.translate(" &f• Killers Faction: &6" + killerFaction.getTag()));
            onlinePlayer.sendMessage(CC.translate(" &f• Faction Points: &6" + FactionData.Points.CERBERUS_KILLED.getPoints() + " Gained"));
            onlinePlayer.sendMessage(CC.translate(""));
        }
        PvPTopAPI.getFactionData(killer).addPoint(FactionData.Points.CERBERUS_KILLED);
    }
}
