package net.crankedpvp.revive.inventories;

import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.TimeUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.revive.CrankedRevivePlugin;
import net.crankedpvp.revive.data.ReviveLog;
import net.crankedpvp.revive.data.ReviveUser;
import net.crankedpvp.revive.data.SetData;
import org.bukkit.Bukkit;
import org.bukkit.DyeColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

@Getter
public class ReviveGUI {
    private final PaginatedGui reviveGUI;
    private final DateTimeFormatter DATE_FORMATED = DateTimeFormatter.ofPattern("EEE, MMM dd | HH:mm");

    public ReviveGUI(ReviveUser reviveUser) {

        if (reviveUser.getPlayer() != null) {
            this.reviveGUI = new PaginatedGui(6, 45, Bukkit.getPlayer(reviveUser.getUuid()).getName() + "'s Revive Menu");
        } else {
            this.reviveGUI = new PaginatedGui(6, 45, reviveUser.getUuid().toString() + " Revive Menu");
        }
        this.reviveGUI.setDefaultClickAction(event -> event.setCancelled(true));

        for (ReviveLog reviveLog : reviveUser.getReviveLogs()) {

            Instant instant = Instant.ofEpochMilli(reviveLog.getTime());
            ZonedDateTime currentDateTime = instant.atZone(ZoneId.of("America/New_York"));
            String reviveLogDate = currentDateTime.format(DATE_FORMATED);


            SetData setData = reviveLog.getSetData();
            if (setData == null) continue;
            Location loc = reviveLog.getLocation();
            ItemStack reviveLogItem = new ItemBuilder(Material.ENDER_CHEST, "&c&lRevive Inventory &c&l(&7" + reviveLogDate + " EST&c&l)")
                    .addLoreLine("")
                    .addLoreLine("&c&lDeath Information")
                    .addLoreLine(" &c&l• &7Killer: &f" + reviveLog.getKillerName())
                    .addLoreLine(" &c&l• &7World: &f" + loc.getWorld().getName())
                    .addLoreLine(" &c&l• &7Location: &fx: " + Math.round(loc.getX()) + ", y: " + Math.round(loc.getY()) + ", z: " + Math.round(loc.getZ()))
                    .addLoreLine(" &c&l• &7Last Damage: &f" + reviveLog.getLastDamage())
                    .addLoreLine(" &c&l• &7Items: &f" + reviveLog.getItems().size())
                    .addLoreLine(" &c&l• &7Died: &f" + getHowLongAgoTheDeathWas(reviveLog) + " Ago")
                    .addLoreLine("")
                    .addLoreLine("&c&lCache Information")
                    .addLoreLine(" &c&l• &7Armor Set: &f" + setData.getArmorSet())
                    .addLoreLine(" &c&l• &7Star Items: &f" + String.join(", ", setData.getStarItems()))
                    .addLoreLine(" &c&l• &7Masks: &f" + ((setData.getMasks() == null || setData.getMasks().isEmpty()) ? "None" : String.join(", ", setData.getMasks())))
                    .addLoreLine(" &c&l• &7Enchants: &f" + setData.getArmorEnchantments())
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

    private String getHowLongAgoTheDeathWas(ReviveLog reviveLog) {
        long longAgo = System.currentTimeMillis() - reviveLog.getTime();
        return TimeUtils.formatMilliseconds(longAgo);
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
