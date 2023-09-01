package net.crankedpvp.conquests.listeners;

import net.crankedpvp.conquests.ConquestsPlugin;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CustomItemUtils;
import net.crankedpvp.crankedutils.utils.LocationUtils;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.inventory.ItemStack;

public class PlaceConquestItemListener implements Listener {

    private final ConquestsPlugin plugin;
    public PlaceConquestItemListener(ConquestsPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void placeBlockListener(BlockPlaceEvent event) {
        if(event.getBlockPlaced() == null) return;
        if(event.getItemInHand() == null) return;

        final Player player = event.getPlayer();
        final ItemStack itemStack = event.getItemInHand();
        if(!CustomItemUtils.isCrankedCustomItem(itemStack)) return;
        if(!CustomItemUtils.getCrankedCustomItem(itemStack).equals("conquestLocationSetter")) return;

        event.setCancelled(true);
        final Location location = event.getBlockPlaced().getLocation();
        player.sendMessage(CC.translate(ConquestsPlugin.PREFIX + "&aSuccessfully placed a conquest location at: " + LocationUtils.locationToFancy(location)));
        this.plugin.getConquestManager().getLocationList().add(location);
        player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
    }
}