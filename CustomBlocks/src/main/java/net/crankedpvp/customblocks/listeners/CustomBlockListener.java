package net.crankedpvp.customblocks.listeners;

import net.crankedpvp.customblocks.CustomBlocks;
import net.crankedpvp.customblocks.data.CustomBlockManager;
import net.crankedpvp.customblocks.struct.CustomBlock;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;

public class CustomBlockListener implements Listener {
    private CustomBlockManager customBlockManager;
    private CustomBlocks customBlocks;

    public CustomBlockListener(CustomBlocks plugin) {
        this.customBlocks = plugin;
        this.customBlockManager = plugin.getCustomBlockManager();
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onInteract(PlayerInteractEvent event) {
        if (event.getAction() == Action.RIGHT_CLICK_BLOCK && !event.isCancelled() && customBlockManager.getCustomBlockData(event.getClickedBlock().getLocation()) != null) {
            event.setCancelled(true);
            CustomBlock customBlock = customBlockManager.getCustomBlockData(event.getClickedBlock().getLocation());
            customBlock.onClick(event.getPlayer());
        }
    }
}
