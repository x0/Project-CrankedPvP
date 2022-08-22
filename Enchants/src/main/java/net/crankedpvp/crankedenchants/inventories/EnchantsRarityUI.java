package net.crankedpvp.crankedenchants.inventories;

import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

@Getter
public class EnchantsRarityUI {




    private PaginatedGui enchantsTypeUI;

    public EnchantsRarityUI() {
        this.enchantsTypeUI = new PaginatedGui(3, 27, "Enchants based on rarity");
        this.enchantsTypeUI.setDefaultClickAction(event -> event.setCancelled(true));

        for (EnchantTier tier : EnchantTier.values()) {
                enchantsTypeUI.addItem(new GuiItem(getDisplayItem(tier), event -> {
                    EnchantsGUI enchantsGUI = new EnchantsGUI(EnchantRegister.getInstance().getOrderedEnchantments(tier));
                    enchantsGUI.getEnchantsGUI().open(event.getWhoClicked());
                }));
        }
    }

    public ItemStack getDisplayItem(EnchantTier tier) {
        return new ItemBuilder(new ItemBuilder(Material.STAINED_GLASS_PANE, 1, tier.getGuiItemGlassColor(), tier.getColor() + tier.getFormatedName() + " Enchants", "&7Click to view the " + tier.getFormatedName() + " enchants.").colorize()).build();
    }
}
