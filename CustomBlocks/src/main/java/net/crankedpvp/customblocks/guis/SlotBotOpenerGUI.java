package net.crankedpvp.customblocks.guis;



import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;

import net.crankedpvp.crankedcore.utils.ExpBottleAPI;
import net.crankedpvp.crankedcore.utils.MoneyNotesAPI;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.EconomyUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.customblocks.struct.CustomBlock;
import net.crankedpvp.customblocks.utils.ChunkUtil;
import net.crankedpvp.customblocks.utils.SlotbotsAPI;
import net.crankedpvp.lootfilter.LootFilterAPI;

import net.crankedpvp.loottable.LootTableAPI;
import net.crankedpvp.loottable.data.LootTable;
import net.crankedpvp.loottable.struct.LootTableType;
import net.crankedpvp.slotbot.SlotBotAPI;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.block.Chest;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;

@Getter
public class SlotBotOpenerGUI {

    private final PaginatedGui customBlockGui;

    public SlotBotOpenerGUI(CustomBlock customBlock, Player p) {
        p.sendMessage(CC.translate("&a&l(!)&a Opening the Personal Slotbot Opener!"));
        p.playSound(p.getLocation(), Sound.CHEST_OPEN, 5, 5);
        this.customBlockGui = new PaginatedGui(3, 27, "Slotbot Custom Block Menu");

        int tickets = SlotbotsAPI.getSlotsInInv(p);



        ItemStack confirmButton = new ItemStack(Material.STAINED_GLASS_PANE, 1, (short) 5);
        ItemMeta meta = confirmButton.getItemMeta();
        meta.setDisplayName(CC.translate("&a&lConfirm Button"));
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate("&7&nRight-Click&7 to open &f" + tickets + "&7 Slotbot Tickets"));
        meta.setLore(lore);
        confirmButton.setItemMeta(meta);


        this.customBlockGui.setItem(2, 3, new GuiItem(customBlock.getType().build(0)));


        customBlockGui.setItem(2, 5, new GuiItem(confirmButton, event -> {


            if (tickets == 0) {
                p.sendMessage(CC.translate("&c&l(!)&c You have no slots in your inventory!"));
                return;
            }

            int a = tickets;

            Location nearbyChest = ChunkUtil.getClosestChestLocation(customBlock.getLocation());
            if (nearbyChest != null) {
                Chest chest = (Chest) nearbyChest.getBlock().getState();
                if (!ChunkUtil.isEmpty(chest.getInventory())) {
                    p.sendMessage(CC.translate("&c&l(!)&c Please empty the chest before opening new slotbots!"));
                    return;
                }
                //remove slots from player inv
                Inventory inventory = p.getInventory();
                for (ItemStack itemStack : inventory) {
                    if (SlotBotAPI.isSlotBot(itemStack)) {
                        inventory.remove(itemStack);
                    }
                }
                p.getInventory().setContents(inventory.getContents());
                p.closeInventory();
                p.playSound(p.getLocation(), Sound.VILLAGER_YES, 5, 5);

                while (a != 0) {

                    if (!ChunkUtil.isEmpty(chest.getInventory())) {
                        Location newNearbyChest = ChunkUtil.getClosestChestLocation(chest.getLocation());
                        if (newNearbyChest != null) {
                            chest = (Chest) newNearbyChest.getBlock().getState();
                        }
                    }
                    final ItemStack itemStack = LootTableAPI.getRandomLootItem(LootTableType.SLOTBOT);
                    if (!LootFilterAPI.isFiltered(p, LootTableType.SLOTBOT, itemStack)) {
                        if (MoneyNotesAPI.isMoneyNote(itemStack)) {
                            double moneyNoteVal = MoneyNotesAPI.getMoneyAmount(itemStack);
                            EconomyUtils.depositBalance(p, moneyNoteVal);
                            p.playSound(p.getLocation(), Sound.ORB_PICKUP, 1.0f, 1.0f);
                            p.sendMessage(ChatColor.GREEN.toString() + ChatColor.BOLD.toString() + "+ $" + moneyNoteVal);
                        } else if (ExpBottleAPI.isXpBottle(itemStack)) {
                            int xpValue = ExpBottleAPI.getXpAmount(itemStack);
                            int exp = (p.getTotalExperience() + xpValue);
                            p.setTotalExperience(0);
                            p.setExp(0);
                            p.setLevel(0);
                            p.giveExp(exp);
                            p.playSound(p.getLocation(), Sound.ORB_PICKUP, 1.0f, 1.0f);
                            p.sendMessage(ChatColor.GREEN.toString() + ChatColor.BOLD.toString() + "+ " + xpValue + " xp");
                        } else {
                            if (itemStack == null) continue;
                            chest.getInventory().addItem(itemStack);
                        }
                    }
                    a--;
                }


            } else {
                p.sendMessage(CC.translate("&c&l(!)&c There are no nearby empty chests to fill with loot"));
            }





        }));

        customBlockGui.getFiller().fillBorder(new GuiItem(new ItemBuilder(new ItemStack(Material.STAINED_GLASS_PANE, 1, (short) 7)).setName(CC.translate("&7")).build()));

        customBlockGui.setDefaultClickAction(event -> event.setCancelled(true));


        ItemStack clearButton = new ItemBuilder(Material.HOPPER, CC.translate("&c&lClear Chests"))
                .addLoreLine(CC.translate("&7Click here to clear all nearby chests."))
                .build();
        customBlockGui.setItem(2, 7, new GuiItem(clearButton, event -> {


            int counter = 0;
            for (Location location : ChunkUtil.getNearbyChests(customBlock.getLocation())) {
                Chest chest = (Chest) location.getBlock().getState();

                if (!ChunkUtil.isEmpty(chest.getInventory())) {
                    chest.getInventory().clear();
                    counter++;
                }
            }
            if (counter == 0) {
                p.sendMessage(CC.translate("&c&l(!)&c There are no nearby chests to clear."));

                return;
            }

            p.closeInventory();
            p.playSound(p.getLocation(), Sound.VILLAGER_YES, 5, 5);
            p.sendMessage(CC.translate("&c&l(!)&c Cleared " + counter + " nearby chests."));


        }));


    }
}
