package net.crankedpvp.staff.listeners;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.staff.StaffPlugin;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

import java.util.stream.Collectors;

public class StaffJoinListener implements Listener {

    private final StaffPlugin staffPlugin;
    public StaffJoinListener(StaffPlugin plugin) {
        this.staffPlugin = plugin;
    }

    @EventHandler
    public void staffPlayerJoin(PlayerJoinEvent event) {
        if(event.getPlayer() == null) return;
        if(!event.getPlayer().hasPermission("cranked.staff")) return;
        if(event.getPlayer().hasPermission("cranked.admin")) return;
        this.staffPlugin.getServer().getOnlinePlayers().stream().filter(player -> player.hasPermission("cranked.staff")).collect(Collectors.toList()).forEach(player -> {
            player.sendMessage(CC.translate("&5[Staff] &a+" + event.getPlayer().getName()));
        });
    }

    @EventHandler
    public void staffLeaveJoin(PlayerQuitEvent event) {
        if(event.getPlayer() == null) return;
        if(!event.getPlayer().hasPermission("cranked.staff")) return;
        if(event.getPlayer().hasPermission("cranked.admin")) return;
        this.staffPlugin.getServer().getOnlinePlayers().stream().filter(player -> player.hasPermission("cranked.staff")).collect(Collectors.toList()).forEach(player -> {
            player.sendMessage(CC.translate("&5[Staff] &c-" + event.getPlayer().getName()));
        });
    }
}
