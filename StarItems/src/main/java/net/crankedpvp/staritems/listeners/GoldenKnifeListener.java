package net.crankedpvp.staritems.listeners;

import net.crankedpvp.crankedutils.utils.*;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.staritems.StarItemsAPI;
import net.crankedpvp.staritems.inventory.GoldenKnivedInventory;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class GoldenKnifeListener implements Listener {

    public static Map<UUID, GoldenKnivedInventory> inventories = new HashMap<>();

    @EventHandler
    public void onIncomingDamage(EntityDamageByEntityEvent event) {
        if(!(event.getDamager() instanceof Player)) return;
        Player attacker = (Player) event.getDamager();
        ItemStack knife = attacker.getItemInHand();
        if(ItemUtils.isAirOrNull(knife)) return;
        if(!StarItemsAPI.isGoldenKnife(knife)) return;
        if(!(event.getEntity() instanceof Player)) {
            event.setCancelled(true);
            return;
        }
        Player victim = (Player) event.getEntity();
        if(!WorldGuardUtils.canPvPInRegion(victim)) {
            event.setCancelled(true);
            return;
        }
        if(!FactionUtils.inSameFaction(attacker, victim)) {
            event.setCancelled(true);
            return;
        }
        inventories.put(victim.getUniqueId(), new GoldenKnivedInventory(victim));
        event.setCancelled(true);
        attacker.setItemInHand(null);
        victim.setHealth(0);
        victim.playSound(victim.getLocation(), Sound.ITEM_BREAK, 2.0f, 2.0f);
        attacker.playSound(attacker.getLocation(), Sound.ITEM_BREAK, 2.0f, 2.0f);
        Clickable clickable = new Clickable(StringUtils.getCenteredMessage("&8» &e&l" + victim.getName() + "'s Inventory &8«"), "&eClick to view &6" + victim.getName() + "'s &edeath inventory", "/goldenknifedeathinventoryview " + victim.getUniqueId());
        for(Player onlinePlayer : Bukkit.getOnlinePlayers()) {
            onlinePlayer.sendMessage(StringUtils.getCenteredMessage(CC.translate("&e" + attacker.getName() + " &6has slain &e" + victim.getName())));
            onlinePlayer.sendMessage(StringUtils.getCenteredMessage(CC.translate("&eusing &8» &6&lThe Golden Knife &8«")));
            clickable.sendToPlayer(onlinePlayer);
        }
    }


}
