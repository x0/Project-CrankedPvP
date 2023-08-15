package com.drtshock.playervaults.guis;

import com.drtshock.playervaults.data.PlayerVaultItem;
import com.drtshock.playervaults.data.PlayerVaultsPlayer;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.util.List;

public class ChangeMaterialInventory {

    private final static Material[] materials = new Material[]{
            Material.DIAMOND_SWORD, Material.DIAMOND_AXE, Material.DIAMOND_BOOTS, Material.DIAMOND_LEGGINGS, Material.DIAMOND_CHESTPLATE, Material.DIAMOND_HELMET,
            Material.GOLD_SWORD, Material.GOLD_AXE, Material.GOLD_BOOTS, Material.GOLD_LEGGINGS, Material.GOLD_CHESTPLATE, Material.GOLD_HELMET,
            Material.DIAMOND, Material.EMERALD, Material.GOLD_INGOT, Material.IRON_INGOT, Material.REDSTONE, Material.GOLDEN_APPLE, Material.COOKED_BEEF,
            Material.SKULL_ITEM, Material.FISHING_ROD, Material.ENDER_PEARL
    };

    private List<ItemStack> itemStackList;

    private final Gui selectPVInventory;

    public Gui getSelectPVInventory() {
        return this.selectPVInventory;
    }

    public ChangeMaterialInventory(Integer vault, PlayerVaultsPlayer playerVaultsPlayer) {
        this.selectPVInventory = new Gui(6, "PV Material Selector");
        this.selectPVInventory.setDefaultClickAction((event) -> event.setCancelled(true));

        for(Material material : materials) {
            this.selectPVInventory.addItem(new GuiItem(new ItemStack(material), event -> {
                event.getWhoClicked().closeInventory();
                SelectPlayerVaultInventory selectPlayerVaultInventory = new SelectPlayerVaultInventory(playerVaultsPlayer);
                selectPlayerVaultInventory.getSelectPVInventory().open(event.getWhoClicked());
                playerVaultsPlayer.getPlayerVaultItemMap().put(vault, new PlayerVaultItem(event.getCurrentItem().getType()));
            }));
        }

    }
}
