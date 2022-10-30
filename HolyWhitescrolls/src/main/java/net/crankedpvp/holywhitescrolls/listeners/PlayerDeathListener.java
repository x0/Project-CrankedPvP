package net.crankedpvp.holywhitescrolls.listeners;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.holywhitescrolls.HolyWhitescrollAPI;
import net.crankedpvp.holywhitescrolls.HolyWhitescrollsPlugin;
import net.crankedpvp.staritems.StarItemsAPI;
import net.crankedpvp.staritems.StarItemsPlugin;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.inventory.ItemStack;

import java.util.List;
import java.util.Objects;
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
        Player attacker = event.getEntity().getKiller();

        List<ItemStack> holiedItems = event.getDrops().stream().filter(HolyWhitescrollAPI::hasHolyWhitescroll).collect(Collectors.toList());
        event.getDrops().removeAll(holiedItems);

        if(StarItemsAPI.playerHasStarItemInCache(attacker) && Objects.equals(StarItemsAPI.getStarItemFromCache(attacker), StarItemsPlugin.getInstance().getStarItemManager().getStarItemFromID("galacticvisor"))) {
            holiedItems.forEach(itemStack -> {
                if(Math.random() > 0.25) {
                    holiedItems.remove(itemStack);
                    attacker.sendMessage(CC.translate("&c&l+ " + itemStack.getItemMeta().getDisplayName() + " &c&l[&f5&lGalactic Visor&c&l]"));
                }
            });
        }

        Bukkit.getScheduler().runTaskLater(plugin, () -> holiedItems.forEach(itemStack -> {
            victim.getInventory().addItem(HolyWhitescrollAPI.removeHolyWhitescrollFromItem(itemStack));;
            victim.sendMessage(CC.translate("&a&l+ &6&l*HOLY* PROTECTION &8➥ " + itemStack.getItemMeta().getDisplayName()));
        }), 1L);
    }

}
