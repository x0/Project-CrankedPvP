package net.crankedpvp.grindingsword.listeners;

import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.grindingsword.GrindingSwordAPI;
import net.crankedpvp.grindingsword.GrindingSwordPlugin;
import net.crankedpvp.grindingsword.inventory.GrindingSwordInventory;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

public class OpenSwordInventoryListener implements Listener {

    private final GrindingSwordPlugin plugin;
    public OpenSwordInventoryListener(GrindingSwordPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void openSwordInventoryAction(PlayerInteractEvent event) {
        if(ItemUtils.isAirOrNull(event.getItem())) return;
        if(event.getPlayer() == null) return;
        if(!(event.getAction() == Action.RIGHT_CLICK_AIR || event.getAction() == Action.RIGHT_CLICK_BLOCK)) return;
        if(!event.getPlayer().isSneaking()) return;

        ItemStack itemStack = event.getItem();
        if(!GrindingSwordAPI.isGrindingSword(itemStack)) return;

        GrindingSwordInventory grindingSwordInventory = new GrindingSwordInventory(itemStack);
        grindingSwordInventory.getUI().open(event.getPlayer());
    }
}
