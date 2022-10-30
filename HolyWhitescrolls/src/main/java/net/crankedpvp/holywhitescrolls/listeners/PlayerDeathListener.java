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

import java.util.ArrayList;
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

        final Player victim = event.getEntity();
        final Player attacker = event.getEntity().getKiller();

        List<ItemStack> holiedItems = new ArrayList<>(event.getDrops())
                .stream()
                .filter(HolyWhitescrollAPI::hasHolyWhitescroll)
                .collect(Collectors.toList());
        if(holiedItems.isEmpty()) return;
        event.getDrops().removeAll(holiedItems);
        List<ItemStack> finalHoliedItems = holiedItems.stream().map(HolyWhitescrollAPI::removeHolyWhitescrollFromItem).collect(Collectors.toList());

        List<ItemStack> negatedItems = new ArrayList<>();
        if(StarItemsAPI.playerHasStarItemInCache(attacker)) {
            if(Objects.equals(StarItemsAPI.getStarItemFromCache(attacker), StarItemsPlugin.getInstance().getStarItemManager().getStarItemFromID("galacticvisor"))) {
                for(ItemStack itemStack : finalHoliedItems) {
                    if(Math.random() < 0.25) continue; //75% chance to negate
                    negatedItems.add(itemStack);
                    attacker.sendMessage(CC.translate("&c&l+ Holy Negation &d&l[&5&lGalactic Visor&d&l] &8➥ " + itemStack.getItemMeta().getDisplayName()));
                }
            }
            if(Objects.equals(StarItemsAPI.getStarItemFromCache(attacker), StarItemsPlugin.getInstance().getStarItemManager().getStarItemFromID("gloopgetaway"))) {
                for(ItemStack itemStack : finalHoliedItems) {
                    if(Math.random() < 0.9) continue; //10% chance to negate
                    negatedItems.add(itemStack);
                    attacker.sendMessage(CC.translate("&c&l+ Holy Negation &2&l[&a&lGloop Getaway&2&l] &8➥ " + itemStack.getItemMeta().getDisplayName()));
                }
            }
        }

        finalHoliedItems.removeAll(negatedItems);
        event.getDrops().addAll(negatedItems);

        Bukkit.getScheduler().runTaskLater(plugin, () -> finalHoliedItems.forEach(itemStack -> {
            victim.getInventory().addItem(itemStack);
            victim.sendMessage(CC.translate("&a&l+ &6&l*HOLY* PROTECTION &8➥ " + itemStack.getItemMeta().getDisplayName()));
        }), 1L);
    }

}
