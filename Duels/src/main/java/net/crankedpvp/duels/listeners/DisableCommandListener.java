package net.crankedpvp.duels.listeners;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.duels.DuelsAPI;
import net.crankedpvp.duels.DuelsPlugin;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;

public class DisableCommandListener implements Listener {

    private final DuelsPlugin plugin;
    public DisableCommandListener(DuelsPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void cmdPreProcess(PlayerCommandPreprocessEvent event) {
        if(event.getPlayer() == null) return;
        if(event.getMessage() == null) return;
        if(DuelsAPI.isPlayerInDuel(event.getPlayer()) && DuelsAPI.getDuelMatchByPlayer(event.getPlayer()).isActive()) {
            if(!event.getMessage().startsWith("/")) return;
            String[] allowedCommands = new String[]{"/f ", "/bless", "/msg", "/r ", "/help"};
            for(String string : allowedCommands) {
                if(event.getMessage().startsWith(string)) return;
            }
            event.setCancelled(true);
            event.getPlayer().sendMessage(CC.translate("&c&l(!) &cYou cannot execute this command during a duel"));
        }
    }
}
