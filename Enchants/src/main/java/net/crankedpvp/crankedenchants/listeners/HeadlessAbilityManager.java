package net.crankedpvp.crankedenchants.listeners;

import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerKickEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class HeadlessAbilityManager implements Listener {

    private final Map<UUID, ItemStack> headless;

    public HeadlessAbilityManager() {
        this.headless = new HashMap<>();
    }

    public void activateAbility(Player attacker, Player attacked) {
        attacker.sendMessage(CC.translate("&4&l** HALLOWEENIFY &7[" + attacked.getName() + "] &4&l**"));
        attacked.sendMessage(CC.translate("&4&l** HALLOWEENIFY &7[&c" + attacker.getName() + "&7] &4&l**"));

        if (attacked.getInventory().getHelmet() != null) {
            headless.put(attacked.getUniqueId(), attacked.getInventory().getHelmet().clone());
        } else {
            headless.put(attacked.getUniqueId(), null);

        }
        ItemStack pumpkin = new ItemBuilder(Material.JACK_O_LANTERN).setName("&6&lHalloweenify Helmet").addLoreLine("&7&o" + attacker.getName() + "'s Halloweenify Enchant.").colorize().build();
        attacked.getInventory().setHelmet(pumpkin);
        Bukkit.getScheduler().runTaskLater(CrankedEnchants.getInstance(), () -> {
            if(!headless.containsKey(attacked.getUniqueId())) return;
            attacked.getInventory().setHelmet(headless.get(attacked.getUniqueId()));
            attacked.sendMessage(CC.translate("&4&l** HALLOWEENIFY &7(Expired) &4&l**"));
            headless.remove(attacked.getUniqueId());
        }, 5 * 20L);
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onDamageWhileHeadlessed(EntityDamageByEntityEvent event) {
        if(event.getEntity() == null) return;
        if(!(event.getEntity() instanceof Player)) return;

        Player victim = ((Player) event.getEntity());
        if(this.headless.containsKey(victim.getUniqueId())) {
            CrankedUtils.getInstance().getDamageHandler().reduceDamage(80, event, "HeadlessAbilityNerf");
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onDeath(PlayerDeathEvent event) {

        if (headless.containsKey(event.getEntity().getUniqueId())) {
            event.getDrops().add(headless.get(event.getEntity().getUniqueId()));
            event.getDrops().removeIf(item -> item.getType() == Material.JACK_O_LANTERN);
            event.getEntity().getInventory().setHelmet(null);
            headless.remove(event.getEntity().getUniqueId());
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onKick(PlayerKickEvent event) {
        if (headless.containsKey(event.getPlayer().getUniqueId())) {
            event.getPlayer().getInventory().setHelmet(headless.get(event.getPlayer().getUniqueId()));
            headless.remove(event.getPlayer().getUniqueId());

        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onQuit(PlayerQuitEvent event) {
        if (headless.containsKey(event.getPlayer().getUniqueId())) {
            event.getPlayer().getInventory().setHelmet(headless.get(event.getPlayer().getUniqueId()));
            headless.remove(event.getPlayer().getUniqueId());
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onArmorSwitch(PlayerInteractEvent event) {
        if (headless.containsKey(event.getPlayer().getUniqueId()) ) {
            if (event.getItem() != null && event.getItem().getType().name().endsWith("_HELMET")) {
                event.setCancelled(true);
            }
        }
    }

    @EventHandler
    public void onClickHelmet(InventoryClickEvent event) {
        if (headless.containsKey(event.getWhoClicked().getUniqueId())) {
            if (event.getClickedInventory() == event.getWhoClicked().getInventory() && event.getSlot() == 39) {
                event.setCancelled(true);
            }
        }
    }
}