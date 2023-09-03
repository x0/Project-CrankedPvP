package net.crankedpvp.pvptop.listeners;

import net.crankedpvp.crankedarmor.CrankedArmorAPI;
import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.pvptop.PvPTopAPI;
import net.crankedpvp.pvptop.PvPTopPlugin;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

public class PlayerDeathListener implements Listener {

    private final PvPTopPlugin plugin;
    public PlayerDeathListener(PvPTopPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void handlePlayerDeath(PlayerDeathEvent event) {
        if(event.getEntity() == null) return;
        if(event.getEntity().getKiller() == null) return;

        Player attacker = event.getEntity().getKiller();
        Player victim = event.getEntity();

        PvPTopAPI.getFactionData(victim).addPlayerDeath();
        if(CrankedArmorAPI.getCurrentArmorSet(victim) == null) return;
        if(CrankedEnchantsAPI.getEnchantments(victim).size() < 16) return;
        PvPTopAPI.getFactionData(attacker).addPlayerKill();
    }
}
