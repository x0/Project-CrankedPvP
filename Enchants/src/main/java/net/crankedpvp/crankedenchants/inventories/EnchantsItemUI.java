package net.crankedpvp.crankedenchants.inventories;

import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;
import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.inventory.ItemStack;

import java.util.List;

@Getter
public class EnchantsItemUI {
    private final PaginatedGui enchantsItemUI;

    public EnchantsItemUI() {
        this.enchantsItemUI = new PaginatedGui(3, 27, "Enchants based on item");
        this.enchantsItemUI.setDefaultClickAction(event -> event.setCancelled(true));
        for (GearType gearType : GearType.values()) {
            if (gearType.isDisplayInGUI()) {
                enchantsItemUI.addItem(new GuiItem(getDisplayItem(gearType), event -> {
                    EnchantsUI enchantsUI = new EnchantsUI(this.getEnchantsItemUI(), (List<Enchantment>) EnchantRegister.getInstance().getOrderedEnchantments(gearType));
                    enchantsUI.getEnchantsGUI().open(event.getWhoClicked());
                }));
            }
        }
    }

    public ItemStack getDisplayItem(GearType type) {
        return new ItemBuilder(type.getDisplay(), "&b&l" + type.getFormatedName() + " Enchants", "&7Click to view the " + type.getFormatedName() + " enchants.").colorize().build();
    }
}
