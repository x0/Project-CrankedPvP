package net.crankedpvp.lootboxes.listeners;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.utils.InventoryUtils;
import net.crankedpvp.lootboxes.CrankedLootboxes;
import net.crankedpvp.lootboxes.language.Language;
import net.crankedpvp.lootboxes.struct.Lootbox;
import net.crankedpvp.lootboxes.struct.LootboxManager;
import org.bukkit.Sound;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

public class OpenSidePickerListener implements Listener {
    private final CrankedLootboxes plugin;
    public OpenSidePickerListener(CrankedLootboxes plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        if(event.getAction() == null) return;
        if (event.getAction() == Action.RIGHT_CLICK_AIR || event.getAction() == Action.RIGHT_CLICK_BLOCK) {
            ItemStack itemStack = event.getItem();
            if(!LootboxManager.isLootboxHalfGenerator(itemStack)) return;
            event.setCancelled(true);
            final NBTItem nbtItem = new NBTItem(itemStack);
            final Lootbox lootbox = plugin.getLootboxRegister().getLootbox(nbtItem.getString("leftOrRightHalf"));
            if(lootbox == null) return;
            if(!InventoryUtils.hasAvaliableSlot(event.getPlayer(), lootbox.getAmountOfRewards())) {
                event.getPlayer().sendMessage(Language.PREFIX.getMessage() + Language.FULL_INVENTORY.getMessage());
                event.getPlayer().playSound(event.getPlayer().getLocation(), Sound.LAVA_POP, 1.0F, 1.0F);
                return;
            }

            final int amount = itemStack.getAmount();
            if (amount <= 1) {
                event.getPlayer().setItemInHand(null);
            } else {
                itemStack.setAmount(amount - 1);
                event.getPlayer().setItemInHand(itemStack);
            }

            event.getPlayer().playSound(event.getPlayer().getLocation(), Sound.SUCCESSFUL_HIT, 0.5F, 0.5F);

            if(Math.random() > 0.55) {
                event.getPlayer().getInventory().addItem(lootbox.buildHalf("left"));
                return;
            }
            event.getPlayer().getInventory().addItem(lootbox.buildHalf("right"));
        }
    }
}
