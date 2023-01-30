package net.crankedpvp.customblocks.guis;


import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;
import net.crankedpvp.customblocks.struct.impl.AutoGrinder;
import net.crankedpvp.customblocks.utils.TimeUtil;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.EconomyUtils;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.crankedpvp.crankedutils.utils.PlayerUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.cratekeys.enums.CrateKeyType;
import net.crankedpvp.cratekeys.items.CrateKeyItem;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.EnumMap;

@Getter
public class AutoGrinderGui {
    private PaginatedGui gui;
    private static final ItemStack COMMON_KEY_ITEM = CrateKeyItem.getItem(CrateKeyType.COMMON_KEY);
    private static final ItemStack RARE_KEY_ITEM = CrateKeyItem.getItem(CrateKeyType.RARE_KEY);
    private static final ItemStack LEGENDARY_KEY_ITEM = CrateKeyItem.getItem(CrateKeyType.LEGENDARY_KEY);

    private static final EnumMap<CrateKeyType, ItemStack> crateKeyTypeItemStackEnumMap = new EnumMap<CrateKeyType, ItemStack>(CrateKeyType.class) {
        {
            crateKeyTypeItemStackEnumMap.put(CrateKeyType.COMMON_KEY, COMMON_KEY_ITEM);
            crateKeyTypeItemStackEnumMap.put(CrateKeyType.RARE_KEY, RARE_KEY_ITEM);
            crateKeyTypeItemStackEnumMap.put(CrateKeyType.LEGENDARY_KEY, LEGENDARY_KEY_ITEM);
        }
    };

    public AutoGrinderGui(Player player, AutoGrinder autoGrinder) {
        this.gui = new PaginatedGui(3, 27, "Auto Mob Grinder Menu");
        this.gui.setItem(1, 2, getKeyClaimItem(autoGrinder, CrateKeyType.COMMON_KEY));
        this.gui.setItem(2, 2, getKeyClaimItem(autoGrinder, CrateKeyType.RARE_KEY));
        this.gui.setItem(3, 2, getKeyClaimItem(autoGrinder, CrateKeyType.LEGENDARY_KEY));
        this.gui.setItem(2, 4, getStatusItem(autoGrinder));
        this.gui.setItem(2, 6, getExpClaimItem(autoGrinder));
        this.gui.setItem(2, 8, getUpgradeItem(autoGrinder));

        this.gui.setDefaultClickAction(event -> event.setCancelled(true));

    }

    public GuiItem getKeyClaimItem(AutoGrinder autoGrinder, CrateKeyType type) {
        ItemStack item = new ItemBuilder(Material.GOLD_NUGGET)
                .setName(type.getPrefixedName() + " &7(&f" + NumberUtils.formatMoney(autoGrinder.getKeys().getOrDefault(type, 0)) + "&7/" + autoGrinder.getMaxKeys(autoGrinder.getLevel()) + "&7)")
                .addLoreLine("&7Click to claim the " + type.getName() + " keys in this auto grinder!")
                .colorize()
                .build();
        return new GuiItem(item, event -> {
            if (autoGrinder.getKeys().getOrDefault(type, 0) == 0) return;
            while (event.getWhoClicked().getInventory().firstEmpty() != -1 && autoGrinder.getKeys().get(type) != 0) {
                autoGrinder.removeKey(type);
                PlayerUtils.giveOrDropProtectedItem((Player) event.getWhoClicked(), CrateKeyItem.getItem(type), 60);
            }
            this.gui.updateItem(2, 2, getKeyClaimItem(autoGrinder, type));
        });
    }


