package com.drtshock.playervaults.guis;

import com.drtshock.playervaults.data.PlayerVaultsPlayer;
import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import net.crankedpvp.crankedutils.utils.LuckpermUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;
import java.util.Map;

public class SelectPlayerVaultInventory {

    private final static Map<String, Integer> ranksAndPvs = new HashMap<String, Integer>() {{
        put("default", 3);
        put("explorer", 6);
        put("corrupt", 9);
        put("medusa", 12);
        put("dracula", 16);
        put("satan", 30);
        put("media", 30);
    }};

    private final PaginatedGui selectPVInventory;

    public PaginatedGui getSelectPVInventory() {
        return this.selectPVInventory;
    }

    public SelectPlayerVaultInventory(PlayerVaultsPlayer playerVaultsObject) {
        this.selectPVInventory = new PaginatedGui(6, 54, playerVaultsObject.getName() + "'s Player Vaults");
        this.selectPVInventory.setDefaultClickAction((event) -> event.setCancelled(true));


        if(Bukkit.getPlayer(playerVaultsObject.getPlayerUUID()) == null) return;
        Player player = Bukkit.getPlayer(playerVaultsObject.getPlayerUUID());

        int amountOfPvs = 0;
        for(String s : ranksAndPvs.keySet()) {
            if(LuckpermUtils.hasHigherRank(player, s)) amountOfPvs = ranksAndPvs.get(s);
        }

        for(int i = 1; i <= amountOfPvs; i++) {
            Material material = playerVaultsObject.getPlayerVaultItemMap().containsKey(i) ? playerVaultsObject.getPlayerVaultItemMap().get(i).getMaterial() : Material.EMERALD;
            ItemBuilder itemBuilder = new ItemBuilder(material, "&c&l/pv " + i,
                    "&cLeft Click: &fOpen vault",
                    "&cRight Click: &fRename vault",
                    "&cMiddle Click: &fChange vault material");
            ItemStack itemStack = itemBuilder.colorize().build();
            int finalI = i;
            this.selectPVInventory.addItem(new GuiItem(itemStack, event -> {
                if(event.getClick().equals(ClickType.LEFT)) {
                    player.performCommand("pv " + finalI);
                    return;
                }
                if(event.getClick().equals(ClickType.MIDDLE)) {
                    ChangeMaterialInventory changeMaterialInventory = new ChangeMaterialInventory(finalI, playerVaultsObject);
                    changeMaterialInventory.getSelectPVInventory().open(player);
                }
            }));
        }
    }
}
