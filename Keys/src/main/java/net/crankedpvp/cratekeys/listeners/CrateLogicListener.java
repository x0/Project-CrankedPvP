package net.crankedpvp.cratekeys.listeners;

import net.crankedpvp.cratekeys.CrankedCrateKeysAPI;
import net.crankedpvp.cratekeys.data.CrateData;
import net.crankedpvp.cratekeys.enums.CrateKeyType;
import net.crankedpvp.cratekeys.inventory.LootPreviewGUI;
import net.crankedpvp.cratekeys.items.CratePlacementItem;
import net.crankedpvp.cratekeys.managers.CrateDataManager;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.Chest;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

public class CrateLogicListener implements Listener {
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPlace(BlockPlaceEvent event) {
        ItemStack item = event.getPlayer().getItemInHand();
        CrateKeyType type = CratePlacementItem.getCrateType(item);
        if (type == null)
            return;
        final Block block = event.getBlock();
        CrateDataManager.newInstance(type, block.getLocation());
    }

    @EventHandler(priority = EventPriority.LOW)
    public void placeKey(PlayerInteractEvent event) {
        if(event.getItem() == null || event.getItem().getType() == Material.AIR) return;
        if(event.getItem().getType() != Material.TRIPWIRE_HOOK) return;
        if(CrankedCrateKeysAPI.isCrateKey(event.getItem())) {
            event.setCancelled(true);
            return;
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onBreak(BlockBreakEvent event) {
        Block block = event.getBlock();
        if (!(block.getState() instanceof Chest))
            return;
        Chest chest = (Chest) block.getState();
        CrateData data = CrankedCrateKeysAPI.findCrate(chest.getLocation());
        if (data == null)
            return;
        CrateDataManager.removeInstance(data);
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onInteract(PlayerInteractEvent event) {
        if (event.getAction() != Action.LEFT_CLICK_BLOCK)
            return;
        Player player = event.getPlayer();
        Block block = event.getClickedBlock();
        if (!(block.getState() instanceof Chest))
            return;
        Chest chest = (Chest) block.getState();
        CrateData data = CrankedCrateKeysAPI.findCrate(chest.getLocation());
        if (data == null)
            return;

        if (player.isSneaking() && player.isOp()) return;

        event.setCancelled(true);

        LootPreviewGUI lootPreviewGUI = new LootPreviewGUI(data.getCrateType());
        lootPreviewGUI.getCratePreviewInventory().open(player);
    }

}
