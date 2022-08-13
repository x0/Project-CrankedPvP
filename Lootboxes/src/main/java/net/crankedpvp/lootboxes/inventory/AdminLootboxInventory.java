package net.crankedpvp.lootboxes.inventory;

import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.lootboxes.CrankedLootboxes;
import net.crankedpvp.lootboxes.language.Language;
import net.crankedpvp.lootboxes.struct.Lootbox;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Map;
import java.util.Objects;

public class AdminLootboxInventory {

    private final PaginatedGui lootboxMenu;

    public PaginatedGui getUI() {
        return this.lootboxMenu;
    }


    public AdminLootboxInventory(Player player, CrankedLootboxes plugin) {

        Map<String, Lootbox> lootboxObjectMap = plugin.getLootboxRegister().getLootboxes();

        this.lootboxMenu = new PaginatedGui(6, 36, "Cranked Lootboxes");
        this.lootboxMenu.setDefaultClickAction(event -> event.setCancelled(true));
        this.lootboxMenu.getFiller().fillBottom(new GuiItem(createFillerItem()));
        this.lootboxMenu.getFiller().fillTop(new GuiItem(createFillerItem()));
        ItemStack prevPage = new ItemBuilder(Material.ARROW, "&c<- Previous Page", "&7Right-Click&7 to go to the previous page.").colorize().build();
        ItemStack nextPage = new ItemBuilder(Material.ARROW, "&aNext Page ->", "&7Right-Click&7 to go to the next page.").colorize().build();
        ItemStack info = new ItemBuilder(Material.BOOK_AND_QUILL, CC.translate("&cCranked&fPvP &cLootboxes")).build();
        this.lootboxMenu.setItem(1, 5, new GuiItem(info));

        this.lootboxMenu.setItem(6, 1, new GuiItem(prevPage, event -> {
            this.lootboxMenu.previous();
            event.setCancelled(true);
        }));
        this.lootboxMenu.setItem(6, 9, new GuiItem(nextPage, event -> {
            this.lootboxMenu.next();
            event.setCancelled(true);
        }));

        lootboxObjectMap.entrySet().stream()
                .filter(Objects::isNull)
                .filter(obj -> false)
                .filter(lootbox -> lootbox.getValue().createLootbox(1).getType() == Material.AIR)
                .sorted()
                .forEach(lootbox -> {
                    ItemStack itemStack = lootbox.getValue().createLootbox(1);
                    this.lootboxMenu.addItem(new GuiItem(itemStack, event -> {
                        if(player.hasPermission("lootboxes.admin")) {
                            player.getInventory().addItem(itemStack);
                            player.sendMessage(CC.translate(Language.PREFIX.getMessage() + "&aYou have been given a " + lootbox.getKey() + " lootbox"));
                            player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
                        }
                    }));
                });
    }

    private ItemStack createFillerItem() {
        ItemStack item = new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.GRAY.getData());
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(CC.translate("&cCranked&fPvP"));
        item.setItemMeta(meta);
        return item;
    }
}
