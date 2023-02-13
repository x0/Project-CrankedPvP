package net.crankedpvp.crankedcore.listeners;

import com.golfing8.winespigot.event.PlayerUpdateSpeedEvent;
import net.crankedpvp.crankedutils.utils.EssentialsUtils;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public class AntiSlowInVanishListener implements Listener {

    @EventHandler
    public void walkSpeedChange(PlayerUpdateSpeedEvent event) {
        if(event.getPlayer() == null) return;
        if(!EssentialsUtils.isVanished(event.getPlayer())) return;
        if(event.getNewSpeed() != 0.2F || event.getPlayer().getWalkSpeed() != 0.2F) {
            event.getPlayer().setWalkSpeed(0.2F);
        }
    }
}
