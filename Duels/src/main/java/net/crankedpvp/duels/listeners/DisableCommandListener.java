package net.crankedpvp.duels.listeners;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.duels.DuelsAPI;
import net.crankedpvp.duels.DuelsPlugin;
import net.crankedpvp.duels.struct.DuelManager;
import org.bukkit.Sound;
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
            if(event.getPlayer().hasPermission("cranked.admin")) return;
            event.setCancelled(true);
            event.getPlayer().sendMessage(CC.translate(DuelManager.prefix + "&cYou cannot execute this command during a duel"));
            event.getPlayer().playSound(event.getPlayer().getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
        }
    }
}
