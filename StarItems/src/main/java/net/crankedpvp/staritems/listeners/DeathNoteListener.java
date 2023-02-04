package net.crankedpvp.staritems.listeners;

import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.staritems.StarItemsPlugin;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerInteractEvent;

import java.util.ArrayList;
import java.util.List;

public class DeathNoteListener implements Listener {

    public static List<Player> deathNoted = new ArrayList<>();

    private final StarItemsPlugin plugin;
    public DeathNoteListener(StarItemsPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onChat(AsyncPlayerChatEvent event) {
        if(event.getPlayer() == null || event.getMessage() == null) return;
        if(!deathNoted.contains(event.getPlayer())) return;
        Player chosen = Bukkit.getPlayer(event.getMessage());
        if(chosen == null) return;
        if(!chosen.isOnline()) return;
        if(chosen.getUniqueId().equals(event.getPlayer().getUniqueId())) return;

    }

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        if(event.getPlayer() == null || ItemUtils.isAirOrNull(event.getItem())) return;
        if(event.getAction() != Action.RIGHT_CLICK_AIR || event.getAction() != Action.RIGHT_CLICK_BLOCK) return;
    }
}
