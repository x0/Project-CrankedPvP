package net.crankedpvp.crankedenchants.inventories;

import dev.triumphteam.gui.guis.BaseGui;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;
import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.items.BookBuilder;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.util.List;
import java.util.stream.Collectors;

@Getter
public class EnchantsUI {

    private final static ItemStack PREV_PAGE = (new ItemBuilder(Material.ARROW, "&c<- Previous Page", "&7Right-Click&7 to go to the previous page.")).colorize().build();
    private final static ItemStack NEXT_PAGE = (new ItemBuilder(Material.ARROW, "&aNext Page ->", "&7Right-Click&7 to go to the next page.")).colorize().build();

    private final PaginatedGui enchantsGUI;

    public EnchantsUI(BaseGui previousGUI, List<Enchantment> enchants) {
        this.enchantsGUI = Gui.paginated()
                .title(Component.text("Enchantments (" + enchants.size() + ")"))
                .pageSize(27)
                .rows(4)
                .create();

        this.enchantsGUI.setDefaultClickAction(event -> event.setCancelled(true));

        this.enchantsGUI.setCloseGuiAction(event -> {
                    Bukkit.getScheduler().runTaskLater(CrankedEnchants.getInstance(), () -> {
                        previousGUI.open(event.getPlayer());
                    }, 3L);
                }
        );

        this.enchantsGUI.setItem(4, 3, new GuiItem(PREV_PAGE, event -> enchantsGUI.previous()));
        this.enchantsGUI.setItem(4, 7, new GuiItem(NEXT_PAGE, event -> enchantsGUI.next()));

        this.enchantsGUI.setItem(4, 5, new GuiItem(new ItemBuilder(Material.BARRIER).setName("&cGo Back").colorize().build(), event -> {
            event.getWhoClicked().closeInventory();
            previousGUI.open(event.getWhoClicked());
            event.setCancelled(true);
        }));

        this.enchantsGUI.getFiller().fillBottom(new GuiItem(new ItemBuilder(Material.STAINED_GLASS_PANE).setName("&7").colorize().setDurability((short) 7).build()));

        for (Enchantment enchantment : enchants) {
            ItemStack itemStack = new ItemBuilder(Material.PAPER)
                    .setName(enchantment.getTier().getColor() + "&n" + enchantment.getName())
                    .setLore(
                            "&7Max Level: &f" + enchantment.getMax(),
                            "&7Stackable: " + (enchantment.isStackable() ? "&aYes" : "&cNo"),
                            ""
                    )
                    .addLore(enchantment.getDescription().stream().map(str -> "&f" + str).collect(Collectors.toList()))
                    .addLore(
                            "",
                            "&7&l" + enchantment.getType().getFormatedName() + " &7Enchantment"
                    )
                    .colorize()
                    .build();

            this.enchantsGUI.addItem(new GuiItem(itemStack, event -> {
                if(event.getWhoClicked().hasPermission("cranked.admin")) event.getWhoClicked().getInventory().addItem(
                        new BookBuilder(enchantment).setSuccessRate(100).setDestroyRate(100).build()
                );
            }));
        }
    }


}
