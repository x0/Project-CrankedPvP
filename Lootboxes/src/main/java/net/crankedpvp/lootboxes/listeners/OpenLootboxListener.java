package net.crankedpvp.lootboxes.listeners;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.utils.InventoryUtils;
import net.crankedpvp.crankedutils.utils.StringUtils;
import net.crankedpvp.lootboxes.CrankedLootboxes;
import net.crankedpvp.lootboxes.language.Language;
import net.crankedpvp.lootboxes.struct.Lootbox;
import net.crankedpvp.lootboxes.struct.LootboxManager;
import net.crankedpvp.lootboxes.struct.Reward;
import org.bukkit.Sound;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class OpenLootboxListener implements Listener {
    private final CrankedLootboxes plugin;
    public OpenLootboxListener(CrankedLootboxes plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        if(event.getAction() == null) return;
        if (event.getAction() == Action.RIGHT_CLICK_AIR || event.getAction() == Action.RIGHT_CLICK_BLOCK) {
            ItemStack itemStack = event.getItem();
            if (LootboxManager.isLootbox(itemStack)) {
                event.setCancelled(true);
                NBTItem nbtItem = new NBTItem(itemStack);
                Lootbox lootbox = plugin.getLootboxRegister().getLootbox(nbtItem.getOrCreateCompound("cosmicData").getString("lootboxID"));
                if(!InventoryUtils.hasAvaliableSlot(event.getPlayer(), lootbox.getAmountOfRewards())) {
                    event.getPlayer().sendMessage(Language.PREFIX.getMessage() + Language.FULL_INVENTORY.getMessage());
                    event.getPlayer().playSound(event.getPlayer().getLocation(), Sound.LAVA_POP, 1.0F, 1.0F);
                    return;
                }
                int amount = itemStack.getAmount();
                if (amount <= 1) {
                    event.getPlayer().setItemInHand(null);
                } else {
                    itemStack.setAmount(amount - 1);
                    event.getPlayer().setItemInHand(itemStack);
                }
                event.getPlayer().sendMessage(Language.PREFIX.getMessage() + Language.LOOTBOX_OPENED.getMessage().replace("%lootbox%", StringUtils.toNiceString(lootbox.getId())));
                event.getPlayer().playSound(event.getPlayer().getLocation(), Sound.SUCCESSFUL_HIT, 0.5F, 0.5F);

                final List<ItemStack> rewards = new ArrayList<>();
                for (Reward reward : lootbox.getRewards()) {
                    for(int t = 0; t < reward.getChance(); t++) {
                        rewards.add(reward.getItemStack());
                    }
                }

                for(int i = 0; i < lootbox.getAmountOfRewards(); i++) {
                    event.getPlayer().getInventory().addItem(rewards.get(ThreadLocalRandom.current().nextInt(rewards.size())));
                }


            }
        }
    }
}