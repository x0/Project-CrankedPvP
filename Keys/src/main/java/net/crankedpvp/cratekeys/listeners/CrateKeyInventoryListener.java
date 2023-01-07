package net.crankedpvp.cratekeys.listeners;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.InventoryUtils;
import net.crankedpvp.cratekeys.CrankedCrateKeysAPI;
import net.crankedpvp.cratekeys.data.CrateData;
import net.crankedpvp.cratekeys.items.CrateKeyItem;
import net.crankedpvp.leaderboards.LeaderboardsAPI;
import net.crankedpvp.loottable.struct.LootTableType;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.block.Chest;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;

public class CrateKeyInventoryListener implements Listener {

    @EventHandler
    public void onClick(PlayerInteractEvent event) {
        if (event.getAction() != Action.RIGHT_CLICK_BLOCK)
            return;
        Player player = event.getPlayer();
        Block block = event.getClickedBlock();
        if ((block.getState() instanceof Chest)) {
            Chest chest = (Chest) block.getState();
            CrateData data = CrankedCrateKeysAPI.findCrate(chest.getLocation());
            if (data == null) {
                return;
            }
            event.setCancelled(true);
            if (!CrankedCrateKeysAPI.isCrateKey(player.getItemInHand())) {
                player.sendMessage(CC.translate("&c&l(!)&c Please hold a " + data.getCrateType().getPrefix() + CC.Bold +
                        data.getCrateType().getName() + "&f&l Crate Key&c to open this crate."));
                return;
            }
            if (CrateKeyItem.getCrateType(player.getItemInHand()) != data.getCrateType()) {
                player.sendMessage(CC.translate("&c&l(!)&c This is not the correct crate type. You need to click the " + CrateKeyItem.getCrateType(player.getItemInHand()).getPrefix() +
                        CC.Bold + CrateKeyItem.getCrateType(player.getItemInHand()).getName() + CC.Bold + "&f&l Crate&c to open this key."));
                return;
            }
            if (!InventoryUtils.hasAvailableSlot(player)) {
                player.sendMessage(CC.translate("&c&l(!)&c Your inventory is full. Clear some space before opening more keys!"));
                return;
            }

            if (player.isSneaking()) {
                int amountOfKeys = player.getItemInHand().getAmount();
                while (amountOfKeys != 0) {
                    CrankedCrateKeysAPI.giveCrateKeyLoot(player, LootTableType.valueOf(data.getCrateType().name()));
                    amountOfKeys--;
                }
                LeaderboardsAPI.getPlayerStats(player.getUniqueId()).addCrateKeysOpened(amountOfKeys);
                player.setItemInHand(null);
            } else {
                LeaderboardsAPI.getPlayerStats(player.getUniqueId()).addCrateKeysOpened(1);
                CrankedCrateKeysAPI.giveCrateKeyLoot(player, LootTableType.valueOf(data.getCrateType().name()));
                if (player.getItemInHand().getAmount() > 1) {
                    player.getItemInHand().setAmount(player.getItemInHand().getAmount() - 1);
                } else {
                    player.setItemInHand(null);
                }
            }

            player.playSound(player.getLocation(), Sound.LEVEL_UP, 1f, 1f);
        }

    }




}


