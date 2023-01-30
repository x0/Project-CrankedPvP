package net.crankedpvp.customblocks.listeners;


import net.crankedpvp.customblocks.CustomBlocks;
import net.crankedpvp.customblocks.CustomBlocksAPI;
import net.crankedpvp.customblocks.data.CustomBlockManager;
import net.crankedpvp.customblocks.struct.CustomBlock;
import net.crankedpvp.customblocks.struct.CustomBlockType;
import net.crankedpvp.customblocks.struct.abilities.LevelAble;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.EconomyUtils;
import net.crankedpvp.crankedutils.utils.FactionUtils;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.inventory.ItemStack;

public class CustomBlockPlaceListener implements Listener {
    private CustomBlockManager customBlockManager;
    private CustomBlocks customBlocks;

    public CustomBlockPlaceListener(CustomBlocks plugin) {
        this.customBlocks = plugin;
        this.customBlockManager = plugin.getCustomBlockManager();
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onPlace(BlockPlaceEvent event) throws IllegalAccessException, InstantiationException {
        ItemStack item = event.getItemInHand();
        if (event.isCancelled()) return;
        if (CustomBlocksAPI.isCustomBlockItem(item)) {
            CustomBlockType type = CustomBlocksAPI.getTypeFromItem(item);

            if (FactionUtils.isWilderness(event.getBlock().getLocation())) {
                event.getPlayer().sendMessage(CC.translate("&c&l(!)&c You cannot place custom blocks in wilderness!"));
                event.setCancelled(true);
                return;
            }
            if (!EconomyUtils.hasBalance(event.getPlayer(), type.getPlacePrice())) {
                event.getPlayer().sendMessage(CC.translate("&c&l(!)&c You do not have enough money to place the " + type.getDisplayName() + " Custom Block!"));
                event.setCancelled(true);
                return;
            }

            if (CustomBlocksAPI.chunkContainsCustomBlock(event.getBlock().getLocation(), type)) {
                event.getPlayer().sendMessage(CC.translate("&c&l(!)&c This chunk already contains a " + type.getDisplayName() + " Custom Block!"));
                event.setCancelled(true);
                return;
            }

            event.getPlayer().sendMessage(CC.translate("&c&l- $" + NumberUtils.formatMoney(type.getPlacePrice())));
            EconomyUtils.withdrawBalance(event.getPlayer(), type.getPlacePrice());

            CustomBlock customBlock = type.getCustomBlockClass().newInstance();
            customBlock.setLocation(event.getBlock().getLocation());

            if (customBlock instanceof LevelAble) {
                ((LevelAble) customBlock).setLevel(CustomBlocksAPI.getLevelFromItem(item));
            }
            customBlockManager.addToCache(customBlock);
        }
    }
}
