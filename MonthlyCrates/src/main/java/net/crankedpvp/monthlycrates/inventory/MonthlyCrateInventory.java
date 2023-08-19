package net.crankedpvp.monthlycrates.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.monthlycrates.MonthlyCratesPlugin;
import net.crankedpvp.monthlycrates.struct.LootType;
import net.crankedpvp.monthlycrates.struct.MonthlyCrate;
import net.crankedpvp.monthlycrates.utils.Utils;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class MonthlyCrateInventory {

    private final int amountOfRewards;

    @Getter
    private boolean active = true;

    private final MonthlyCratesPlugin plugin = MonthlyCratesPlugin.getInstance();

    private final Gui adminInventory;

    public Gui getUI() {
        return this.adminInventory;
    }

    @Getter
    private final Map<Integer, Integer> taskBySlot = new HashMap<>();

    private int spinningItems = 0;
    private int spunItems = 0;

    private boolean openedMystery = false;

    private final ItemStack[] preDefinedRewards;
    private final ItemStack preDefinedBonusReward;

    public MonthlyCrateInventory(Player player, MonthlyCrate monthlyCrate) {
        this.amountOfRewards = monthlyCrate.getAmountOfRewards();
        this.preDefinedRewards = new ItemStack[monthlyCrate.getAmountOfRewards()];
        for(int i = 0; i < this.amountOfRewards; i++)
            this.preDefinedRewards[i] = (monthlyCrate.getRandomItemWithBlacklist(Collections.singletonList(LootType.BONUS)));
        this.preDefinedBonusReward = monthlyCrate.getRandomItemWithWhitelist(Collections.singletonList(LootType.BONUS));
        this.adminInventory = new Gui(6, "Monthly Crate: " + monthlyCrate.getId());
        this.adminInventory.setDefaultClickAction(event -> event.setCancelled(true));

        this.adminInventory.setCloseGuiAction(inventoryCloseEvent -> {
            if(inventoryCloseEvent.getPlayer() != player) return;
            this.active = false;
            player.getInventory().addItem(preDefinedBonusReward);
            Arrays.stream(preDefinedRewards).forEach(reward -> player.getInventory().addItem(reward));

            for(HumanEntity viewer : this.adminInventory.getInventory().getViewers()) {
                this.adminInventory.close(viewer);
            }
        });
        this.adminInventory.getFiller().fillBorder(new GuiItem(createFillerItem()));
        this.adminInventory.getFiller().fillBetweenPoints(5, 1, 5, 9, new GuiItem(createFillerItem()));
        this.adminInventory.getFiller().fill(new GuiItem(createMysteryItem(), event -> {
            if(event.getWhoClicked() != player) return;
            if(spinningItems >= this.amountOfRewards) return;
            updateItemTask(event.getSlot(), monthlyCrate, spinningItems, player);
            spinningItems++;
        }));

        for(int i = 48; i < 51; i++) {
            this.adminInventory.updateItem(i, new GuiItem(createBlockedItem()));
        }
    }

    private void allowOpeningOfBonusItems(MonthlyCrate monthlyCrate, Player player) {
        for(int i = 48; i < 51; i++) {
            int finalI = i;
            this.adminInventory.updateItem(i, new GuiItem(createMysteryBonusItem(), event -> {
                if(event.getWhoClicked() != player) return;
                if(!openedMystery) {
                    this.adminInventory.updateItem(finalI, new GuiItem(this.preDefinedBonusReward));
                    player.playSound(player.getLocation(), Sound.FIREWORK_LARGE_BLAST, 2.0F, 2.0F);
                    plugin.getServer().getScheduler().runTaskLater(plugin, () -> {
                        for(int j = 48; j < 51; j++) {
                            if(j != finalI)
                                this.adminInventory.updateItem(j, new GuiItem(monthlyCrate.getRandomItemWithWhitelist(Collections.singletonList(LootType.BONUS))));
                        }
                    }, 20L);
                    plugin.getServer().getScheduler().runTaskLater(plugin, () -> {
                        player.playSound(player.getLocation(), Sound.CHEST_CLOSE, 2.0F, 2.0F);
                        player.closeInventory();
                    }, 40L);
                }
                openedMystery = true;
                this.active = false;
            }));
        }
    }

    private ItemStack createMysteryBonusItem() {
        ItemStack item = new ItemStack(Material.ENDER_CHEST);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(Utils.fixColor("&d&l???"));
        item.setItemMeta(meta);
        return item;
    }

    private void updateItemTask(int slot, MonthlyCrate monthlyCrate, int index, Player player) {
        AtomicInteger counter = new AtomicInteger();
        this.taskBySlot.put(slot, plugin.getServer().getScheduler().scheduleAsyncRepeatingTask(plugin, () -> {
            if(!player.getOpenInventory().getTopInventory().getTitle().contains("Monthly Crate")) plugin.getServer().getScheduler().cancelTask(this.taskBySlot.get(slot));;
            player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 1.0F, 1.0F);
            this.adminInventory.updateItem(slot, new GuiItem(monthlyCrate.getRandomItemWithBlacklist(Collections.singletonList(LootType.BONUS))));
            counter.getAndIncrement();
            if(counter.get() == 35) {
                plugin.getServer().getScheduler().cancelTask(this.taskBySlot.get(slot));
                this.plugin.getServer().getScheduler().runTaskLater(plugin, () -> this.adminInventory.updateItem(slot, new GuiItem(this.preDefinedRewards[index])), 5L);
                spunItems++;
                if(spunItems == this.amountOfRewards) {
                    player.playSound(player.getLocation(), Sound.FIREWORK_LAUNCH, 2.0F, 2.0F);
                    this.plugin.getServer().getScheduler().runTaskLater(plugin, () -> {
                        allowOpeningOfBonusItems(monthlyCrate, player);
                        player.playSound(player.getLocation(), Sound.CLICK, 1.0F, 1.0F);
                    }, 20L);
                }
            }
        }, 0L, 3L));
    }

    private ItemStack createBlockedItem() {
        ItemStack item = new ItemStack(Material.BARRIER);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(Utils.fixColor("&c&lWAIT"));
        meta.setLore(Collections.singletonList(Utils.fixColor("&7Open " + (this.amountOfRewards-spinningItems) + " mystery items first")));
        item.setItemMeta(meta);
        return item;
    }

    private ItemStack createMysteryItem() {
        ItemStack item = new ItemStack(Material.ENDER_CHEST);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(Utils.fixColor("&f&l???"));
        item.setItemMeta(meta);
        return item;
    }

    private ItemStack createFillerItem() {
        ItemStack item = new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.GRAY.getData());
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(Utils.fixColor("&cCranked&fPvP"));
        item.setItemMeta(meta);
        return item;
    }
}
