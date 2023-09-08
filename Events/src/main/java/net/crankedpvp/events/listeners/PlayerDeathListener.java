package net.crankedpvp.events.listeners;

import net.crankedpvp.crankedutils.utils.Arrow;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.events.EventsPlugin;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.PlayerDeathEvent;

public class PlayerDeathListener implements Listener {

    private final EventsPlugin plugin;
    public PlayerDeathListener(EventsPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void playerDeath(PlayerDeathEvent event) {
        if(event.getEntity() == null) return;
        if(!event.getEntity().getWorld().getName().equals(EventsPlugin.WARP_KOTH_WORLD_NAME)) return;
        event.getEntity().sendMessage(CC.translate("&5&lWarp Koth &8" + Arrow.arrow() + " &cYou have been death banned from /warp koth until the next event"));
        this.plugin.getWarpKothManager().getRecentlyDied().add(event.getEntity());
        this.plugin.getServer().getScheduler().runTaskLater(this.plugin, () -> this.plugin.getWarpKothManager().getRecentlyDied().remove(event.getEntity()), 3 * 20L);
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void playerTakeDamageFromVoid(EntityDamageEvent event) {
        if(event.getEntity() == null || !(event.getEntity() instanceof Player)) return;
        Player player = (Player) event.getEntity();
        if(!player.getWorld().equals(Bukkit.getWorld(EventsPlugin.WARP_KOTH_WORLD_NAME))) return;
        if(!event.getCause().equals(EntityDamageEvent.DamageCause.VOID)) return;
        event.setCancelled(true);
        player.sendMessage(CC.translate("&5&lWarp Koth &8" + Arrow.arrow() + " &cYou have been death banned from /warp koth until the next event"));
        this.plugin.getWarpKothManager().getRecentlyDied().add(player);
        this.plugin.getServer().getScheduler().runTaskLater(this.plugin, () -> this.plugin.getWarpKothManager().getRecentlyDied().remove(player), 3 * 20L);
    }
}
