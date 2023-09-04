package net.crankedpvp.deadmanschest.listeners;

import net.crankedpvp.deadmanschest.DeadmansChestPlugin;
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

public class PlaceDeadmansChestItemListener implements Listener {

    private final DeadmansChestPlugin plugin;
    public PlaceDeadmansChestItemListener(DeadmansChestPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void placeBlockListener(BlockPlaceEvent event) {
        if(event.getBlockPlaced() == null) return;
        if(event.getItemInHand() == null) return;

        final Player player = event.getPlayer();
        final ItemStack itemStack = event.getItemInHand();
        if(!CustomItemUtils.isCrankedCustomItem(itemStack)) return;
        if(!CustomItemUtils.getCrankedCustomItem(itemStack).equals("deadmansChestLocationSetter")) return;

        event.setCancelled(true);
        final Location location = event.getBlockPlaced().getLocation();
        player.sendMessage(CC.translate(DeadmansChestPlugin.PREFIX + "&aSuccessfully placed a dead mans chest location at: " + LocationUtils.locationToFancy(location)));
        this.plugin.getDeadmansChestManager().getLocationList().add(location);
        player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
    }
}