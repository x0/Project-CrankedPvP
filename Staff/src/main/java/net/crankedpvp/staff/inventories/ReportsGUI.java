package net.crankedpvp.staff.inventories;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.SoundUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.SkullUtils;
import net.crankedpvp.staff.StaffPlugin;
import net.crankedpvp.staff.struct.Report;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;

import java.time.format.DateTimeFormatter;

public class ReportsGUI {

    private final static DateTimeFormatter DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    private final static ItemStack PREV_PAGE = (new ItemBuilder(Material.ARROW, "&c<- Previous Page", "&7Right-Click&7 to go to the previous page.")).colorize().build();
    private final static ItemStack NEXT_PAGE = (new ItemBuilder(Material.ARROW, "&aNext Page ->", "&7Right-Click&7 to go to the next page.")).colorize().build();


    @Getter
    private final PaginatedGui reportsInventory;

    public ReportsGUI() {
        this.reportsInventory = Gui.paginated()
                .disableAllInteractions()
                .pageSize(27)
                .rows(4)
                .title(Component.text("View Reports"))
                .create();

        this.reportsInventory.setItem(4, 3, new GuiItem(PREV_PAGE, event -> reportsInventory.previous()));
        this.reportsInventory.setItem(4, 7, new GuiItem(NEXT_PAGE, event -> reportsInventory.next()));

        this.reportsInventory.setItem(4, 5, new GuiItem(new ItemBuilder(Material.BARRIER).setName("&cClose").colorize().build(), event -> {
            event.setCancelled(true);
            event.getWhoClicked().closeInventory();
        }));

        this.populateGui();

        this.reportsInventory.getFiller().fillBottom(new GuiItem(new ItemBuilder(Material.STAINED_GLASS_PANE).setName("&7").colorize().setDurability((short) 7).build()));

    }

    private void populateGui() {
        for (Report report : StaffPlugin.getInstance().getReportManager().getCacheValues()) {
            OfflinePlayer reported = Bukkit.getOfflinePlayer(report.getReported());
            OfflinePlayer reporter = Bukkit.getOfflinePlayer(report.getReporter());

            this.reportsInventory.addItem(new GuiItem(
                    new ItemBuilder(SkullUtils.getSkullFromPlayer(reported))
                            .setName("&c&lReport ID:&7 " + report.getReportID())
                            .setLore(
                                    "",
                                    "&c&lInfo:",
                                    "&7From: &f" + reporter.getName(),
                                    "&7Reported: &f" + reported.getName(),
                                    "&7Reason: &f" + report.getReason(),
                                    "&7Date: &f" + DATE_TIME_FORMAT.format(report.getDateTimeOfReport()),
                                    "",
                                    "&c&lActions:",
                                    "&7Right-Click: &fDelete report",
                                    "&7Left-Click: &fTeleport to reported player"
                            )
                            .colorize()
                            .build(),
                    event -> {
                        if (event.getClick() == ClickType.RIGHT) {
                            StaffPlugin.getInstance().getReportManager().removeFromCache(report);
                            this.reportsInventory.clearPageItems();
                            this.populateGui();
                            this.reportsInventory.update();
                            SoundUtils.playSuccessSound(((Player) event.getWhoClicked()));
                        } else if (event.getClick() == ClickType.LEFT) {
                            if (reported.isOnline()) {
                                event.getWhoClicked().teleport((Player) reported);
                            }
                        }
                    }
            ));
        }
    }
}
