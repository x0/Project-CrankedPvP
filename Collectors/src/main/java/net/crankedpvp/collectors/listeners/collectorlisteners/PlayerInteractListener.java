package net.crankedpvp.collectors.listeners.collectorlisteners;

import com.massivecraft.factions.FPlayer;
import com.massivecraft.factions.FPlayers;
import com.massivecraft.factions.perms.PermissibleAction;

import net.crankedpvp.collectors.CollectorsPlugin;
import net.crankedpvp.collectors.collector.Collector;
import net.crankedpvp.collectors.collector.CollectorManager;
import net.crankedpvp.collectors.inventories.CollectorsUI;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.FactionUtils;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;

public class PlayerInteractListener  implements Listener {

    private final CollectorsPlugin plugin;

    public PlayerInteractListener(CollectorsPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onPlayerInteract(PlayerInteractEvent event) {
        if (event.getClickedBlock() == null ||event.getClickedBlock().getType() == Material.AIR) return;
        if (event.getAction() != Action.RIGHT_CLICK_BLOCK) return;
        if (event.isCancelled()) return;
        if (event.getClickedBlock().getType() == Material.BEACON) {
            Player player = event.getPlayer();
            Location location = event.getClickedBlock().getLocation();
            if (!CollectorManager.DELEGATE.isCollectorContained(location)) return;
            if (player.getGameMode().equals(GameMode.SPECTATOR)) return;
            event.setCancelled(true);
            Location collectorLocation = CollectorManager.DELEGATE.getCollector(location).getLocation();
            assert collectorLocation != null;
            if (!collectorLocation.equals(location)) return;
            Collector collector = CollectorManager.DELEGATE.getCollector(event.getClickedBlock().getLocation());

            FPlayer fPlayer = FPlayers.getInstance().getByPlayer(player);

            if (FactionUtils.getFaction(event.getPlayer()) != FactionUtils.getFactionAt(collectorLocation) && !event.getPlayer().isOp()) {
                event.getPlayer().sendMessage(CC.translate("&c&l(!)&c You need to be in the " + FactionUtils.getFactionAt(collectorLocation).getTag()) + " to open this collector!");
                return;
            }

            boolean hasAccess = fPlayer.getFaction().hasAccess(fPlayer, PermissibleAction.COLLECTOR_ACCESS);

            if (!hasAccess) {
                event.getPlayer().sendMessage(CC.translate("&c&l(!)&c You need a higher role in your faction to access this collector."));
                return;
            }

            if (player.isSneaking()) {
                if (collector.getWorth() == 0) return;
                collector.addMobDropSellLog(player, collector.getWorth());
                collector.sellWorth(player);
                player.sendMessage(CC.translate("&a&l+ $" + NumberUtils.formatMoney(collector.getWorth())));
                return;
            }

            CollectorsUI collectorUI = new CollectorsUI(plugin, player, location);
            collectorUI.getCollectorUI().open(player);


        }
    }
}