    public GuiItem getStatusItem(AutoGrinder autoGrinder) {
        ItemStack activateButton = new ItemBuilder(Material.STONE_BUTTON, CC.translate("&6&lActivate Grinder"))
                .addLoreLine("")
                .addLoreLine(CC.translate("&6Expires in: &f" + ((autoGrinder.getLastActivated() + 3600000) - System.currentTimeMillis() <= 0 ? "✗" : TimeUtil.fancy((autoGrinder.getLastActivated() + 3600000) - System.currentTimeMillis()))))
                .addLoreLine(CC.translate("&6Status: " + (autoGrinder.isActive() ? "&a&lACTIVE" : "&c&lINACTIVE")))
                .addLoreLine(CC.translate("&6Price: &2$&a" + NumberUtils.formatMoney(autoGrinder.getActivationPrice())))
                .addLoreLine("")
                .addLoreLine(CC.translate("&7Click to activate this auto grinder"))
                .build();
        return new GuiItem(activateButton, event -> {
            if (EconomyUtils.hasBalance((OfflinePlayer) event.getWhoClicked(), autoGrinder.getActivationPrice())) {
                autoGrinder.activate((Player) event.getWhoClicked());
                EconomyUtils.withdrawBalance((OfflinePlayer) event.getWhoClicked(), autoGrinder.getActivationPrice());
                event.getWhoClicked().sendMessage(CC.translate("&c&l- " + NumberUtils.formatMoney(autoGrinder.getActivationPrice())));
            } else {
                event.getWhoClicked().sendMessage(CC.translate("&c&l(!)&c You do not have enough money to activate this auto grinder!"));
            }
            this.gui.updateItem(2, 4, getStatusItem(autoGrinder));

        });
    }

    public GuiItem getExpClaimItem(AutoGrinder autoGrinder) {
        ItemStack item = new ItemBuilder(Material.EXP_BOTTLE)
                .setName("&a&lEXP &7(" + NumberUtils.formatMoney(autoGrinder.getExp()) + "&7)")
                .addLoreLine("&7Click to claim the exp in this auto grinder!")
                .colorize()
                .build();
        return new GuiItem(item, event -> {
            if (autoGrinder.getExp() == 0) return;
            ((Player) event.getWhoClicked()).giveExp(autoGrinder.getExp());
            event.getWhoClicked().sendMessage(CC.translate("&a&l+ " + NumberUtils.formatMoney(autoGrinder.getExp()) + " EXP"));
            autoGrinder.setExp(0);
            this.gui.updateItem(2, 6, getExpClaimItem(autoGrinder));

        });
    }

    public GuiItem getUpgradeItem(AutoGrinder autoGrinder) {
        ItemStack item = new ItemBuilder(Material.EMERALD)
                .setName("&a&lUpgrade Autogrinder")
                .addLoreLine("")
                .addLoreLine("&aCurrent Level: &f" + autoGrinder.getLevel() + "&7/" + autoGrinder.getMaxLevel())
                .addLoreLine(autoGrinder.getLevel() == autoGrinder.getMaxLevel() ? "&aUpgrade Price: &c" + "MAX" : "&aUpgrade Price: &f$" + NumberUtils.formatMoney(autoGrinder.getUpgradePrice(autoGrinder.getLevel())))
                .addLoreLine("")
                .addLoreLine("&7Click to upgrade the auto grinder!")
                .colorize()
                .build();
        return new GuiItem(item, event -> {
            if (autoGrinder.getLevel() == autoGrinder.getMaxLevel()) return;
            if (!EconomyUtils.hasBalance((OfflinePlayer) event.getWhoClicked(), autoGrinder.getUpgradePrice(autoGrinder.getLevel()))) {
                event.getWhoClicked().sendMessage(CC.translate("&c&l(!)&c You do not have enough money to upgrade your auto grinder! ($" + NumberUtils.formatMoney(autoGrinder.getUpgradePrice(autoGrinder.getLevel())) + ")"));
                return;
            }

            EconomyUtils.withdrawBalance((OfflinePlayer) event.getWhoClicked(), autoGrinder.getUpgradePrice(autoGrinder.getLevel()));
            event.getWhoClicked().sendMessage(CC.translate("&c&l- " + NumberUtils.formatMoney(autoGrinder.getUpgradePrice(autoGrinder.getLevel()))));
            autoGrinder.setLevel(autoGrinder.getLevel() + 1);
            this.gui.updateItem(2, 8, getUpgradeItem(autoGrinder));
        });
    }
}
