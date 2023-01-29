package net.crankedpvp.crankedenchants.inventories;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;
import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.util.List;

@Getter
public class EnchantsItemUI {

    private final Gui enchantsItemUI;

    public EnchantsItemUI() {
        this.enchantsItemUI = Gui.gui()
                .rows(4)
                .disableAllInteractions()
                .title(Component.text("Select a Material"))
                .create();

        this.enchantsItemUI.setItem(1, 2, this.getDisplayItem(Material.DIAMOND_HELMET, "Helmet"));
        this.enchantsItemUI.setItem(1, 4, this.getDisplayItem(Material.DIAMOND_CHESTPLATE, "Chestplate"));
        this.enchantsItemUI.setItem(1, 6, this.getDisplayItem(Material.DIAMOND_LEGGINGS, "Leggings"));
        this.enchantsItemUI.setItem(1, 8, this.getDisplayItem(Material.DIAMOND_BOOTS, "Boots"));
        this.enchantsItemUI.setItem(2, 3, this.getDisplayItem(Material.DIAMOND_SWORD, "Sword"));
        this.enchantsItemUI.setItem(2, 5, this.getDisplayItem(Material.DIAMOND_AXE, "Axe"));
        this.enchantsItemUI.setItem(2, 7, this.getDisplayItem(Material.DIAMOND_PICKAXE, "Tool"));
        this.enchantsItemUI.setItem(3, 4, this.getDisplayItem(Material.BOW, "Bow"));
        this.enchantsItemUI.setItem(3, 6, this.getDisplayItem(Material.FISHING_ROD, "Fishing Rod"));

        this.enchantsItemUI.setItem(4, 5, new GuiItem(new ItemBuilder(Material.ARROW)
                .setName("&bGo Back")
                .setLore(
                        "&7Go back to select",
                        "&7a new category."
                )
                .colorize()
                .build(),
                event -> {
                    MainEnchantsUI enchantsUI = new MainEnchantsUI();
                    enchantsUI.getEnchantsGUI().open(event.getWhoClicked());
                }
        ));
    }

    public GuiItem getDisplayItem(Material type, String name) {
        return new GuiItem(new ItemBuilder(type)
                .setName("&5" + name + "&7 Enchants")
                .setLore(
                        "",
                        "&fClick me to view of the ",
                        "&d" + name + "&f enchants."
                )
                .colorize()
                .build(), event -> {
                EnchantsUI enchantsUI = new EnchantsUI(this.enchantsItemUI, EnchantRegister.getInstance().getOrderedEnchantments(type));
                enchantsUI.getEnchantsGUI().open(event.getWhoClicked());
        });
    }
}
