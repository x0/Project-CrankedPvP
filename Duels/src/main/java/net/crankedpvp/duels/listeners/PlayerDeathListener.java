package net.crankedpvp.duels.listeners;

import net.crankedpvp.duels.DuelsAPI;
import net.crankedpvp.duels.DuelsPlugin;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

public class PlayerDeathListener implements Listener {

    private final DuelsPlugin plugin;
    public PlayerDeathListener(DuelsPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void deathEvent(PlayerDeathEvent event) {
        if(event.getEntity() == null) return;
        final Player player = event.getEntity();
        if(!DuelsAPI.isPlayerInDuel(player)) return;
        if(!DuelsAPI.getDuelMatchByPlayer(player).getDuelStatus().isActive()) return;
        event.getDrops().clear();
        this.plugin.getDuelPlayerHandler().handle(player);

    }

}
