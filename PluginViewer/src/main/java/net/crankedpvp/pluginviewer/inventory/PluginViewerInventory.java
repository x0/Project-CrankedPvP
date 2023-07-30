package net.crankedpvp.pluginviewer.inventory;

import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import net.crankedpvp.crankedutils.utils.GuiUtil;
import net.crankedpvp.crankedutils.utils.SortUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.pluginviewer.PluginViewerPlugin;
import org.bukkit.Material;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginDescriptionFile;

import java.util.*;

public class PluginViewerInventory {

    private final PaginatedGui pluginViewerInventory;

    public PaginatedGui getUI() {
        return this.pluginViewerInventory;
    }

    public PluginViewerInventory(PluginViewerPlugin mainClass) {
        this.pluginViewerInventory = GuiUtil.setupGui(new PaginatedGui(6, 28, "Plugins"));
        this.pluginViewerInventory.setDefaultClickAction(event -> event.setCancelled(true));

        List<Plugin> plugins = Arrays.asList(mainClass.getServer().getPluginManager().getPlugins());
        plugins.sort(Comparator.comparing(Plugin::getName));
        for(Plugin plugin : plugins) {
            boolean enabled = plugin.isEnabled();
            Material material = enabled? Material.SLIME_BALL : Material.FIREBALL;
            String name = enabled ? "&a&l" + plugin.getName() : "&c&l" + plugin.getName();
            ItemBuilder itemBuilder = new ItemBuilder(material, name);
            PluginDescriptionFile pluginDescriptionFile = plugin.getDescription();
            if(!pluginDescriptionFile.getAuthors().isEmpty()) itemBuilder.addLoreLine(enabled ? "&aAuthor(s): &f" + getStringFromList(pluginDescriptionFile.getAuthors()) : "&cAuthor(s): &f" + getStringFromList(pluginDescriptionFile.getAuthors()));
            if(pluginDescriptionFile.getVersion() != null) itemBuilder.addLoreLine(enabled ? "&aVersion: &f" + pluginDescriptionFile.getVersion() : "&cVersion: &f" + pluginDescriptionFile.getVersion());
            if(pluginDescriptionFile.getWebsite() != null) itemBuilder.addLoreLine(enabled ? "&aWebsite: &f" + pluginDescriptionFile.getWebsite() : "&cWebsite: &f" + pluginDescriptionFile.getWebsite());
            if(pluginDescriptionFile.getDescription() != null) itemBuilder.addLoreLine(enabled ? "&aDescription: &f" + pluginDescriptionFile.getDescription() : "&cDescription: &f" + pluginDescriptionFile.getDescription());

            this.pluginViewerInventory.addItem(new GuiItem(itemBuilder.colorize().build()));
        }
    }


    private String getStringFromList(List<String> list) {
        StringBuilder stringBuilder = new StringBuilder();
        for(String s : list) {
            stringBuilder.append(s).append(" ");
        }
        return stringBuilder.toString();
    }
}
