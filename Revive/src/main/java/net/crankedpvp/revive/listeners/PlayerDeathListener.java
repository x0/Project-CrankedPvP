package net.crankedpvp.revive.listeners;

import net.crankedpvp.revive.CrankedRevivePlugin;
import net.crankedpvp.revive.data.ReviveLog;
import net.crankedpvp.revive.data.SetData;
import net.crankedpvp.revive.managers.AdminLogManager;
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
    private final AdminLogManager adminLogManager;

    public PlayerDeathListener(CrankedRevivePlugin plugin) {
        this.reviveManager = plugin.getReviveManager();
        this.adminLogManager = plugin.getAdminLogManager();
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onPlayerDeath(PlayerDeathEvent event) {
        if (event.getDrops().isEmpty()) return;
        final List<ItemStack> items =  new ArrayList<>(event.getDrops());
        items.removeIf(itemStack -> itemStack.getType() == Material.POTION);
        SetData setData = new SetData();
        setData.buildSetDataFromPlayer(event.getEntity());
        if (blockedWorlds.contains(event.getEntity().getLocation().getWorld().getName())) return;
        ReviveLog reviveLog = new ReviveLog(event.getEntity().getUniqueId(), System.currentTimeMillis(), items, event.getEntity().getLastDamage(), event.getEntity().getLocation(), setData);
        reviveLog.setKiller(event.getEntity().getKiller() == null ? "Unknown" : event.getEntity().getKiller().getName());
        reviveManager.addReviveLog(event.getEntity().getUniqueId(), reviveLog);
    }

}
