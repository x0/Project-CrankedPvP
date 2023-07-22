package net.crankedpvp.crankedcore.guis;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.data.CrankedUser;
import net.crankedpvp.crankedcore.struct.kits.Kit;
import net.crankedpvp.crankedcore.struct.kits.KitManager;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.TimeUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.kyori.adventure.text.Component;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.List;
import java.util.stream.Collectors;

public class RankedKitsGUI {

    private static final KitManager KIT_MANAGER = CrankedCore.getInstance().getKitManager();

    @Getter
    private final Gui gui;

    public RankedKitsGUI(Player player) {
        this.gui = Gui.gui()
                .rows(1)
                .title(Component.text("Rank Kits"))
                .create();

        this.gui.setDefaultClickAction(event -> event.setCancelled(true));

        for (Kit kit : getAllRankKits()) {
            if (kit.hasAccess(player)) {
                CrankedUser crankedUser = CrankedCore.getInstance().getCrankedUserManager().getCrankedUser(player.getUniqueId());
                if (crankedUser.hasCooldownOnKit(kit)) {
                    this.gui.addItem(new GuiItem(getCooldownKit(kit, crankedUser.getSecondsTillKitAvailable(kit)), event -> {
                        if (event.isRightClick()) {
                            KitPreviewGUI kitPreviewGUI = new KitPreviewGUI(player, kit);
                            kitPreviewGUI.getGui().open(player);
                        }
                    }));
                } else {
                    gui.addItem(new GuiItem(getAvailableKit(kit), event -> {
                        if(event.isLeftClick()) {
                            crankedUser.newCooldownOnKit(kit);
                            kit.supplyKit(player);
                            gui.updateItem(event.getSlot(), new GuiItem(getCooldownKit(kit, crankedUser.getSecondsTillKitAvailable(kit)), evente -> {
                                if (evente.isRightClick()) {
                                    KitPreviewGUI kitPreviewGUI = new KitPreviewGUI(player, kit);
                                    kitPreviewGUI.getGui().open(player);
                                }
                            }));
                        }
                        if (event.isRightClick()) {
                            KitPreviewGUI kitPreviewGUI = new KitPreviewGUI(player, kit);
                            kitPreviewGUI.getGui().open(player);
                        }
                    }));
                }
            } else {
                gui.addItem(new GuiItem(getUnavailableKit(kit), event -> {
                    if (event.isRightClick()) {
                       KitPreviewGUI kitPreviewGUI = new KitPreviewGUI(player, kit);
                       kitPreviewGUI.getGui().open(player);
                    }
                }));
            }
        }
    }

    private List<Kit> getAllRankKits() {
        return KIT_MANAGER.getCacheValues().stream().filter(kit -> !kit.isGkit()).sorted().collect(Collectors.toList());
    }

    private static ItemStack getUnavailableKit(Kit kit) {
        return new ItemBuilder(new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.RED.getData()))
                .setName(CC.translate("&a&l") + kit.getDisplayName() + " Kit")
                .addLore("&7Right-Click to preview this kit")
                .addLore("")
                .addLore("&c&lNO PERMISSION")
                .addLore("")
                .addLore("&7Unlocked @ &cbuy.crankedpvp.org")
                .colorize()
                .build();
    }

    private static ItemStack getAvailableKit(Kit kit) {
        return new ItemBuilder(Material.CHEST)
                .setName(CC.translate("&a&l") + kit.getDisplayName() + " Kit")
                .addLore("&7Left-Click to redeem this kit")
                .addLore("&7Right-Click to preview this kit")
                .addLore("")
                .addLore("&a&lAVAILABLE")
                .colorize()
                .build();
    }

    private static ItemStack getCooldownKit(Kit kit, long secondsLeft) {
        return new ItemBuilder(new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.YELLOW.getData()))
                .setName(CC.translate("&a&l") + kit.getDisplayName() + " Kit")
                .addLore("&7Right-Click to preview this kit")
                .addLore("")
                .addLore("&e&lON COOLDOWN &7(" + TimeUtils.formatSeconds(secondsLeft) + ")")
                .colorize()
                .build();
    }
}
