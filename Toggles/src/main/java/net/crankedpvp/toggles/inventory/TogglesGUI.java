package net.crankedpvp.toggles.inventory;

import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.toggles.struct.Toggle;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class TogglesGUI {

    @Getter
    private final PaginatedGui toggleGUI;

    public TogglesGUI(Player player) {
        toggleGUI = new PaginatedGui(3, 27, "Cranked Toggles");
        toggleGUI.setDefaultClickAction(event -> event.setCancelled(true));
        for(int i = 0; i < Toggle.values().length; i++) {
            int finalI = i;
            this.toggleGUI.updateItem(i, new GuiItem(getItem(player, Toggle.values()[i]), event -> {
                player.playSound(player.getLocation(), Sound.CLICK, 2.0F, 2.0F);
                Toggle.values()[finalI].setToggle(player);
                this.toggleGUI.updateItem(finalI, getItem(player, Toggle.values()[finalI]));
            }));
        }
        /*
        for (Toggle toggle : Toggle.values()) {
            this.toggleGUI.addItem(new GuiItem(getItem(player, toggle), event -> {
                player.performCommand(toggle.getCommand());
                this.toggleGUI.updateItem(event.getSlot(), getItem(player, toggle));
            }));
        }

         */

    }

    public ItemStack getItem(Player player, Toggle toggle) {
        boolean toggled = toggle.getToggle(player);
        ItemBuilder itemBuilder = new ItemBuilder(Material.STAINED_GLASS_PANE, 1, toggled ? DyeColor.LIME.getWoolData() : DyeColor.RED.getWoolData());
        itemBuilder.setName(toggled ? ("&a&l" + toggle.getDisplayName() + " &7(" + toggle.getCommand() + ")")
                : ("&c&l" + toggle.getDisplayName() + " &7(" + toggle.getCommand() + ")"));
        itemBuilder.addLore("");
        itemBuilder.addLore("&7Click &nhere&r &7to toggle");
        return itemBuilder.colorize().build();
    }
}