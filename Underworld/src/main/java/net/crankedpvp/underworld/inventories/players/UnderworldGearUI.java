package net.crankedpvp.underworld.inventories.players;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedutils.utils.GuiUtil;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.struct.player.UnderworldPlayer;
import net.crankedpvp.underworld.struct.player.UnderworldPlayerGear;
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
        this.underworldGearInventory = GuiUtil.setupGui("Cranked Underworld Gear", false);
        this.underworldGearInventory.setDefaultClickAction(event -> event.setCancelled(true));

        this.underworldGearInventory.setItem(3, 3, this.createBook(GearType.HELMET));
        this.underworldGearInventory.setItem(3, 4, this.createBook(GearType.CHESTPLATE));
        this.underworldGearInventory.setItem(3, 5, this.createBook(GearType.LEGGINGS));
        this.underworldGearInventory.setItem(3, 6, this.createBook(GearType.BOOTS));
        this.underworldGearInventory.setItem(3, 7, this.createBook(GearType.SWORD));

    }

    public GuiItem createBook(GearType gearType) {
       return new GuiItem(new ItemBuilder(Material.BOOK,  "&4&l" + gearType.getFormatedName() + " Upgrade",
                "&7...",
                "&7...",
                "&7...",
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
}
