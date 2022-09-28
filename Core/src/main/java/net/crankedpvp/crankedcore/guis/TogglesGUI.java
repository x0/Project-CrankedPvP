package net.crankedpvp.crankedcore.guis;

import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;
import net.crankedpvp.crankedcore.struct.AstroToggle;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

@Getter
public class TogglesGUI {
    private PaginatedGui toggleGUI;

    public TogglesGUI(Player player) {
        toggleGUI = new PaginatedGui(3, 27, "Cranked Toggles");
        toggleGUI.setDefaultClickAction(event -> event.setCancelled(true));
        for (AstroToggle toggle : AstroToggle.values()) {
            boolean toggled = toggle.getToggle(player);
            if (toggled) {
                toggleGUI.addItem(getEnabledItem(player, toggle));
            } else {
                toggleGUI.addItem(getDisabledItem(player, toggle));
            }
        }
    }

    public GuiItem getEnabledItem(Player player, AstroToggle toggle) {
        return new GuiItem(new ItemBuilder(Material.STAINED_GLASS_PANE, 1, DyeColor.LIME.getWoolData(), "&a&l" + toggle.getDisplayName(), "&7" + toggle.getCommand()).colorize().build(), event -> {
            player.chat(toggle.getCommand());
            toggleGUI.updateItem(event.getSlot(), getDisabledItem(player, toggle));
        });
    }


    public GuiItem getDisabledItem(Player player, AstroToggle toggle) {
        return new GuiItem(new ItemBuilder(Material.STAINED_GLASS_PANE, 1, DyeColor.RED.getWoolData(), "&c&l" + toggle.getDisplayName(), "&7" + toggle.getCommand()).colorize().build(), event -> {
            player.chat(toggle.getCommand());
            toggleGUI.updateItem(event.getSlot(), getEnabledItem(player, toggle));
        });
    }
}
