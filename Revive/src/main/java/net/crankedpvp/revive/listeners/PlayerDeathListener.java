package net.crankedpvp.revive.listeners;

import net.crankedpvp.revive.CrankedRevivePlugin;
import net.crankedpvp.revive.data.ReviveLog;
import net.crankedpvp.revive.managers.ReviveManager;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PlayerDeathListener implements Listener {
    private final List<String> blockedWorlds = Arrays.asList("tournament_world", "event_world");
    private final ReviveManager reviveManager;

    public PlayerDeathListener() {
        this.reviveManager = CrankedRevivePlugin.getInstance().getReviveManager();
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onPlayerDeath(PlayerDeathEvent event) {
        if (event.getDrops().isEmpty()) return;
        final List<ItemStack> items =  new ArrayList<>(event.getDrops());
        items.removeIf(itemStack -> itemStack.getType() == Material.POTION);
        if (blockedWorlds.contains(event.getEntity().getLocation().getWorld().getName())) return;
        ReviveLog reviveLog;
        if (event.getEntity().getKiller() == null) {
            reviveLog = new ReviveLog(event.getEntity().getUniqueId(), System.currentTimeMillis(), items, event.getEntity().getLastDamage(), event.getEntity().getLocation());
        } else {
            reviveLog = new ReviveLog(event.getEntity().getUniqueId(), System.currentTimeMillis(), items, event.getEntity().getKiller().getName(), event.getEntity().getLastDamage(), event.getEntity().getLocation());
        }
        reviveManager.addReviveLog(event.getEntity().getUniqueId(), reviveLog);
    }

}
