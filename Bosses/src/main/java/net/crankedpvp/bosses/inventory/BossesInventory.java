package net.crankedpvp.bosses.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.bosses.BossPlugin;
import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Collection;
import java.util.stream.Collectors;

public class BossesInventory {
    private final Gui bossesInventory;

    public Gui getUI() {
        return this.bossesInventory;
    }

    Collection<Boss> bosses = BossPlugin.getInstance().getBossRegister().getRegisteredBosses().values();

    public BossesInventory(Player player) {
        this.bossesInventory = new Gui(6, "Cranked Bosses");
        this.bossesInventory.setDefaultClickAction(event -> event.setCancelled(true));
        this.bossesInventory.getFiller().fillBorder(new GuiItem(createFillerItem()));
        this.bossesInventory.updateItem(6, 5, new GuiItem(createExitItem(), event -> player.closeInventory()));
        this.bossesInventory.updateItem(1, 5, new GuiItem(createInformationItem()));


        for(Boss boss : bosses.stream().filter(boss -> !boss.getName().contains("Demon")).collect(Collectors.toList())) {
            this.bossesInventory.addItem(new GuiItem(boss.getSpawnEgg(), event -> {
                if(player.hasPermission("cranked.admin")) player.getInventory().addItem(boss.getSpawnEgg());
            }));
        }
    }

    private ItemStack createExitItem() {
        ItemStack item = new ItemStack(Material.BED);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(CC.translate("&cExit Bosses menu"));
        item.setItemMeta(meta);
        return item;
    }

    private ItemStack createInformationItem() {
        return new ItemBuilder(Material.BOOK, "&a&lCranked Bosses",
                "&7Bosses are tough AI mobs that",
                "&7can be fought by players to",
                "&7obtain high-tier loot.",
                "",
                "&7Bosses can spawn in naturally",
                "&7however you can also spawn them",
                "&7in using boss spawn eggs as shown",
                "&7in this inventory.")
                .colorize().build();
    }

    private ItemStack createFillerItem() {
        ItemStack item = new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.GRAY.getData());
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(CC.translate("&cCranked&fPvP"));
        item.setItemMeta(meta);
        return item;
    }
}
