package net.crankedpvp.lootboxes.listeners;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.utils.StringUtils;
import net.crankedpvp.lootboxes.CrankedLootboxes;
import net.crankedpvp.lootboxes.inventory.PreviewLootboxInventory;
import net.crankedpvp.lootboxes.language.Language;
import net.crankedpvp.lootboxes.struct.LootboxManager;
import org.bukkit.Sound;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;

public class PreviewLootboxListener implements Listener {

    private final CrankedLootboxes plugin;
    public PreviewLootboxListener(CrankedLootboxes plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        if(event.getPlayer() == null) return;
        if(event.getItem() == null) return;
        if(event.getAction() == Action.LEFT_CLICK_BLOCK || event.getAction() == Action.LEFT_CLICK_AIR) {
            if (LootboxManager.isLootbox(event.getItem())) {
                event.setCancelled(true);
                final NBTItem nbtItem = new NBTItem(event.getItem());
                final String name = nbtItem.getCompound("cosmicData").getString("lootboxID");
                PreviewLootboxInventory previewLootInventory = new PreviewLootboxInventory(event.getPlayer(), name, this.plugin);
                previewLootInventory.getUI().open(event.getPlayer());
                event.getPlayer().sendMessage(Language.PREFIX.getMessage() + Language.PREVIEW_LOOT.getMessage().replace("%lootbox%", StringUtils.toNiceString(name)));
                event.getPlayer().playSound(event.getPlayer().getLocation(), Sound.CHEST_OPEN, 1.0F, 2.0F);
            }
        }
    }

}
