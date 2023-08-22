package net.crankedpvp.underworld.listeners;

import net.crankedpvp.crankedutils.utils.Arrow;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PlayerUtils;
import net.crankedpvp.crankedutils.utils.SoundUtils;
import net.crankedpvp.leaderboards.LeaderboardsAPI;
import net.crankedpvp.lootfilter.LootFilterAPI;
import net.crankedpvp.loottable.LootTableAPI;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.struct.config.ConfigManager;
import net.crankedpvp.underworld.struct.events.UnderworldPlayerLevelUpEvent;
import net.crankedpvp.underworld.struct.items.TreasureItemBuilder;
import net.crankedpvp.underworld.struct.player.UnderworldPlayer;
import net.crankedpvp.underworld.struct.player.UnderworldPlayerManager;
import net.crankedpvp.underworld.utils.UnderworldUtils;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

import java.util.concurrent.ThreadLocalRandom;

public class UnderworldItemListener implements Listener {

    private final UnderworldPlayerManager underworldPlayerManager;

    public UnderworldItemListener(UnderworldPlugin plugin) {
        this.underworldPlayerManager = plugin.getUnderworldPlayerManager();
    }


    @EventHandler
    public void onInteractWithLevelSkip(PlayerInteractEvent event) {
        if (!UnderworldUtils.isLevelSkip(event.getItem())) return;
        if (event.getAction() != Action.RIGHT_CLICK_BLOCK && event.getAction() != Action.RIGHT_CLICK_AIR) return;

        UnderworldPlayer underworldPlayer = this.underworldPlayerManager.getFromCache(event.getPlayer().getUniqueId());
        int level = underworldPlayer.getLevel() + 1;

        if (level >= 100) {
            SoundUtils.playErrorSound(event.getPlayer());
            event.getPlayer().sendMessage(CC.translate("&4&lUnderworld &8" + Arrow.arrow() + " &7You have already reached the max level"));
            return;
        }

        if (underworldPlayer.getLevel() == UnderworldPlugin.getInstance().getConfigManager().getConfig(ConfigManager.ConfigFile.SETTINGS).getInt("underworld.max-level")) {
            SoundUtils.playErrorSound(event.getPlayer());
            event.getPlayer().sendMessage(CC.translate("&4&lUnderworld &8" + Arrow.arrow() + " &7&cYou have reached the maximum currently available level"));
            return;
        }

        for (int i = underworldPlayer.getLevel(); i <= level; i++) {
            underworldPlayer.getNotClaimedRewards().add(i);
        }

        underworldPlayer.setLevel(level);
        underworldPlayer.setExp(0);

        UnderworldPlayerLevelUpEvent underworldPlayerLevelUpEvent = new UnderworldPlayerLevelUpEvent(underworldPlayer);
        Bukkit.getPluginManager().callEvent(underworldPlayerLevelUpEvent);

        event.getPlayer().sendMessage(CC.translate("&4&lUnderworld &8" + Arrow.arrow() + " &7Congratulations! You are now level " + level + "."));
        LeaderboardsAPI.getPlayerStats(event.getPlayer().getUniqueId()).incrementUnderworldSkipsUsed();
        if (event.getItem().getAmount() > 1) {
            event.getItem().setAmount(event.getItem().getAmount() - 1);
        } else {
            event.getPlayer().setItemInHand(null);
        }
    }

    @EventHandler
    public void onInteractWithTreasureBag(PlayerInteractEvent event) {
        if(!UnderworldUtils.isTreasureBag(event.getItem())) return;
        if(event.getAction() != Action.RIGHT_CLICK_BLOCK && event.getAction() != Action.RIGHT_CLICK_AIR) return;

        event.setCancelled(true);
        if (event.getItem().getAmount() > 1) {
            event.getItem().setAmount(event.getItem().getAmount() - 1);
        } else {
            event.getPlayer().setItemInHand(null);
        }

        TreasureItemBuilder treasureItemBuilder = new TreasureItemBuilder(event.getItem());
        int rewardAmount = ThreadLocalRandom.current().nextInt(1, 4);
        event.getPlayer().sendMessage(CC.translate("&4&lUnderworld &8" + Arrow.arrow() + " &7You have opened a treasure bag of tier &c" + treasureItemBuilder.getTier() + " &7and received &f" + rewardAmount + " &7rewards"));
        SoundUtils.playSuccessSound(event.getPlayer());
        for(int i = 0; i < rewardAmount; i++) {
            ItemStack randomLootItem = LootTableAPI.getRandomLootItem(treasureItemBuilder.getLootTableType());
            if(randomLootItem == null) continue;
            LootFilterAPI.giveLootTableItem(event.getPlayer(), treasureItemBuilder.getLootTableType(), randomLootItem);
            //PlayerUtils.giveOrDropProtectedItem(event.getPlayer(), randomLootItem, 10);
        }
    }
}
