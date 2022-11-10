package net.crankedpvp.underworld.inventories.players;

import dev.triumphteam.gui.components.GuiAction;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.GuiUtil;
import net.crankedpvp.crankedutils.utils.RomanNumeral;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.struct.gear.UnderworldGearManager;
import net.crankedpvp.underworld.struct.player.EnchantsAndLevels;
import net.crankedpvp.underworld.struct.player.UnderworldPlayer;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

import java.util.stream.Collectors;

public class UnderworldGearEnchantsUI {

    @Getter
    private final Gui underworldGearInventory;
    private final UnderworldGearManager underworldGearManager;
    private final UnderworldPlayer underworldPlayer;
    private final GearType gearType;
    private final EnchantsAndLevels enchantsAndLevels;
    private final Player player;

    public UnderworldGearEnchantsUI(UnderworldPlayer underworldPlayer, GearType gearType, EnchantsAndLevels enchantsAndLevels) {
        this.underworldPlayer = underworldPlayer;
        this.player = underworldPlayer.getPlayer();
        this.gearType = gearType;
        this.enchantsAndLevels = enchantsAndLevels;
        this.underworldGearInventory = GuiUtil.setupGui("Underworld " + gearType.getFormatedName() + " Enchants", false);
        this.underworldGearInventory.setDefaultClickAction(event -> event.setCancelled(true));
        this.underworldGearInventory.setItem(6, 5, this.exitItem());

        this.underworldGearManager = UnderworldPlugin.getInstance().getUnderworldGearManager();
        for (Enchantment enchantment : this.underworldGearManager.getEnchantsFromType(gearType)) {
            this.underworldGearInventory.addItem(new GuiItem(this.createBook(enchantment), this.bookAction(enchantment)));
        }
    }

    private GuiItem exitItem() {
        return new GuiItem(new ItemBuilder(Material.BARRIER, "&c&lEXIT").colorize().build(),
                event -> {
                    this.player.closeInventory();
                    UnderworldGearUI underworldGearUI = new UnderworldGearUI(this.player);
                    underworldGearUI.getUnderworldGearInventory().open(this.player);
                    this.player.playSound(this.player.getLocation(), Sound.BAT_TAKEOFF, 2.0F, 2.0F);
                });
    }

    private ItemStack createBook(Enchantment enchantment) {
        EnchantsAndLevels enchantsAndLevels = this.underworldPlayer.getGear().getEnchantsAndLevels(gearType);
        int currentLevel = enchantsAndLevels.hasEnchantment(enchantment) ? enchantsAndLevels.getEnchantmentLevel(enchantment) : 0;

        String priceLine = "&c&lPrice:&7 ";
        String level;

        if (enchantment.getMax() == currentLevel) {
            priceLine = priceLine + " N/A";
            level = "MAX";
        } else {
            priceLine = priceLine + this.underworldGearManager.getPriceForEnchantLevel(enchantment, currentLevel + 1) +  "☯";
            level = RomanNumeral.convertToRoman(this.getLevelForEnchant(enchantment));
        }



        return new ItemBuilder(Material.ENCHANTED_BOOK, enchantment.getTier().getColor() + enchantment.getName() + " &8(&7Level: " + enchantment.getTier().getColor() + level + "&8)",
                "&7Enchantments &eempower &7your armor throughout the &cunderworld&7,",
                "&7upgrade them to help you advance and kill mobs in the underworld.",
                "",
                priceLine,
                "",
                "&c&lDescription"
                )
                .addLore(enchantment.getDescription().stream().map(str -> CC.Gray + str).collect(Collectors.toList()))
                .addLore(
                "",
                "&7Click &nhere&r &7to upgrade your " + this.gearType.getFormatedName() + "'s " + enchantment.getName() + " level."
                ).colorize().build();
    }

    private GuiAction<InventoryClickEvent> bookAction(Enchantment enchantment) {
        return event -> {
            EnchantsAndLevels enchantsAndLevels = this.underworldPlayer.getGear().getEnchantsAndLevels(gearType);
            int currentLevel = enchantsAndLevels.hasEnchantment(enchantment) ? enchantsAndLevels.getEnchantmentLevel(enchantment) : 0;

            if (enchantment.getMax() == currentLevel) {
                event.setCancelled(true);
                this.player.sendMessage(CC.translate("&4&lUnderworld &8➥ &7You have reached the max level for this enchantment"));
                return;
            }

            int price = this.underworldGearManager.getPriceForEnchantLevel(enchantment, currentLevel + 1);

            if (!this.underworldPlayer.hasEnoughEssence(price)) {
                event.setCancelled(true);
                this.player.sendMessage(CC.translate("&4&lUnderworld &8➥ &7You are missing &c" + this.underworldPlayer.getMissingAmountOfEssence(price) + " essence&7 to buy this upgrade."));
                return;
            }

            this.player.sendMessage(CC.translate("&4&lUnderworld &8➥ &7You have successfully bought " + enchantment.getTier().getColor() + enchantment.getName() + " " + RomanNumeral.convertToRoman(currentLevel + 1) + "&7 for your &n" + gearType.getFormatedName() + "&7."));
            this.player.sendMessage(CC.translate("&c&l-" + price + " Essence"));
            enchantsAndLevels.addOrUpdateEnchantment(enchantment,  currentLevel + 1);
            this.underworldPlayer.removeEssence(price);
            this.underworldGearInventory.updateItem(event.getSlot(), this.createBook(enchantment));
            if (this.underworldPlayer.isInUnderworld())
                this.underworldPlayer.giveGear();
        };
    }

    private int getLevelForEnchant(Enchantment enchantment) {
        if (this.enchantsAndLevels.getEnchants().contains(enchantment))
            return this.enchantsAndLevels.getEnchantmentLevel(enchantment);

        return 0;
    }

}
