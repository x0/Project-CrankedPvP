package net.crankedpvp.underworld.inventories.players;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.SkullUtils;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.struct.levels.UnderworldLevel;
import net.crankedpvp.underworld.struct.levels.UnderworldLevelManager;
import net.crankedpvp.underworld.struct.levels.UnderworldPlayer;
import net.crankedpvp.underworld.struct.levels.UnderworldPlayerManager;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

@Getter
public class UnderworldLevelsUI {

    private final static ItemStack redSkull = SkullUtils.getSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTkwMjUzYzQ5ZTEzY2MyZGUwMDA5MGVlNjU4MDlkYTYxN2M1M2Y1OWUzNWYwOWE3YzZlMzUwMTFkMTlhY2IzZCJ9fX0=");
    private final static ItemStack greenSkull = SkullUtils.getSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvODFjZTk1ZGQ0ODBmMTdmZWUwNzFmOWU4ZjdlMmU5YzA1NDJhYzcyYWI1ZDJhZTUzY2NlYWQyYmQ3MjM3MGMyNSJ9fX0=");

    private final PaginatedGui levelsUI;
    private final UnderworldPlayerManager underworldPlayerManager;
    private final UnderworldLevelManager underworldLevelManager;

    public UnderworldLevelsUI(Player player) {
        this.underworldPlayerManager = UnderworldPlugin.getInstance().getUnderworldPlayerManager();
        this.underworldLevelManager = UnderworldPlugin.getInstance().getUnderworldLevelManager();

        UnderworldPlayer underworldPlayer = this.underworldPlayerManager.getFromCache(player.getUniqueId());

        this.levelsUI = Gui.paginated()
                .title(Component.text("Underworld Levels Menu"))
                .pageSize(54)
                .rows(6)
                .create();

        this.levelsUI.setDefaultClickAction(event -> event.setCancelled(true));
        this.levelsUI.getFiller().fillBorder(new GuiItem(createFillerItem()));
        this.levelsUI.setItem(6, 5, new GuiItem(createUserInfoItem(underworldPlayer)));
        this.levelsUI.setItem(6, 3, new GuiItem(this.createPreviousItem(), event -> this.levelsUI.previous()));
        this.levelsUI.setItem(6, 7, new GuiItem(this.createNextItem(), event -> this.levelsUI.next()));

        for (UnderworldLevel underworldLevel : this.underworldLevelManager.getCacheValues()) {
            this.levelsUI.addItem(new GuiItem(this.createLevelItem(underworldLevel, underworldPlayer)));
        }
    }

    public ItemStack createUserInfoItem(UnderworldPlayer underworldPlayer) {
        return new ItemBuilder(SkullUtils.getSkullFromPlayer(underworldPlayer.getPlayer()))
                .setName("&b&l" + underworldPlayer.getPlayer().getName() + "'s Levels Info")
                .addLore("")
                .addLore("&3&lPlayer Info")
                .addLore("&b&l * &fLevel&7: &b" + NumberUtils.formatMoney(underworldPlayer.getLevel()))
                .addLore("&b&l * &fExperience&7: &b" + NumberUtils.formatMoney(underworldPlayer.getExp()))
/*                .addLore("")
                .addLore("&3&lServer Info")
                .addLore("&b&l * &fValue&7: &2$&a" + NumberUtils.formatMoney(shardsManager.getValue()))
                .addLore("&b&l * &fTotal Shards&7: &3♦&b" + NumberUtils.formatMoney(shardsManager.getTotalShards()))
                .addLore("&b&l * &fRichest Player&7: &d" + shardsManager.getRichestPlayer().getOfflinePlayer().getName() + " &8➥ &3♦&b" + shardsManager.getRichestPlayer().getBalance())*/
                .colorize()
                .build();
    }

    public ItemStack createLevelItem(UnderworldLevel underworldLevel, UnderworldPlayer underworldPlayer) {
        boolean isUnlocked = underworldPlayer.getLevel() >= underworldLevel.getLevel();

        ItemStack skull = isUnlocked ? greenSkull.clone() : redSkull.clone();
        String status = !isUnlocked ? "&c&lLOCKED" : underworldPlayer.isRewardClaimed(underworldLevel.getLevel()) ? "&a&lCLAIMED" : "&a&lUNLOCKED";

        return new ItemBuilder(skull)
                .setName("&f&lLevel " + underworldLevel.getLevel())
                .addLore(
                        "",
                        "&f&lEXP: &a" + 0 + "&8/&c" + NumberUtils.formatMoney(underworldLevel.getRequiredExp()),
                        "",
                        status
                )
                .colorize()
                .build();
    }

    public ItemStack createPreviousItem() {
        return new ItemBuilder(Material.ARROW, CC.translate("&c<- Previous Page"), "&7Right-Click&7 to go to the previous page.").colorize().build();
    }

    public ItemStack createNextItem() {
        return new ItemBuilder(Material.ARROW, CC.translate("&aNext Page ->"), "&7Right-Click&7 to go to the next page.").colorize().build();

    }

    public ItemStack createFillerItem() {
        return new ItemBuilder(new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.GRAY.getData())).setName("&7").colorize().build();
    }
}
