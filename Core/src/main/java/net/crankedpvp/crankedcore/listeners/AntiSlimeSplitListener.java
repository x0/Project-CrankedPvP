package net.crankedpvp.crankedcore.listeners;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.SlimeSplitEvent;

public class AntiSlimeSplitListener implements Listener {
    @EventHandler
    public void slimeSplit(SlimeSplitEvent e) {
        e.setCancelled(true);
    }
}
