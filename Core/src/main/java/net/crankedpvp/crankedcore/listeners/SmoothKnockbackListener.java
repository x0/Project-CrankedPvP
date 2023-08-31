package net.crankedpvp.crankedcore.listeners;

import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class SmoothKnockbackListener implements Listener {
    public class KnockbackFixListener implements Listener {
        @EventHandler
        public void onJoin(PlayerJoinEvent event) {
            ((CraftPlayer)event.getPlayer()).setMaximumNoDamageTicks(19);
        }
    }

}
