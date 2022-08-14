package net.crankedpvp.adminitems.listeners;

import net.crankedpvp.adminitems.AdminItemsPlugin;
import net.crankedpvp.adminitems.language.Language;
import net.crankedpvp.adminitems.managers.AdminItemAbilityManager;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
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
}
