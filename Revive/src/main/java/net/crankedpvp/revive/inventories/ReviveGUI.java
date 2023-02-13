package net.crankedpvp.revive.inventories;

import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;
import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.LocationUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.revive.CrankedRevivePlugin;
import net.crankedpvp.revive.data.ReviveLog;
import net.crankedpvp.revive.data.ReviveUser;
import net.crankedpvp.revive.data.SetData;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Bukkit;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.stream.Collectors;

@Getter
public class ReviveGUI {
    private final PaginatedGui reviveGUI;
    private final DateTimeFormatter DATE_FORMATED = DateTimeFormatter.ofPattern("EEE, MMM dd | HH:mm");

    public ReviveGUI(ReviveUser reviveUser) {
        LocalDateTime localDateTime = LocalDateTime.now(ZoneId.of("America/New_York"));
        String date = localDateTime.format(DATE_FORMATED);
        if (reviveUser.getPlayer() != null) {
            this.reviveGUI = new PaginatedGui(6, 45, Bukkit.getPlayer(reviveUser.getUuid()).getName() + "'s Revive Menu");
        } else {
            this.reviveGUI = new PaginatedGui(6, 45, reviveUser.getUuid().toString() + " Revive Menu");
        }
        this.reviveGUI.setDefaultClickAction(event -> event.setCancelled(true));

        for (ReviveLog reviveLog : reviveUser.getReviveLogs()) {
            SetData setData = reviveLog.getSetData();
            if (setData == null) continue;
            ItemStack reviveLogItem = new ItemBuilder(Material.ENDER_CHEST, "&c&lRevive Inventory &c&l(&7" + date + " EST&c&l)")
                    .addLoreLine("")
                    .addLoreLine("&c&lDeath Information")
                    .addLoreLine("&c&l* &7Killer: &f" + reviveLog.getKillerName())
                    .addLoreLine("&c&l* &7Location: &f" + LocationUtils.locationToFancy(reviveLog.getLocation()))
                    .addLoreLine("&c&l* &7Last Damage: &f" + reviveLog.getLastDamage())
                    .addLoreLine("&c&l* &7Items: &f" + reviveLog.getItems().size())
                    .addLoreLine("")
                    .addLoreLine("&c&lCache Information")
                    .addLoreLine("&c&l* &7Armor Set: &f" + setData.getArmorSet())
                    .addLoreLine("&c&l* &7Star Items: &f" + String.join(", ", setData.getStarItems()))
                    .addLoreLine("&c&l* &7Masks: &f" + ((setData.getMasks() == null || setData.getMasks().isEmpty()) ? "None" : String.join(", ", setData.getMasks())))
                    .addLoreLine("&c&l* &7Enchants: &f" + setData.getArmorEnchantments())
                    .addLoreLine("")
                    .addLoreLine("&7&nRight-Click&7 to view revive items.")
                    .addLoreLine("&7&nSHIFT&7 + &7&nLeft-Click&7 to revive this player.")
                    .colorize()
                    .build();
            this.reviveGUI.addItem(new GuiItem(reviveLogItem, event -> {
                if (event.isShiftClick() && event.isLeftClick()) {
                    reviveLog.revivePlayer((Player) event.getWhoClicked());
                    ReviveGUI reviveGUI = new ReviveGUI(CrankedRevivePlugin.getInstance().getReviveManager().getReviveUser(reviveLog.getUuid()));
                    reviveGUI.getReviveGUI().open(event.getWhoClicked());
                } else {
                    RevivePreviewGUI revivePreviewGUI = new RevivePreviewGUI(reviveLog);
                    revivePreviewGUI.getRevivePreviewGUI().open(event.getWhoClicked());
                }
            }));
        }
        this.reviveGUI.getFiller().fillBottom(new GuiItem(createFillerItem()));

        reviveGUI.setItem(6, 1, new GuiItem(createPreviousItem(), event -> {
            reviveGUI.previous();
            event.setCancelled(true);
        }));

        reviveGUI.setItem(6, 9, new GuiItem(createNextItem(), event -> {
            reviveGUI.next();
            event.setCancelled(true);
        }));

    }

    public ItemStack createPreviousItem() {
        return new ItemBuilder(Material.ARROW, CC.translate("&c<- Previous Page"), "&7Right-Click&7 to go to the previous page.").colorize().build();
    }
    public ItemStack createNextItem() {
        return new ItemBuilder(Material.ARROW, CC.translate("&aNext Page ->"), "&7Right-Click&7 to go to the next page.").colorize().build();

    }
    public ItemStack createFillerItem() {
        return new ItemBuilder(new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.GRAY.getData())).setName("&7").colorize().build();
    }
}
