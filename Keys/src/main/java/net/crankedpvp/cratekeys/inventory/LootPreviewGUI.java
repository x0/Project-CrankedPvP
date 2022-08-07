package net.crankedpvp.cratekeys.inventory;

import com.google.common.collect.Lists;
import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.cratekeys.CrankedCrateKeysAPI;
import net.crankedpvp.cratekeys.CrankedCrateKeysPlugin;
import net.crankedpvp.cratekeys.enums.CrateType;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class LootPreviewGUI {
    private PaginatedGui expShopUI;
    private CrateType type;


    public PaginatedGui getLootGUI() {
        return this.expShopUI;

    }


    public LootPreviewGUI(Player player, CrateType type) {
        this.type = type;

        this.expShopUI = new PaginatedGui(6, 45, type.getName() + " Crate Loot Preview");


        Map<ItemStack, Double> itemList = CrankedCrateKeysPlugin.getInstance().getCrateLootManager().getCachedCrateLoot().get(type);


        expShopUI.setDefaultClickAction(event -> {
            event.setCancelled(true);
        });

        expShopUI.getFiller().fillBottom(new GuiItem(createFillerItem()));

        ItemStack prevPage = new ItemStack(Material.ARROW);
        ItemMeta prevMeta = prevPage.getItemMeta();
        prevMeta.setDisplayName(CC.translate("&c<- Previous Page"));
        List<String> prevLore = new ArrayList<>();
        prevLore.add(CC.translate("&7Right-Click&7 to go to the previous page."));
        prevMeta.setLore(prevLore);
        prevPage.setItemMeta(prevMeta);

        ItemStack nextPage = new ItemStack(Material.ARROW);
        ItemMeta nextMeta = nextPage.getItemMeta();
        nextMeta.setDisplayName(CC.translate("&aNext Page ->"));
        List<String> nextLore = new ArrayList<>();
        nextLore.add(CC.translate("&7Right-Click&7 to go to the next page."));
        nextMeta.setLore(nextLore);
        nextPage.setItemMeta(nextMeta);

        expShopUI.setItem(6, 1, new GuiItem(prevPage, event -> {
            expShopUI.previous();
            event.setCancelled(true);
        }));

        expShopUI.setItem(6, 9, new GuiItem(nextPage, event -> {
            expShopUI.next();
            event.setCancelled(true);
        }));

        expShopUI.setItem(6, 5, new GuiItem(createGUIItem()));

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

    public ItemStack createFillerItem() {
        ItemStack item = new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.GRAY.getData());
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(CC.translate("&f"));
        item.setItemMeta(meta);
        return item;
    }

}


