package net.crankedpvp.lootboxes.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.crankedutils.utils.Arrow;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.LuckpermUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.lootboxes.CrankedLootboxes;
import net.crankedpvp.lootboxes.struct.Lootbox;
import org.bukkit.Bukkit;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.scheduler.BukkitTask;

public class HypeboxAnimationInventory {

    private BukkitTask fastAnimationTask;
    private BukkitTask slowerAnimationTask;
    private BukkitTask slowAnimationTask;

    private int amountOfSpins = 0;

    private ItemStack receivingItem;

    private final ItemStack[] itemStacks = new ItemStack[9];

    private final Player player;


    private final Gui hypeBoxAnimationInventory;

    public Gui getUI() {
        return this.hypeBoxAnimationInventory;
    }

    public HypeboxAnimationInventory(Player player, Lootbox lootbox) {
        this.player = player;
        this.amountOfSpins = 0;
        this.receivingItem = lootbox.pickRandomReward();
        this.hypeBoxAnimationInventory = new Gui(3, CC.translate(lootbox.getDisplayName()));
        this.hypeBoxAnimationInventory.setDefaultClickAction(event -> event.setCancelled(true));
        this.hypeBoxAnimationInventory.getFiller().fill(new GuiItem(createFillerItem()));
        this.hypeBoxAnimationInventory.setItem(1, 5, new GuiItem(this.createWinningFillerItem()));
        this.hypeBoxAnimationInventory.setItem(3, 5, new GuiItem(this.createWinningFillerItem()));
        this.hypeBoxAnimationInventory.setCloseGuiAction(inventoryCloseEvent -> {
            if(this.fastAnimationTask != null) this.fastAnimationTask.cancel();
            if(this.slowerAnimationTask != null) this.slowerAnimationTask.cancel();
            if(this.slowAnimationTask != null) this.slowAnimationTask.cancel();
            player.getInventory().addItem(receivingItem);
            if(lootbox.doesBroadcast())Bukkit.broadcastMessage(CC.translate("&d&lHype Boxes &8" + Arrow.arrow() + " &f" + LuckpermUtils.getDisplayName(player) + " &fhas just opened a " + lootbox.getDisplayName() + "&r &fand received:"));
            if(lootbox.doesBroadcast())Bukkit.broadcastMessage(CC.translate(" &f• &l" + receivingItem.getAmount() + "x &r" + (receivingItem.hasItemMeta() ? receivingItem.getItemMeta().getDisplayName() : receivingItem.getType().name())));

        });

        for(int i = 0; i < 9; i++) {
            ItemStack itemStack = lootbox.pickRandomReward();
            this.itemStacks[i] = itemStack;
            this.hypeBoxAnimationInventory.setItem(2, i+1, new GuiItem(itemStack));
        }

        this.fastAnimationTask = Bukkit.getScheduler().runTaskTimer(CrankedLootboxes.getInstance(), () -> shiftAllItemsToTheLeftOnceAtHighSpeed(lootbox), 3L, 3L);
    }

    public void shiftAllItemsToTheLeftOnceAtHighSpeed(Lootbox lootbox) {
        this.amountOfSpins++;
        ItemStack[] itemStacks = this.itemStacks.clone();
        for(int i = 0; i < 8; i++) {
            this.itemStacks[i] = itemStacks[i+1];
        }
        this.itemStacks[8] = lootbox.pickRandomReward();

        for(int i = 0; i < 9; i++) {
            this.hypeBoxAnimationInventory.updateItem(2, i+1, new GuiItem(this.itemStacks[i]));
        }
        this.player.updateInventory();
        this.player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 1.0f, 2.0f);

        if(this.amountOfSpins == 40) {
            this.amountOfSpins = 0;
            this.fastAnimationTask.cancel();
            this.slowerAnimationTask = Bukkit.getScheduler().runTaskTimer(CrankedLootboxes.getInstance(), () -> shiftAllItemsToTheLeftOnceAtSlowerSpeed(lootbox), 0L, 7L);
        }
    }

    public void shiftAllItemsToTheLeftOnceAtSlowerSpeed(Lootbox lootbox) {
        this.amountOfSpins++;
        ItemStack[] itemStacks = this.itemStacks.clone();
        for(int i = 0; i < 8; i++) {
            this.itemStacks[i] = itemStacks[i+1];
        }
        this.itemStacks[8] = lootbox.pickRandomReward();

        for(int i = 0; i < 9; i++) {
            this.hypeBoxAnimationInventory.updateItem(2, i+1, new GuiItem(this.itemStacks[i]));
        }
        this.player.updateInventory();
        this.player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 1.0f, 2.0f);

        if(this.amountOfSpins == 10) {
            this.amountOfSpins = 0;
            this.slowerAnimationTask.cancel();
            this.slowAnimationTask = Bukkit.getScheduler().runTaskTimer(CrankedLootboxes.getInstance(), () -> shiftAllItemsToTheLeftOnceAtSlowSpeed(lootbox), 0L, 12L);
        }
    }

    public void shiftAllItemsToTheLeftOnceAtSlowSpeed(Lootbox lootbox) {
        this.amountOfSpins++;
        ItemStack[] itemStacks = this.itemStacks.clone();
        for(int i = 0; i < 8; i++) {
            this.itemStacks[i] = itemStacks[i+1];
        }
        this.itemStacks[8] = lootbox.pickRandomReward();

        for(int i = 0; i < 9; i++) {
            this.hypeBoxAnimationInventory.updateItem(2, i+1, new GuiItem(this.itemStacks[i]));
        }
        this.player.updateInventory();
        this.player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 1.0f, 2.0f);

        if(this.amountOfSpins == 5) {
            this.slowAnimationTask.cancel();
            this.receivingItem = this.itemStacks[4];
        }
    }

    private ItemStack createFillerItem() {
        ItemStack item = new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.GRAY.getData());
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(CC.translate(" "));
        item.setItemMeta(meta);
        return item;
    }

    private ItemStack createWinningFillerItem() {
        return new ItemBuilder(Material.STAINED_GLASS_PANE, 1, DyeColor.BLACK.getData()).setName(" ").setGlowing().build();
    }

}
