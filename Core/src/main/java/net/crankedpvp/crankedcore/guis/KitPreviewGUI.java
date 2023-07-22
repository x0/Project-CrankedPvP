package net.crankedpvp.crankedcore.guis;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.crankedcore.struct.kits.Kit;
import net.crankedpvp.crankedutils.utils.GuiUtil;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class KitPreviewGUI {
    @Getter
    private final Gui gui;

    public KitPreviewGUI(Player player, Kit kit) {
        this.gui = new Gui(4, "Previewing " + kit.getDisplayName() + " Kit");
        this.gui.setDefaultClickAction(event -> event.setCancelled(true));
        
        for (ItemStack item : kit.getLootList()) {
            this.gui.addItem(new GuiItem(item));
        }
        
        ItemStack backPage = new ItemBuilder(Material.ARROW, "&c<- Go Back", "&7Right-Click&7 to go back.").colorize().build();
        
        gui.setItem(35, new GuiItem(backPage, event -> {
            if(kit.isGkit()) {
                GodlyKitsGUI godlyKitsGUI = new GodlyKitsGUI(player);
                godlyKitsGUI.getGui().open(player);
            } else {
                RankedKitsGUI rankedKitsGUI = new RankedKitsGUI(player);
                rankedKitsGUI.getGui().open(player);
            }
        }));

        gui.setItem(34, GuiUtil.createFillerGuiItem());
        gui.setItem(33, GuiUtil.createFillerGuiItem());
        gui.setItem(32, GuiUtil.createFillerGuiItem());
        gui.setItem(31, GuiUtil.createFillerGuiItem());
        gui.setItem(30, GuiUtil.createFillerGuiItem());
        gui.setItem(29, GuiUtil.createFillerGuiItem());
        gui.setItem(28, GuiUtil.createFillerGuiItem());
        gui.setItem(27, GuiUtil.createFillerGuiItem());
    }
}
