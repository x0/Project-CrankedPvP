package net.crankedpvp.voyages.listeners;

import net.crankedpvp.crankedutils.utils.serializer.location.LocationSerializerDeserializer;
import net.crankedpvp.voyages.VoyagePlugin;
import net.crankedpvp.voyages.struct.config.ConfigManager;
import net.crankedpvp.voyages.struct.voyage.Voyage;
import net.crankedpvp.voyages.struct.voyage.VoyageManager;
import net.crankedpvp.voyages.utils.VoyageUtils;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.EntityPortalEnterEvent;
import org.bukkit.event.player.PlayerInteractEvent;

public class PortalListeners implements Listener {

    private final VoyageManager voyageManager;
    private final ConfigManager configManager;

    public PortalListeners(VoyagePlugin plugin) {
        this.voyageManager = plugin.getVoyageManager();
        this.configManager = plugin.getConfigManager();
    }

    @EventHandler
    public void onPortalEnter(EntityPortalEnterEvent event) {
        if (!(event.getEntity() instanceof Player)) return;

        Player player = ((Player) event.getEntity());

        for (Voyage activeVoyage : this.voyageManager.getActiveVoyages()) {
            if (!activeVoyage.getPortalLocation().getWorld().equals(event.getLocation().getWorld())) continue;
            if (activeVoyage.getPortalLocation().distance(event.getLocation()) > 2) continue;

            if (activeVoyage.isAlreadyParticipant(player)) {
                System.out.println("how tf did that happen");
                return;
            }

            if (activeVoyage.isFull()) {
                //TODO: message player that this shit is full
                return;
            }

            activeVoyage.addParticipant(player);

            String waitingRoomLocationString = this.configManager.getConfig(ConfigManager.ConfigFile.SETTINGS).getString("settings.waiting-room-location");
            Location location = LocationSerializerDeserializer.deserialize(waitingRoomLocationString);

            player.teleport(location);
            System.out.println("added to the voyage");

            return;
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onInteractWithPortalSummoner(PlayerInteractEvent event) {
        if (event.getAction() != Action.RIGHT_CLICK_BLOCK) return;
        if (!VoyageUtils.isVoyageSummoner(event.getPlayer().getItemInHand())) return;

        event.setCancelled(true);

        Location location = event.getClickedBlock().getLocation();

        if (!this.voyageManager.isThereSpaceForPortal(location)) {
            //TODO: send message
            return;
        }

        //TODO: make sure there isn't another portal too close, could fuck with shit

        this.voyageManager.summonPortal(location.add(0, 1, 0));
    }
}
