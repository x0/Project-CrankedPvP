package net.crankedpvp.underworld.eventmanager.listeners;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedenchants.struct.NbtTags;
import net.crankedpvp.crankedutils.utils.Arrow;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.eventmanager.struct.EventType;
import net.crankedpvp.underworld.eventmanager.struct.PlayerUnderworldEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

public class ApplyPersonalBoosterListener implements Listener {

    private final UnderworldPlugin plugin;
    public ApplyPersonalBoosterListener(UnderworldPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void applyPersonalBoosterListener(PlayerInteractEvent event) {
        if(ItemUtils.isAirOrNull(event.getItem())) return;

        ItemStack itemStack = event.getItem();
        NBTItem nbtItem = new NBTItem(itemStack);
        if(!nbtItem.hasNBTData()) return;
        if (!nbtItem.hasKey(NbtTags.DATA_STRING)) return;
        if(!nbtItem.getString(NbtTags.DATA_STRING).equals("personal_underworld_booster")) return;

        long duration = nbtItem.getLong("duration");
        double multiplier = nbtItem.getDouble("multiplier");
        EventType eventType = EventType.valueOf(nbtItem.getString("event-type"));

        PlayerUnderworldEvent playerUnderworldEvent = new PlayerUnderworldEvent(event.getPlayer(), eventType, multiplier, duration);
        playerUnderworldEvent.start();

        event.getPlayer().setItemInHand(ItemUtils.decreaseItemStackAmountByOne(event.getItem()));
        event.getPlayer().sendMessage(CC.translate("&c&lBooster &8" + Arrow.arrow() + " &7You have just started a &c" + eventType.getName() + " &7with a multiplier of &c" + multiplier + "x"));
    }
}
