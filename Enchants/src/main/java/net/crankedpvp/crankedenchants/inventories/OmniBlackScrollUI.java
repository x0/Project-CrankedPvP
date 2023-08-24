package net.crankedpvp.crankedenchants.inventories;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.items.BookBuilder;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.kyori.adventure.text.Component;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

import java.util.Map;

public class OmniBlackScrollUI {

    @Getter
    private final Gui gui;

    public OmniBlackScrollUI(Map<Enchantment, Integer> enchants, InventoryClickEvent event) {
        this.gui = Gui.gui()
                .title(Component.text("Omni Black Scroll"))
                .rows(this.getAmountOfRows(enchants.size()))
                .create();
        this.gui.setDefaultClickAction(event1 -> event1.setCancelled(true));
        enchants.forEach((enchantment, level) -> {
            if (level > enchantment.getMax()) return;
            this.gui.addItem(this.getBookItem(enchantment, level, event));
        });
    }

    private int getAmountOfRows(double amountOfEnchants) {
        return (int) Math.ceil(amountOfEnchants / 9);
    }

    private GuiItem getBookItem(Enchantment enchantment, int level, InventoryClickEvent event) {
        return new GuiItem(new BookBuilder(enchantment, level).setSuccessRate(100).setDestroyRate(0).build(), inventoryClickEvent -> {
            inventoryClickEvent.setCancelled(true);
            ItemStack currentItem = event.getCurrentItem();
            EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(currentItem);
            enchantedItemBuilder.removeEnchantment(enchantment);
            event.setCurrentItem(enchantedItemBuilder.build());
            BookBuilder bookBuilder = new BookBuilder(enchantment, level).setSuccessRate(100).setDestroyRate(0);
            Player player = ((Player) event.getWhoClicked());
            player.getInventory().addItem(bookBuilder.build());
            player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2f, 2f);
            player.updateInventory();
            player.closeInventory();
        });
    }
}
