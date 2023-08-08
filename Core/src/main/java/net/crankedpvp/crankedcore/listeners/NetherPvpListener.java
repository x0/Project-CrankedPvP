package net.crankedpvp.crankedcore.listeners;

import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.struct.netherpvp.NetherPvPQueueManager;
import net.crankedpvp.crankedcore.utils.ConfigManager;
import net.crankedpvp.crankedutils.utils.serializer.location.LocationSerializerDeserializer;
import org.bukkit.Location;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class NetherPvpListener implements Listener {

    private final CrankedCore plugin;
    private final NetherPvPQueueManager netherPvPQueueManager;
    private final ConfigManager configManager;

    public NetherPvpListener(CrankedCore plugin) {
        this.plugin = plugin;
        this.netherPvPQueueManager = this.plugin.getNetherPvPQueueManager();
        this.configManager = this.plugin.getConfigManager();
    }

    @EventHandler
    public void netherPvpQuitListener(PlayerQuitEvent event) {
        if (!this.netherPvPQueueManager.isPlayerInArena(event.getPlayer())) return;
        Player opposingPlayer = this.netherPvPQueueManager.getOposingPlayer(event.getPlayer());
        if (opposingPlayer == null) {
            System.out.println("netherPvPQuitListener: opposing player is null");
            return;
        }
        FileConfiguration config = this.configManager.getConfig(ConfigManager.ConfigFile.SETTINGS);
        ConfigurationSection configurationSection = config.getConfigurationSection("nether-pvp");
        Location endTpLocation = LocationSerializerDeserializer.deserialize(configurationSection.getString("winner-pvp-location"));
        event.getPlayer().teleport(endTpLocation);
        this.netherPvPQueueManager.endMatch(opposingPlayer, event.getPlayer());
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onDeathInNetherPvp(PlayerDeathEvent event) {
        System.out.println(1);
        if (event.getEntity() == null) return;
        System.out.println(2);
        if (!this.netherPvPQueueManager.isPlayerInArena(event.getEntity())) return;
        System.out.println(3);
        if (event.getEntity().getKiller() == null) return;
        this.netherPvPQueueManager.endMatch(event.getEntity().getKiller(), event.getEntity());
    }
}
