package net.crankedpvp.slotbot.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.slotbot.SlotBotAPI;
import net.crankedpvp.slotbot.SlotBotPlugin;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class SlotBotInventory {

    private Player player = null;
    private boolean isSpinning = false;
    private int insertedTickets = 0;
    private final List<ItemStack> rewards = new ArrayList<>();
    private final Map<Integer, Integer> taskBySlot = new HashMap<>();

    @Getter
    private final Gui slotBotInventory;

    public SlotBotInventory(Player player) {
        this.player = player;
        this.slotBotInventory = new Gui(3, "Slot Bot");
        this.slotBotInventory.setDefaultClickAction(event -> event.setCancelled(true));

        handleInventoryClosure();
        setupPlayerInteractEvent();
        setupHowToPlayItem();
        setupLootTableItem();
        updateSpinItem();
        setupGlassSlots();
    }


    private void putSlotBotInMenu() {
        ItemStack itemStack = SlotBotAPI.getSlotBotTicket();
        int index = (3 + this.insertedTickets);
        this.slotBotInventory.updateItem(1, index, new GuiItem(getAvailableRollGlass()));
        this.slotBotInventory.updateItem(3, index, new GuiItem(getAvailableRollGlass()));
        this.slotBotInventory.updateItem(2, index, new GuiItem(itemStack, event -> {
            this.slotBotInventory.updateItem(2, index, new GuiItem(getRewardSlot()));
            this.slotBotInventory.updateItem(1, index, new GuiItem(getFillingGlass()));
            this.slotBotInventory.updateItem(3, index, new GuiItem(getFillingGlass()));
            this.insertedTickets--;
            this.player.getInventory().addItem(itemStack);
            this.updateSpinItem();
        }));
    }

    private void updateSpinItem() {
        ItemStack spinItem = getSpinItem();
        this.slotBotInventory.updateItem(2, 9, new GuiItem(spinItem, event -> {
            if(this.isSpinning) {
                event.setCancelled(true);
                this.player.sendMessage(CC.translate("&cYou are already rolling these tickets"));
                this.player.playSound(this.player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
                return;
            }

            if(this.insertedTickets == 0) {
                event.setCancelled(true);
                this.player.sendMessage(CC.translate("&cYou have no tickets inserted"));
                this.player.playSound(this.player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
                return;
            }

            this.isSpinning = true;
            setupLootToGet();
            updateSpinItem();
            for(int i = 0; i < this.insertedTickets; i++) {
                updateItemTask(12 + i, i, this.player);
            }
        }));
    }

    private void setupLootToGet() {
        for(int i = 0; i < this.insertedTickets; i++) {
            this.rewards.add(SlotBotAPI.getRandomItem());
        }
    }

    private void updateItemTask(int slot, int index, Player player) {
        SlotBotPlugin plugin = SlotBotPlugin.getInstance();
        AtomicInteger counter = new AtomicInteger();
        this.taskBySlot.put(slot, player.getServer().getScheduler().scheduleAsyncRepeatingTask(plugin, () -> {
            if(!player.getOpenInventory().getTopInventory().getTitle().contains("Slot Bot")) plugin.getServer().getScheduler().cancelTask(this.taskBySlot.get(slot));;
            player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 1.0F, 1.0F);
            this.slotBotInventory.updateItem(slot, new GuiItem(SlotBotAPI.getRandomItem()));
            counter.getAndIncrement();
            if(counter.get() == 15) {
                plugin.getServer().getScheduler().cancelTask(this.taskBySlot.get(slot));
                plugin.getServer().getScheduler().runTaskLater(plugin, () -> {
                    this.slotBotInventory.updateItem(slot, new GuiItem(this.rewards.get(index)));
                    this.player.getInventory().addItem(this.rewards.get(index));
                }, 5L);
                this.isSpinning = false;
                this.insertedTickets--;
                if(insertedTickets == 0) plugin.getServer().getScheduler().runTaskLater(plugin, () -> {
                    setupGlassSlots();
                    updateSpinItem();
                }, 40L);
            }
        }, 0L, 4L));
    }

    private ItemStack getSpinItem() {
        Material material = this.insertedTickets == 0 ? Material.MAGMA_CREAM : Material.SLIME_BALL;
        String name = this.insertedTickets == 0 ? "&c&lSpin (&7Missing Ticket&c&l)" : "&a&lSpin (&7" + this.insertedTickets + " Tickets&a&l)";
        List<String> lore = this.insertedTickets == 0 ? Arrays.asList(
                        "&7You must insert at least",
                        "&7one ticket before you can",
                        "&7roll the slot bot machine") : Collections.singletonList("&7Click to spin the bot");
        ItemBuilder itemBuilder = new ItemBuilder(material, name, lore).colorize();
        return itemBuilder.colorize().build();
    }

    private void setupPlayerInteractEvent() {
        this.slotBotInventory.setPlayerInventoryAction(event -> {
            ItemStack clickedItem = event.getCurrentItem();
            if(!SlotBotAPI.isSlotBot(clickedItem)) return;
            if(this.insertedTickets == 3) return;
            this.insertedTickets++;
            final int amount = clickedItem.getAmount();
            if (amount <= 1) {
                event.setCurrentItem(null);
            } else {
                clickedItem.setAmount(amount - 1);
                event.setCurrentItem(clickedItem);
            }
            putSlotBotInMenu();
            this.updateSpinItem();
            this.player.updateInventory();
        });
    }











    private void setupLootTableItem() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.BEACON, "&b&lLoot Table",
                "&7Click to view all of the possible",
                "&7loot inside of the slot bot machine"
        );
        this.slotBotInventory.setItem(1, 1, new GuiItem(itemBuilder.colorize().build(), event -> {
            this.player.closeInventory();
            LootPreviewInventory lootPreviewInventory = new LootPreviewInventory(this.player);
            lootPreviewInventory.getUI().open(this.player);
        }));
    }

    private void handleInventoryClosure() {
        this.slotBotInventory.setCloseGuiAction(inventoryCloseEvent -> {
            if(this.isSpinning) {
                this.rewards.forEach(itemStack -> this.player.getInventory().addItem(itemStack));
                this.taskBySlot.forEach((slot, task) -> SlotBotPlugin.getInstance().getServer().getScheduler().cancelTask(task));
                this.taskBySlot.clear();
                return;
            }

            this.player.getInventory().addItem(SlotBotAPI.getSlotBotTicket(insertedTickets));
            this.player.sendMessage(CC.translate("&aYour slot bots were returned to your inventory"));
        });
    }

    private void setupHowToPlayItem() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.BOOK, "&b&lHow to Play",
                "&e&l1. &7Insert up to 3 slot bot tickets",
                "&7into the machine from your inventory",
                "",
                "&e&l2. &7Click \"Spin\" (on the right) to roll.",
                "&7the bot or, click \"Return\" (on the left)",
                "&7to withdraw all inserted tickets",
                "",
                "&e&l3. &7Watch as the bot spins items.",
                "&7The item which lands on the reward slot",
                "&7when the bot finishes spinning, is the item",
                "&7that you'll receive.",
                "",
                "&e&lTIP: &7Exiting the machine early will",
                "&7give you the rewards you would of won if",
                "&7you had stayed in the machine while spinning.",
                "&7If the machine is not spinning when you exit,",
                "&7your tickets will be refunded and no items will",
                "&7be given."
        );

        this.slotBotInventory.setItem(3, 1, new GuiItem(itemBuilder.colorize().build()));
    }

    private ItemStack getRewardSlot() {
        return new ItemBuilder(Material.STAINED_GLASS_PANE, 1, DyeColor.LIME.getData(), "&a&lReward Slot",
                "&7The item which lands on this slot",
                "&7will be the item that you receive").colorize().build();
    }

    private ItemStack getFillingGlass() {
        ItemStack item = new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.GRAY.getData());
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName("");
        item.setItemMeta(meta);
        return item;
    }

    private ItemStack getAvailableRollGlass() {
        ItemStack item = new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.WHITE.getData());
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(" ");
        item.setItemMeta(meta);
        return item;
    }

    private void setupGlassSlots() {
        this.slotBotInventory.updateItem(2, 4, new GuiItem(getRewardSlot()));
        this.slotBotInventory.updateItem(2, 5, new GuiItem(getRewardSlot()));
        this.slotBotInventory.updateItem(2, 6, new GuiItem(getRewardSlot()));

        this.slotBotInventory.updateItem(1, 4, new GuiItem(getFillingGlass()));
        this.slotBotInventory.updateItem(1, 5, new GuiItem(getFillingGlass()));
        this.slotBotInventory.updateItem(1, 6, new GuiItem(getFillingGlass()));

        this.slotBotInventory.updateItem(3, 4, new GuiItem(getFillingGlass()));
        this.slotBotInventory.updateItem(3, 5, new GuiItem(getFillingGlass()));
        this.slotBotInventory.updateItem(3, 6, new GuiItem(getFillingGlass()));
    }
}
