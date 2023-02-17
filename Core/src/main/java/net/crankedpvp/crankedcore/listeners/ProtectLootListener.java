package net.crankedpvp.crankedcore.listeners;

import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.cooldowns.LootProtectCooldown;
import net.crankedpvp.crankedcore.data.LastHitCache;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import net.crankedpvp.crankedutils.utils.Pair;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerPickupItemEvent;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;

public class ProtectLootListener implements Listener {

    private final CrankedCore plugin;
    public ProtectLootListener(CrankedCore plugin) {
        this.plugin = plugin;
    }

    private final HashMap<Item, Pair<UUID, Long>> protectedLoot = new HashMap<>();
    private final int pickupDelay = 60;

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onPlayerDeath(PlayerDeathEvent event) {
        if (event.getDrops().size() == 0) return;

        Player victim = event.getEntity();
        Player killer = victim.getKiller();
        if (killer == null) {
            if(!LastHitCache.lastHitMapVictimAttacker.containsKey(victim)) return;
            killer = LastHitCache.lastHitMapVictimAttacker.get(victim);
        }

        UUID uuid = killer.getUniqueId();
        List<Item> items = new ArrayList<>();
        for (ItemStack drop : event.getDrops()) {
            Item item = victim.getWorld().dropItemNaturally(victim.getLocation(), drop);
            protectedLoot.put(item, new Pair<>(uuid, System.currentTimeMillis()));
            items.add(item);
        }

        event.getDrops().clear();
        killer.sendMessage(CC.translate("&6&lLoot Protection &8➥ &eThe player &f" + event.getEntity().getName() + "'s &7loot is protected for 60 seconds!"));
        //Language.LOOTPROTECT_STARTED.send(killer, str -> str.replace("%victim%", victim.getName()).replace("%seconds%", String.valueOf(pickupDelay / 20)));

        Player finalKiller = killer;
        this.plugin.getServer().getScheduler().runTaskLater(this.plugin, () -> {
            // Check if items are removed
            for (Item item : items) {
                if (item.isDead()) continue;
                //killer.sendMessage(CC.translate(""));
                break;
            }

            items.forEach(protectedLoot::remove);
            finalKiller.sendMessage(CC.translate("&6&lLoot Protection &8➥ &7The player &f" + event.getEntity().getName() + "'s &7loot is no longer protected!"));
        }, pickupDelay * 20L);
    }

    @EventHandler
    public void onPickup(PlayerPickupItemEvent event) {
        if (!protectedLoot.containsKey(event.getItem())) return;

        Pair<UUID, Long> valuePair = protectedLoot.get(event.getItem());
        if (valuePair.getLeft().equals(event.getPlayer().getUniqueId())) {
            protectedLoot.remove(event.getItem());
            return;
        }

        long timeLeft = (System.currentTimeMillis() - valuePair.getRight());
        timeLeft = timeLeft / 1000;
        if(timeLeft <= 0) {
            protectedLoot.remove(event.getItem());
            return;
        }
        event.setCancelled(true);
        if (CooldownUtils.isCooldownActive(event.getPlayer(), "lootprotect-pickup-notify")) return;
        //long timeLeft = pickupDelay - (int) Math.floor((System.currentTimeMillis() - valuePair.getRight()) / 50d);
        CooldownUtils.registerCooldown(event.getPlayer(), new LootProtectCooldown("lootprotect-pickup-notify", 3));
        event.getPlayer().sendMessage(CC.translate("&6&lLoot Protection &8➥ &7You cannot pick this item up for &f" + timeLeft + "s&7!"));
    }

}
