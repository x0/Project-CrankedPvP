package net.crankedpvp.crankedenchants.inventories;

import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;
import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.inventory.ItemStack;

import java.util.List;

@Getter
public class EnchantsItemUI {
    private final PaginatedGui enchantsItemUI;

    public EnchantsItemUI() {
        this.enchantsItemUI = new PaginatedGui(3, 27, "Enchants based on item");
        this.enchantsItemUI.setDefaultClickAction(event -> event.setCancelled(true));
        this.enchantsItemUI.setCloseGuiAction(event -> Bukkit.getScheduler().runTaskLater(CrankedEnchants.getInstance(), () -> {

            MainEnchantsUI mainEnchantsUI = new MainEnchantsUI();
            mainEnchantsUI.getEnchantsGUI().open(event.getPlayer());
        }, 1L));
        for (EnchantType enchantType : EnchantType.values()) {
            if (enchantType.isDisplayInGUI()) {
                enchantsItemUI.addItem(new GuiItem(getDisplayItem(enchantType), event -> {
                    EnchantsUI enchantsUI = new EnchantsUI(this.getEnchantsItemUI(), (List<Enchantment>) EnchantRegister.getInstance().getOrderedEnchantments(enchantType));
                    enchantsUI.getEnchantsGUI().open(event.getWhoClicked());
                }));
            }
        }
    }

    public ItemStack getDisplayItem(EnchantType type) {
        return new ItemBuilder(type.getDisplay(), "&b&l" + type.getFormatedName() + " Enchants", "&7Click to view the " + type.getFormatedName() + " enchants.").colorize().build();
    }
}
