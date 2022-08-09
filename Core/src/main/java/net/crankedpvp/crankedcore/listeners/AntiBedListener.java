package net.crankedpvp.crankedcore.listeners;

import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.player.PlayerBedEnterEvent;

public class AntiBedListener implements Listener {
    @EventHandler
    public void clickBed(PlayerBedEnterEvent e) {
        e.setCancelled(true);

    }

    @EventHandler
    public void onBlockplace(BlockPlaceEvent e) {
        if (e.getBlock().getType() == Material.BED) {
            e.getPlayer().sendMessage(CC.Red + "You cannot place this beds!");
            e.setCancelled(true);
        }
    }
}
