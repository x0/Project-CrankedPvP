package net.crankedpvp.arcade.guis;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.arcade.ArcadeAPI;
import net.crankedpvp.arcade.ArcadePlugin;
import net.crankedpvp.crankedarmor.CrankedArmorAPI;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;
import java.util.Map;

@Getter
public class ArcadeGUI {
    private Gui arcadeGui;
    private DyeColor color = DyeColor.WHITE;

    public ArcadeGUI() {
        this.arcadeGui = new Gui(1, "Cranked Arcade");
        this.arcadeGui.setDefaultClickAction(event -> event.setCancelled(true));

        this.arcadeGui.setItem(4, new GuiItem(getArcadeItem(color), event -> {
            event.getWhoClicked().closeInventory();

            ((Player) event.getWhoClicked()).chat("/warp arcade");
        }));
        Bukkit.getScheduler().scheduleSyncRepeatingTask(ArcadePlugin.getInstance(), () -> {
            color = DyeColor.values()[(color.ordinal() + 1) % DyeColor.values().length];

            this.arcadeGui.updateItem(4, new GuiItem(getArcadeItem(color), event -> {
                event.getWhoClicked().closeInventory();
                ((Player) event.getWhoClicked()).chat("/warp arcade");

            }));
        }, 0L, 10L);
    }


    public ItemStack getArcadeItem(DyeColor color) {
        Map<ArmorSet, Integer> setsMap = new HashMap<>();
        ItemBuilder itemBuilder = new ItemBuilder(
                Material.STAINED_CLAY, 1, color.getWoolData())
                .setName("&d&lArcade Warp")
                .addLoreLine("&7This area is a warp meant")
                .addLoreLine("&7only for the warriors who hold")
                .addLoreLine("&7the greatest sets of armor on")
                .addLoreLine("&7the realm. You must have an armor")
                .addLoreLine("&7set equipped to join this warp.")
                .addLoreLine("")
                .addLoreLine("&dCurrent Info:")
                .addLoreLine("&fPlayers: &7" + Bukkit.getWorld(ArcadeAPI.WORLD_NAME).getPlayers().size())
                .addLoreLine("")
                .addLoreLine("&dSets:");

        for (Player player : Bukkit.getWorld(ArcadeAPI.WORLD_NAME).getPlayers()) {
            ArmorSet armorSet = CrankedArmorAPI.getCurrentArmorSet(player);
            if (armorSet == null) continue;
            if (setsMap.containsKey(armorSet)) {
                setsMap.put(armorSet, setsMap.get(armorSet) + 1);
            } else {
                setsMap.put(armorSet, 1);
            }
        }

        for (Map.Entry<ArmorSet, Integer> sets : setsMap.entrySet()) {
            ArmorSet set = sets.getKey();
            int amount = sets.getValue();
            itemBuilder.addLoreLine("&8 ● " + set.getDisplayName() + ": &7" + amount);
        }
        itemBuilder.addLoreLine("");
        itemBuilder.addLoreLine("&7Click to teleport to the arcade.");
        itemBuilder.colorize();
        return itemBuilder.build();
    }
}
