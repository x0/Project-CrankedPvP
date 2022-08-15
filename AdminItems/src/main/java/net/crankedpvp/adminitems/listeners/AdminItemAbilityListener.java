package net.crankedpvp.adminitems.listeners;

import net.crankedpvp.adminitems.AdminItemsPlugin;
import net.crankedpvp.adminitems.items.TimeTraveler;
import net.crankedpvp.adminitems.language.Language;
import net.crankedpvp.adminitems.managers.AdminItemAbilityManager;
import net.crankedpvp.adminitems.tasks.TimeTravelerTask;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerInteractEvent;

public class AdminItemAbilityListener implements Listener {
    private AdminItemAbilityManager abilityManager;

    public AdminItemAbilityListener(AdminItemsPlugin plugin) {
        this.abilityManager = plugin.getAbilityManager();
    }

    @EventHandler
    public void onBuild(BlockPlaceEvent event) {
        if (abilityManager.isTrapBlockered(event.getPlayer().getUniqueId())) {
            Language.TRAP_BLOCKER_CANNOT_INTERACT.send(event.getPlayer());
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onBreal(BlockBreakEvent event) {
        if (abilityManager.isTrapBlockered(event.getPlayer().getUniqueId())) {
            Language.TRAP_BLOCKER_CANNOT_INTERACT.send(event.getPlayer());

            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        if (event.getClickedBlock() == null) return;
        if (!event.getClickedBlock().getType().name().endsWith("_DOOR")) return;
        if (abilityManager.isTrapBlockered(event.getPlayer().getUniqueId())) {
            Language.TRAP_BLOCKER_CANNOT_INTERACT.send(event.getPlayer());
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onDeath(PlayerDeathEvent event) {
        if (abilityManager.getTimeTravellers().containsKey(event.getEntity().getUniqueId())) {
            TimeTravelerTask timeTravelerTask = (TimeTravelerTask) abilityManager.getTimeTravellers().get(event.getEntity().getUniqueId());
            Language.TIME_TRAVEL_DIED.send(event.getEntity());
            timeTravelerTask.getHologram().delete();
            timeTravelerTask.cancel();
            abilityManager.getTimeTravellers().remove(event.getEntity().getUniqueId());
        }
    }
}
