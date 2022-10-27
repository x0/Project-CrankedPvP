package net.crankedpvp.dtc.listeners;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CustomItemUtils;
import net.crankedpvp.crankedutils.utils.LocationUtils;
import net.crankedpvp.dtc.DTCPlugin;
import net.crankedpvp.dtc.struct.DTCManager;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.inventory.ItemStack;

public class PlaceLocationSetter implements Listener {

    private final DTCPlugin plugin;
    public PlaceLocationSetter(DTCPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void placeBlockListener(BlockPlaceEvent event) {
        if(event.getBlockPlaced() == null) return;
        if(event.getItemInHand() == null) return;

        final Player player = event.getPlayer();
        final ItemStack itemStack = event.getItemInHand();
        if(!CustomItemUtils.isCrankedCustomItem(itemStack)) return;
        if(!CustomItemUtils.getCrankedCustomItem(itemStack).equals("dtcLocationSetter")) return;

        event.setCancelled(true);
        final Location location = event.getBlockPlaced().getLocation();
        player.sendMessage(CC.translate(DTCManager.prefix + "&aSuccessfully placed a core location at: " + LocationUtils.locationToFancy(location)));
        this.plugin.getDtcManager().getLocationList().add(location);
        player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
    }
}
