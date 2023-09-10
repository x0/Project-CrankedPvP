package net.crankedpvp.lootboxes.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.crankedutils.utils.Arrow;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.LuckpermUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.SkullUtils;
import net.crankedpvp.lootboxes.struct.Lootbox;
import org.bukkit.Bukkit;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class LuckyBlockAnimationInventory {

    private boolean hasOpened;

    private final Gui luckyBlockInventory;

    public Gui getUI() {
        return this.luckyBlockInventory;
    }

    public LuckyBlockAnimationInventory(Player player, Lootbox lootbox) {
        this.luckyBlockInventory = new Gui(3, "Choose One...");
        this.luckyBlockInventory.setDefaultClickAction(event -> event.setCancelled(true));
        this.luckyBlockInventory.getFiller().fill(new GuiItem(createFillerItem()));
        this.luckyBlockInventory.setCloseGuiAction(inventoryCloseEvent -> {
            if(!this.hasOpened) {
                ItemStack itemStack = lootbox.pickRandomReward();
                player.getInventory().addItem(itemStack);
                if(lootbox.doesBroadcast())Bukkit.broadcastMessage(CC.translate("&d&lLucky Blocks &8" + Arrow.arrow() + LuckpermUtils.getDisplayName(player) + " &fhas just opened a " + lootbox.getDisplayName() + "&r &fand received:"));
                if(lootbox.doesBroadcast())Bukkit.broadcastMessage(CC.translate(" &f• &l" + itemStack.getAmount() + "x &r" + (itemStack.hasItemMeta() ? itemStack.getItemMeta().getDisplayName() : itemStack.getType().name())));
            }
        });

        ItemStack one = lootbox.pickRandomReward();
        ItemStack two = lootbox.pickRandomReward();
        ItemStack three = lootbox.pickRandomReward();

        this.luckyBlockInventory.updateItem(2, 3, new GuiItem(getLuckyBlock(lootbox.getSkullValue()), event -> {
            this.setItems(one, two, three);
            player.getInventory().addItem(one);
            if(lootbox.doesBroadcast())Bukkit.broadcastMessage(CC.translate("&d&lLucky Blocks &8" + Arrow.arrow() + " &f" + LuckpermUtils.getDisplayName(player) + " &fhas just opened a " + lootbox.getDisplayName() + "&r &fand received:"));
            if(lootbox.doesBroadcast())Bukkit.broadcastMessage(CC.translate(" &f• &l" + one.getAmount() + "x &r" + (one.hasItemMeta() ? one.getItemMeta().getDisplayName() : one.getType().name())));
        }));

        this.luckyBlockInventory.updateItem(2, 5, new GuiItem(getLuckyBlock(lootbox.getSkullValue()), event -> {
            this.setItems(one, two, three);
            player.getInventory().addItem(two);
            if(lootbox.doesBroadcast())Bukkit.broadcastMessage(CC.translate("&d&lLucky Blocks &8" + Arrow.arrow() + " &f" + LuckpermUtils.getDisplayName(player) + " &fhas just opened a " + lootbox.getDisplayName() + "&r &fand received:"));
            if(lootbox.doesBroadcast())Bukkit.broadcastMessage(CC.translate(" &f• &l" + two.getAmount() + "x &r" + (two.hasItemMeta() ? two.getItemMeta().getDisplayName() : two.getType().name())));
        }));

        this.luckyBlockInventory.updateItem(2, 7, new GuiItem(getLuckyBlock(lootbox.getSkullValue()), event -> {
            this.setItems(one, two, three);
            player.getInventory().addItem(three);
            if(lootbox.doesBroadcast())Bukkit.broadcastMessage(CC.translate("&d&lLucky Blocks &8" + Arrow.arrow() + " &f" + LuckpermUtils.getDisplayName(player) + " &fhas just opened a " + lootbox.getDisplayName() + "&r &fand received:"));
            if(lootbox.doesBroadcast())Bukkit.broadcastMessage(CC.translate(" &f• &l" + three.getAmount() + "x &r" + (three.hasItemMeta() ? three.getItemMeta().getDisplayName() : three.getType().name())));
        }));
    }

    private void setItems(ItemStack one, ItemStack two, ItemStack three) {
        this.hasOpened = true;
        this.luckyBlockInventory.updateItem(2, 3, new GuiItem(one));
        this.luckyBlockInventory.updateItem(2, 5, new GuiItem(two));
        this.luckyBlockInventory.updateItem(2, 7, new GuiItem(three));
    }

    private ItemStack getLuckyBlock(String skullURL) {
        ItemBuilder itemBuilder = new ItemBuilder(SkullUtils.getSkullFromSkin(skullURL));
        itemBuilder.setName("&c&l???");
        itemBuilder.setLore("&7Click here to receive a",
                "&7random lucky block reward");
        return itemBuilder.colorize().build();
    }

    private ItemStack createFillerItem() {
        ItemStack item = new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.GRAY.getData());
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(CC.translate(""));
        item.setItemMeta(meta);
        return item;
    }

}
