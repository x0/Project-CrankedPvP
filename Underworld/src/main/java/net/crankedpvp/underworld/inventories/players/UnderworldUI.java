package net.crankedpvp.underworld.inventories.players;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.GuiUtil;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.SkullUtils;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.struct.player.UnderworldPlayer;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

public class UnderworldUI {

    private final Player i_really_enjoyed_coding_this_shit_gui;

    @Getter
    private final Gui theInstanceOfTheGuiWhichMadeMeWantToKillMyself;

    public UnderworldUI(Player player) {
        this.i_really_enjoyed_coding_this_shit_gui = player;
        this.theInstanceOfTheGuiWhichMadeMeWantToKillMyself = GuiUtil.setupGui("Cranked Underworld", false);
        this.theInstanceOfTheGuiWhichMadeMeWantToKillMyself.setDefaultClickAction(event -> event.setCancelled(true));

        this.theInstanceOfTheGuiWhichMadeMeWantToKillMyself.setItem(3, 3, this.getInformationItem());
        this.theInstanceOfTheGuiWhichMadeMeWantToKillMyself.setItem(3, 7, this.getLevelsItem());
        this.theInstanceOfTheGuiWhichMadeMeWantToKillMyself.setItem(4, 4, this.getGearItem());
        this.theInstanceOfTheGuiWhichMadeMeWantToKillMyself.setItem(4, 6, this.getWarpItem());
        this.theInstanceOfTheGuiWhichMadeMeWantToKillMyself.setItem(6, 5, this.createUserInfoItem(UnderworldPlugin.getInstance().getUnderworldPlayerManager().getOrCreate(player)));
        this.theInstanceOfTheGuiWhichMadeMeWantToKillMyself.setItem(3, 5, this.getLootItem());
    }

    private GuiItem getLootItem() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.CHEST, "&c&lUnderworld Loot");
        itemBuilder.setLore("&7Click to view all of the loot",
                "&7for each underworld tier");

        return new GuiItem(itemBuilder.colorize().build(), event -> {
            this.i_really_enjoyed_coding_this_shit_gui.closeInventory();
            UnderworldUI underworldUI = new UnderworldUI(this.i_really_enjoyed_coding_this_shit_gui);
            underworldUI.getTheInstanceOfTheGuiWhichMadeMeWantToKillMyself().open(this.i_really_enjoyed_coding_this_shit_gui);
            this.i_really_enjoyed_coding_this_shit_gui.playSound(this.i_really_enjoyed_coding_this_shit_gui.getLocation(), Sound.BAT_TAKEOFF, 2.0F, 2.0F);
        });
    }

    private GuiItem getGearItem() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.LEATHER_CHESTPLATE);
        itemBuilder.setName("&c&lUnderworld Armor");
        itemBuilder.setLore(
                "&7This &emythical &7armor &7is special",
                "&7gear that only works in the &cunderworld&7.",
                "",
                "&7It is &frecommended &7that you &fupgrade",
                "&7this armor set as it allows you to &econquer",
                "&7the &cunderworld &7more easily.",
                "",
                "&7Click &nhere&r &7to view the underworld armor"

        );
        return new GuiItem(itemBuilder.colorize().build(), event -> {
            this.i_really_enjoyed_coding_this_shit_gui.closeInventory();
            UnderworldGearUI underworldGearUI = new UnderworldGearUI(this.i_really_enjoyed_coding_this_shit_gui);
            underworldGearUI.getUnderworldGearInventory().open(this.i_really_enjoyed_coding_this_shit_gui);
            this.i_really_enjoyed_coding_this_shit_gui.playSound(this.i_really_enjoyed_coding_this_shit_gui.getLocation(), Sound.BAT_TAKEOFF, 2.0F, 2.0F);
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

    private GuiItem getLevelsItem() {
        ItemBuilder someRetardedItemBuilderName = new ItemBuilder(Material.FEATHER, "&a&lLevels",
                "&7There are also &alevels &7within the",
                "&7underworld. Kill &fwave mobs &7to increase",
                "&7your &cunderworld&7 level.",
                "",
                "&7Each &alevel &7you reach will allow you",
                "&7to redeem &fprogressively &7better rewards",
                "",
                "&7Your level indicates how &feffective &7your",
                "&7time in the &cunderworld &7is spent.",
                "",
                "&7Click &nhere&r &7to view underworld levels"
        );
        return new GuiItem(someRetardedItemBuilderName.colorize().build(), event -> {
            this.i_really_enjoyed_coding_this_shit_gui.closeInventory();
            UnderworldLevelsUI underworldLevelsUI = new UnderworldLevelsUI(this.i_really_enjoyed_coding_this_shit_gui);
            underworldLevelsUI.getLevelsUI().open(this.i_really_enjoyed_coding_this_shit_gui);
            this.i_really_enjoyed_coding_this_shit_gui.playSound(this.i_really_enjoyed_coding_this_shit_gui.getLocation(), Sound.BAT_TAKEOFF, 2.0F, 2.0F);
        });
    }

    private GuiItem getInformationItem() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.BOOK, "&b&lInformation",
                "&7The &cUnderworld &7is an &bexpedition &7styled,",
                "&7passive event that has no time limit.",
                "",
                "&7The concept is simple, &ckill &7mobs",
                "&7that spawn from &f'Wave Spawners' &7and",
                "&7collect your &arewards &7from the wave",
                "&7chest afterwards.",
                "",
                "&7There are &4&n6&r &7tiers of wave spawners",
                "&7Each tier giving &fprogressively &7better rewards",
                "",
                "&7In order to claim the &areward &7from a",
                "&fwave spawner&7, you must have done the most",
                "&7damage to at least &cone &7of the &fwave mobs");
        return new GuiItem(itemBuilder.colorize().build());
    }

    private GuiItem getWarpItem() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.EYE_OF_ENDER, "&d&lWarp to Underworld",
                "&7The &4underworld&7, also known as the &cnetherworld",
                "&7or &chell&7, is the &fsupernatural &7world of the dead.",
                "&7",
                "&7Religions and &emyths &7have various views",
                "&7with unique &fideology &7of the underworld&7.",
                "&7Housed below the &fworld &7of the &aliving&7.",
                "",
                "&7In a world of horrible people, and &cdemons&7...",
                "&7“Hell is empty and all the &4devils &7are here.”",
                "",
                "&7Click &nhere&r &7to warp to the &4underworld"
        );
        return new GuiItem(itemBuilder.colorize().build(), event -> {
            if (!(event.getWhoClicked() instanceof Player)) return;

            UnderworldPlayer underworldPlayer = UnderworldPlugin.getInstance().getUnderworldPlayerManager().getOrCreate((Player) event.getWhoClicked());
            underworldPlayer.warpToTheUnderworld();
            event.getWhoClicked().closeInventory();
        });
    }

}
