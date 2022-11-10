package net.crankedpvp.underworld.inventories.players;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.GuiUtil;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.crankedpvp.crankedutils.utils.RomanNumeral;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.SkullUtils;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.struct.items.HealingGemBuilder;
import net.crankedpvp.underworld.struct.player.EnchantsAndLevels;
import net.crankedpvp.underworld.struct.player.UnderworldPlayer;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

public class UnderworldGearUI {

    @Getter
    private final Gui underworldGearInventory;
    private final Player player;
    private final UnderworldPlayer underworldPlayer;

    public UnderworldGearUI(Player player) {
        this.player = player;
        this.underworldPlayer = UnderworldPlugin.getInstance().getUnderworldPlayerManager().getOrCreate(player);
        this.underworldGearInventory = GuiUtil.setupGui("Underworld Gear", false);
        this.underworldGearInventory.setDefaultClickAction(event -> event.setCancelled(true));

        this.underworldGearInventory.setItem(3, 3, this.createBook(GearType.HELMET, Material.LEATHER_HELMET));
        this.underworldGearInventory.setItem(3, 4, this.createBook(GearType.CHESTPLATE, Material.LEATHER_CHESTPLATE));
        this.underworldGearInventory.setItem(3, 5, this.createBook(GearType.LEGGINGS, Material.LEATHER_LEGGINGS));
        this.underworldGearInventory.setItem(3, 6, this.createBook(GearType.BOOTS, Material.LEATHER_BOOTS));
        this.underworldGearInventory.setItem(3, 7, this.createBook(GearType.SWORD, Material.GOLD_SWORD));

        this.underworldGearInventory.setItem(4, 5, this.createGem());

        this.underworldGearInventory.setItem(6, 5, createUserInfoItem(underworldPlayer));
    }

    public GuiItem createBook(GearType gearType, Material material) {
       return new GuiItem(new ItemBuilder(material,  "&4&l" + gearType.getFormatedName() + " Enchants",
                "&7View all of the underworld enchantments that",
                "&7allow you to conquer the land of &chell&7.",
                "",
                "&7Click &nhere&r &7to upgrade your " + gearType.getFormatedName() + " enchantments."
        ).colorize().build(),
       event -> {
           this.player.closeInventory();
           UnderworldGearEnchantsUI underworldGearUI = new UnderworldGearEnchantsUI(this.underworldPlayer, gearType, this.underworldPlayer.getGear().getEnchantsAndLevels(gearType));
           underworldGearUI.getUnderworldGearInventory().open(this.player);
           this.player.playSound(this.player.getLocation(), Sound.BAT_TAKEOFF, 2.0F, 2.0F);
       });
    }

    public GuiItem createUserInfoItem(UnderworldPlayer underworldPlayer) {
        return new GuiItem(new ItemBuilder(SkullUtils.getSkullFromPlayer(underworldPlayer.getPlayer()))
                .setName("&b&l" + underworldPlayer.getPlayer().getName() + "'s Levels Info")
                .addLore("")
                .addLore("&3&lPlayer Info")
                .addLore("&b&l * &fLevel&7: &b" + NumberUtils.formatMoney(underworldPlayer.getLevel()))
                .addLore("&b&l * &fTier&7: &b" + underworldPlayer.getWaveSpawnerTier().getFormatedName())
                .addLore("&b&l * &fExperience&7: &b" + NumberUtils.formatMoney(underworldPlayer.getExp()))
                .addLore("&b&l * &fEssence&7: &b" + NumberUtils.formatMoney(underworldPlayer.getEssence()))
                .colorize()
                .build());
    }

    public GuiItem createGem() {
        HealingGemBuilder healingGem = this.underworldPlayer.getHealingGem();

        String priceLine = healingGem.getUpgradePrice() == -1 ? "N/A" :  healingGem.getUpgradePrice() + "☯";

        return new GuiItem(new ItemBuilder(HealingGemBuilder.HealGemTier.TIER_I.getSkull())
                .setName("&a&lHealing Gem Upgrade")
                .setLore(
                "&7An ancient gem made by combining",
                "&7a demons heart and a diamond.",
                "&7Right-Click it to heal yourself.",
                "",
                "&7Current Gem Level: &a" + this.underworldPlayer.getHealingGemLevel(),
                "&7Required Underworld Tier: &a" + healingGem.getRequiredTier().getFormatedName(),
                "&7Gem Upgrade Price: &a" + priceLine,
                "",
                "&7Click &nhere&r &7to upgrade your healing gem."
                )
                .colorize()
                .build(),
                event -> {
                    if (healingGem.getLevel() == 15) {
                        event.setCancelled(true);
                        this.player.sendMessage(CC.translate("&4&lUnderworld &8➥ &7You have reached the max level for this gem."));
                        return;
                    }

                    if (!this.underworldPlayer.getWaveSpawnerTier().isHigherOrEqualThan(healingGem.getRequiredTier())) {
                        event.setCancelled(true);
                        this.player.sendMessage(CC.translate("&4&lUnderworld &8➥ &7You are not the required underworld tier to purchase this upgrade."));
                        return;
                    }

                    int price = healingGem.getUpgradePrice();

                    if (!this.underworldPlayer.hasEnoughEssence(price)) {
                        event.setCancelled(true);
                        this.player.sendMessage(CC.translate("&4&lUnderworld &8➥ &7You are missing &c" + this.underworldPlayer.getMissingAmountOfEssence(price) + " essence&7 to buy this upgrade."));
                        return;
                    }

                    this.player.sendMessage(CC.translate("&4&lUnderworld &8➥ &7You have successfully bought a &ahealing gem upgrade&7."));
                    this.player.sendMessage(CC.translate("&c&l-" + price + " Essence"));
                    this.underworldPlayer.removeEssence(price);
                    this.underworldPlayer.incrementHealingGemLevel();
                    this.underworldGearInventory.updateItem(event.getSlot(), this.createGem());

                    if (this.underworldPlayer.isInUnderworld()) {
                        this.underworldPlayer.giveGem();
                    }
                });
    }
}
