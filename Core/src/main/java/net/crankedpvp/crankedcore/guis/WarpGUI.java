package net.crankedpvp.crankedcore.guis;

import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class WarpGUI {
    private PaginatedGui warpUI;



    public PaginatedGui getWarpUI() {
        return this.warpUI;
    }





    public WarpGUI(Player player) {


        this.warpUI = new PaginatedGui(1, 9, "Warp GUI");
        warpUI.setDefaultClickAction(event -> {
            event.setCancelled(true);
        });




        ItemStack desert = new ItemBuilder(Material.SAND, CC.translate("&e&lDesert Warp"), CC.translate("&7Click to teleport to this warp")).build();
        ItemStack crates = new ItemBuilder(Material.CHEST, CC.translate("&b&lCrates Warp"), CC.translate("&7Click to teleport to this warp")).build();
        ItemStack nether = new ItemBuilder(Material.NETHERRACK, CC.translate("&4&lNether Warp"), CC.translate("&7Click to teleport to this warp")).build();
        ItemStack flat = new ItemBuilder(Material.RED_SANDSTONE, CC.translate("&6&lFlat World"), CC.translate("&7Click to teleport to this warp")).build();
        ItemStack koth = new ItemBuilder(Material.STICK, CC.translate("&d&lKoth Warp"), CC.translate("&7Click to teleport to this warp")).build();
        ItemStack arcade = new ItemBuilder(Material.DIAMOND_SWORD, CC.translate("&d&lArcade Warp"), CC.translate("&7Click to teleport to this warp")).build();





        warpUI.setItem(1, 1, new GuiItem((desert), event -> player.performCommand("warp desert")));
        warpUI.setItem(1, 2, new GuiItem((crates), event -> player.performCommand("warp crates")));
        warpUI.setItem(1, 3, new GuiItem((flat), event -> player.performCommand("warp flat")));
        warpUI.setItem(1, 4, new GuiItem((koth), event -> player.performCommand("warp koth")));
        warpUI.setItem(1, 5, new GuiItem((nether), event -> player.performCommand("warp nether")));
        warpUI.setItem(1, 6, new GuiItem((arcade), event -> player.performCommand("warp arcade")));




    }


}
