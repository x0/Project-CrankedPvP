package net.crankedpvp.crankedcore.listeners;

import net.crankedpvp.collect.CollectPlugin;
import net.crankedpvp.collect.struct.CollectCategory;
import net.crankedpvp.collect.struct.CollectType;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.struct.netherpvp.NetherPvPQueueManager;
import net.crankedpvp.crankedcore.utils.ConfigManager;
import net.crankedpvp.crankedutils.events.PlayerCombatEnterEvent;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.*;
import org.bukkit.inventory.ItemStack;

import java.util.List;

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
    public void onCombatEnter(PlayerCombatEnterEvent event) {
        if (!this.netherPvPQueueManager.isPlayerInPvPQueue(event.getPlayer())) return;
        this.netherPvPQueueManager.removePlayerFromPvpQueue(event.getPlayer());
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onPlayerCommand(PlayerCommandPreprocessEvent event) {
        if (!this.netherPvPQueueManager.isPlayerInArena(event.getPlayer())) return;
        FileConfiguration config = this.configManager.getAbstractConfig(ConfigManager.ConfigFile.SETTINGS).getConfig();
        ConfigurationSection netherpvpConfigurationSection = config.getConfigurationSection("nether-pvp");
        List<String> allowedCommands = netherpvpConfigurationSection.getStringList("allowed-commands");
        String cmd = event.getMessage().toLowerCase().replace("/", "");
        Player player = event.getPlayer();
        if (!allowedCommands.contains(cmd)) {
            player.sendMessage(CC.translate("&cYou cannot execute this command in a nether pvp duel"));
            event.setCancelled(true);
        }
    }
    @EventHandler
    public void onDropItemInNetherPvP(PlayerDropItemEvent event) {
        if (!this.netherPvPQueueManager.isPlayerInArena(event.getPlayer())) return;
        event.setCancelled(true);
    }

    @EventHandler
    public void onTeleport(PlayerTeleportEvent event) {
        if (!this.netherPvPQueueManager.isPlayerInArena(event.getPlayer())) return;
        if (event.getTo().getWorld().getName().equals("world_nether")) return;
        event.getPlayer().sendMessage(CC.translate("&cYou cannot teleport during a pvp match"));
        event.setCancelled(true);
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onDeathInNetherPvp(PlayerDeathEvent event) {
        if (!this.netherPvPQueueManager.isPlayerInArena(event.getEntity())) return;
        Player killer = this.netherPvPQueueManager.getOposingPlayer(event.getEntity());
        if (killer == null) return;
        if (!event.getDrops().isEmpty()) {
            CollectPlugin.getInstance().getCollectManager().getOrCreate(killer.getUniqueId().toString())
                    .add(new CollectCategory(CollectType.NETHER_PVP, event.getDrops().toArray(new ItemStack[event.getDrops().size() - 1]), CC.RedB + event.getEntity().getName() + "'s NetherPvP Items", System.currentTimeMillis()));
            event.getDrops().clear();
        }
        this.netherPvPQueueManager.endMatch(killer, event.getEntity());
    }

    @EventHandler
    public void onPlayerLeaveWhileWaiting(PlayerQuitEvent event) {
        if (!this.netherPvPQueueManager.isPlayerInPvPQueue(event.getPlayer())) return;
        this.netherPvPQueueManager.removePlayerFromPvpQueue(event.getPlayer());
    }

    @EventHandler
    public void onPlayerKickedWhileWaiting(PlayerKickEvent event) {
        if (!this.netherPvPQueueManager.isPlayerInPvPQueue(event.getPlayer())) return;
        this.netherPvPQueueManager.removePlayerFromPvpQueue(event.getPlayer());
    }

    @EventHandler
    public void onPlayerLeave(PlayerQuitEvent event) {
        if (!this.netherPvPQueueManager.isPlayerInArena(event.getPlayer())) return;
        event.getPlayer().setHealth(0);
    }

    @EventHandler
    public void onPlayerKicked(PlayerKickEvent event) {
        if (!this.netherPvPQueueManager.isPlayerInArena(event.getPlayer())) return;
        event.getPlayer().setHealth(0);
    }
}
