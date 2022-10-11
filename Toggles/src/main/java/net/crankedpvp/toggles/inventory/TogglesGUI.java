package net.crankedpvp.toggles.inventory;

import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.toggles.struct.Toggle;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class TogglesGUI {

    @Getter
    private final PaginatedGui toggleGUI;

    public TogglesGUI(Player player) {
        toggleGUI = new PaginatedGui(3, 27, "Cranked Toggles");
        toggleGUI.setDefaultClickAction(event -> event.setCancelled(true));
        for (Toggle toggle : Toggle.values()) {
            this.toggleGUI.addItem(new GuiItem(getItem(player, toggle), event -> {
                player.performCommand(toggle.getCommand());
            }));
        }
    }

    public ItemStack getItem(Player player, Toggle toggle) {
        boolean toggled = toggle.getToggle(player);
        ItemBuilder itemBuilder = new ItemBuilder(Material.STAINED_GLASS_PANE, 1, toggled ? DyeColor.LIME.getWoolData() : DyeColor.RED.getWoolData());
        itemBuilder.setName(toggled ? ("&c&l" + toggle.getDisplayName() + " &7(" + toggle.getCommand() + ")")
                : ("&a&l" + toggle.getDisplayName() + " &7(" + toggle.getCommand() + ")"));
        return itemBuilder.colorize().build();
    }
}