package net.crankedpvp.holywhitescrolls.listeners;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.holywhitescrolls.HolyWhitescrollAPI;
import net.crankedpvp.holywhitescrolls.HolyWhitescrollsPlugin;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.inventory.ItemStack;

import java.util.List;
import java.util.stream.Collectors;

public class PlayerDeathListener implements Listener {

    private final HolyWhitescrollsPlugin plugin;
    public PlayerDeathListener(HolyWhitescrollsPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void playerDeathListener(PlayerDeathEvent event) {
        if(event.getEntity() == null) return;

        Player victim = event.getEntity();

        List<ItemStack> holiedItems = event.getDrops().stream().filter(HolyWhitescrollAPI::hasHolyWhitescroll).collect(Collectors.toList());
        event.getDrops().removeAll(holiedItems);

        Bukkit.getScheduler().runTaskLater(plugin, () -> holiedItems.forEach(itemStack -> {
            victim.getInventory().addItem(HolyWhitescrollAPI.removeHolyWhitescrollFromItem(itemStack));
            victim.sendMessage(CC.translate("&a&l+ [&6&lHOLY PROTECTION&a&l] &8-> " + itemStack.getItemMeta().getDisplayName()));
        }), 1L);
    }

}
