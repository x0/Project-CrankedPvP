package net.crankedpvp.underworld.eventmanager.listeners;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedenchants.struct.NbtTags;
import net.crankedpvp.crankedutils.utils.Arrow;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.eventmanager.struct.EventType;
import net.crankedpvp.underworld.eventmanager.struct.GlobalUnderworldEvent;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

public class ApplyGlobalBoosterListener implements Listener {

    private final UnderworldPlugin plugin;
    public ApplyGlobalBoosterListener(UnderworldPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void applyPersonalBoosterListener(PlayerInteractEvent event) {
        if(ItemUtils.isAirOrNull(event.getItem())) return;

        ItemStack itemStack = event.getItem();
        NBTItem nbtItem = new NBTItem(itemStack);
        if(!nbtItem.hasNBTData()) return;
        if (!nbtItem.hasKey(NbtTags.DATA_STRING)) return;
        if(!nbtItem.getString(NbtTags.DATA_STRING).equals("global_underworld_booster")) return;

        long duration = nbtItem.getLong("duration");
        double multiplier = nbtItem.getDouble("multiplier");
        EventType eventType = EventType.valueOf(nbtItem.getString("event-type"));

        if(this.plugin.getGlobalEventManager().isActive(eventType)) {
            event.getPlayer().sendMessage(CC.translate("&c&lBooster &8" + Arrow.arrow() + " &7There is already an active &c" + eventType.getName() + " &7global booster."));
            event.getPlayer().playSound(event.getPlayer().getLocation(), Sound.ANVIL_LAND, 2.0f, 1.0f);
            return;
        }

        GlobalUnderworldEvent globalUnderworldEvent = new GlobalUnderworldEvent(eventType, multiplier, duration);
        globalUnderworldEvent.start();

        event.getPlayer().setItemInHand(ItemUtils.decreaseItemStackAmountByOne(event.getItem()));
        Bukkit.broadcastMessage(CC.translate("&c&lBooster &8" + Arrow.arrow() + " &c" + event.getPlayer().getName() + " &7has just started a &b&lGLOBAL&r &c" + eventType.getName() + " &7with a multiplier of &c" + multiplier + "x"));
    }
}
