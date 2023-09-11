package net.crankedpvp.lootboxes.listeners;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.utils.*;
import net.crankedpvp.lootboxes.CrankedLootboxes;
import net.crankedpvp.lootboxes.inventory.HypeboxAnimationInventory;
import net.crankedpvp.lootboxes.inventory.LuckyBlockAnimationInventory;
import net.crankedpvp.lootboxes.language.Language;
import net.crankedpvp.lootboxes.struct.Lootbox;
import net.crankedpvp.lootboxes.struct.LootboxManager;
import net.crankedpvp.lootboxes.struct.RewardType;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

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
            if(!LootboxManager.isLootbox(itemStack)) return;
            event.setCancelled(true);
            final NBTItem nbtItem = new NBTItem(itemStack);
            final Lootbox lootbox = plugin.getLootboxRegister().getLootbox(nbtItem.getOrCreateCompound("cosmicData").getString("lootboxID"));
            if(lootbox == null) return;
            if(lootbox.getRewards().isEmpty()) return;

            int looper = (lootbox.getRewardType().equals(RewardType.LOOTBOX) || lootbox.getRewardType().equals(RewardType.BUNDLE)) ? (event.getPlayer().isSneaking() ? itemStack.getAmount() : 1) : 1;
            for (int i = 0; i < looper; i++) {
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

                //event.getPlayer().sendMessage(Language.PREFIX.getMessage() + Language.LOOTBOX_OPENED.getMessage().replace("%lootbox%", StringUtils.toNiceString(lootbox.getId())));
                if(i == 0) event.getPlayer().playSound(event.getPlayer().getLocation(), Sound.SUCCESSFUL_HIT, 0.5F, 0.5F);

                if(lootbox.getRewardType() == RewardType.HYPEBOX) {
                    HypeboxAnimationInventory hypeboxAnimationInventory = new HypeboxAnimationInventory(event.getPlayer(), lootbox);
                    hypeboxAnimationInventory.getUI().open(event.getPlayer());
                    return;
                }
                if(lootbox.getRewardType() == RewardType.LUCKY_BLOCK) {
                    LuckyBlockAnimationInventory luckyBlockAnimationInventory = new LuckyBlockAnimationInventory(event.getPlayer(), lootbox);
                    luckyBlockAnimationInventory.getUI().open(event.getPlayer());
                    return;
                }
                if(lootbox.getRewardType() == RewardType.BUNDLE) {
                    if(lootbox.doesBroadcast()) Bukkit.broadcastMessage(CC.translate("&d&lBundles &8" + Arrow.arrow() + " &f" + LuckpermUtils.getDisplayName(event.getPlayer()) + " &fhas just opened a " + lootbox.getDisplayName() + "&r &fand received:"));
                    lootbox.getRewards().forEach(reward -> {
                        event.getPlayer().getInventory().addItem(reward.getItemStack());
                        if(lootbox.doesBroadcast()) Bukkit.broadcastMessage(CC.translate(" &f• &l" + reward.getItemStack().getAmount() + "x &r" + (reward.getItemStack().hasItemMeta() ? reward.getItemStack().getItemMeta().getDisplayName() : reward.getItemStack().getType().name())));

                    });
                    return;
                }
                if(lootbox.getRewardType() == RewardType.LOOTBOX) {

                    if(lootbox.doesBroadcast()) Bukkit.broadcastMessage(CC.translate("&d&lLootboxes &8" + Arrow.arrow() + " &r" +  LuckpermUtils.getDisplayName(event.getPlayer()) + " &fhas just opened a " + lootbox.getDisplayName() + "&r &fand received:"));
                    final Map<ItemStack, Double> rewards = new HashMap<>();
                    lootbox.getRewards().stream()
                            .filter(Objects::nonNull)
                            .forEach(reward -> rewards.put(reward.getItemStack(), reward.getChance()));
                    for(int rewardNum = 0; rewardNum < lootbox.getAmountOfRewards(); rewardNum++) {
                        ItemStack reward = RandomUtils.getRandomItem(rewards);
                        event.getPlayer().getInventory().addItem(reward);
                        assert reward != null;
                        if(lootbox.doesBroadcast()) Bukkit.broadcastMessage(CC.translate(" &f• &l" + reward.getAmount() + "x &r" + (reward.hasItemMeta() ? reward.getItemMeta().getDisplayName() : reward.getType().name())));
                    }
                }
            }
        }
    }
}