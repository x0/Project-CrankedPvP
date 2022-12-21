package net.crankedpvp.collectors.listeners.collectorlisteners;

import com.massivecraft.factions.Board;
import com.massivecraft.factions.FLocation;
import net.crankedpvp.collectors.collector.CollectorManager;
import net.crankedpvp.collectors.collector.CollectorUtils;
import net.crankedpvp.collectors.language.Language;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;

public class BlockPlaceListener implements Listener {

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onCollectorPlace(BlockPlaceEvent event) {
        if (!CollectorUtils.isCollector(event.getItemInHand())) return;
        if (event.isCancelled()) return;

        Location location = event.getBlockPlaced().getLocation();

        if (CollectorManager.DELEGATE.isCollectorContained(location)) {
            Language.CAN_NOT_PLACE_HERE.send(event.getPlayer());
            event.getPlayer().sendMessage(ChatColor.RED + "The collector is located at: " + CollectorManager.DELEGATE.getCollector(location.getChunk()).getLocation().getBlockX() + " "
            + CollectorManager.DELEGATE.getCollector(location.getChunk()).getLocation().getBlockY() + " " + CollectorManager.DELEGATE.getCollector(location.getChunk()).getLocation().getBlockZ());
            event.getPlayer().sendMessage(ChatColor.RED + "You can remove this chunk collector by typing: /removecollector");
            event.setCancelled(true);
            return;
        }

        FLocation fLocation = new FLocation(location);

        if (Board.getInstance().getFactionAt(fLocation).isWilderness() || Board.getInstance().getFactionAt(fLocation).isWarZone()) {
            Language.CAN_NOT_PLACE_IN_WILD.send(event.getPlayer());
            event.setCancelled(true);
            return;
        }

        CollectorManager.DELEGATE.newCollector(location);
        Language.PLACED_COLLECTOR.send(event.getPlayer());
    }
}
