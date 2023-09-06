package net.crankedpvp.cratekeys.inventory;

import com.google.common.collect.Lists;
import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.GuiUtil;
import net.crankedpvp.cratekeys.enums.CrateKeyType;
import net.crankedpvp.loottable.LootTableAPI;
import net.crankedpvp.loottable.struct.LootTableType;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.List;

public class LootPreviewGUI {
    @Getter
    private final PaginatedGui cratePreviewInventory;

    public LootPreviewGUI(CrateKeyType type) {

        this.cratePreviewInventory = new PaginatedGui(6, 28, type.getName() + " Crate Loot Preview");
        cratePreviewInventory.setDefaultClickAction(event -> event.setCancelled(true));
        cratePreviewInventory.getFiller().fillBorder(new GuiItem(GuiUtil.createFillerItem()));

        cratePreviewInventory.setItem(6, 1, new GuiItem(GuiUtil.createPreviousItem(), event -> {
            cratePreviewInventory.previous();
            event.setCancelled(true);
        }));
        cratePreviewInventory.setItem(6, 9, new GuiItem(GuiUtil.createNextItem(), event -> {
            cratePreviewInventory.next();
            event.setCancelled(true);
        }));

        cratePreviewInventory.setItem(1, 5, new GuiItem(createGUIItem()));

        for(ItemStack itemStack : LootTableAPI.getAllLootFromLootTable(LootTableType.valueOf(type.name()))) {
            this.cratePreviewInventory.addItem(new GuiItem(itemStack, event -> {
                event.getWhoClicked().sendMessage(CC.Gray + "All items in this crate have a same chance to be pulled.");
                if(event.getWhoClicked().isOp()) event.getWhoClicked().getInventory().addItem(itemStack);
            }));
        }

        /*
        for (Map.Entry<ItemStack, Double> entry : itemList.entrySet()) {
            ItemStack item = entry.getKey().clone();
            double chance = entry.getValue();

            ItemBuilder itemBuilder = new ItemBuilder(item);
            itemBuilder.addLoreLine("");
            itemBuilder.addLoreLine(CC.translate("&c&l* &7Chance: &f" + chance + "%"));
            itemBuilder.addLoreLine("");
            this.expShopUI.addItem(new GuiItem(itemBuilder.build(), event -> {
                ItemStack found = null;
                if (player.isOp() && event.isShiftClick() && event.isRightClick()) {
                    for (ItemStack i : itemList.keySet()) {
                        if (i.getItemMeta().getDisplayName().equals(item.getItemMeta().getDisplayName())) {
                            found = i;
                        }
                    }

                    itemList.remove(found);
                    CrankedCrateKeysAPI.setItems(type, itemList);
                    CrankedCrateKeysPlugin.getInstance().getCrateLootManager().getCachedCrateLoot().put(type, CrankedCrateKeysAPI.getItems(type));
                    player.sendMessage(CC.translate("&a&l(!)&a Removed " + found.getItemMeta().getDisplayName() +   "&f from the " + type.getPrefixedName() + "&a!"));
                    LootPreviewGUI lootPreviewGUI = new LootPreviewGUI(player, type);
                    lootPreviewGUI.getLootGUI().open(player);
                }

            }));
        }

         */


    }


    public ItemStack createGUIItem() {
        ItemStack item = new ItemStack(Material.BOOK);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(CC.translate("&6&lCrates Info"));
        List<String> lore = Lists.newArrayList();
        lore.add(CC.Gray + "Crate Keys can be unlocked from");
        lore.add(CC.Gray + "killings mobs, /shards shop,");
        lore.add(CC.Gray + "fighting bosses, koth, envoy");
        lore.add(CC.Gray + "and many more other ways.");
        meta.setLore(lore);
        item.setItemMeta(meta);
        return item;
    }

}


