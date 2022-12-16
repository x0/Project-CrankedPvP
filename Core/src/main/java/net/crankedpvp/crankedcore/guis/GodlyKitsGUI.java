package net.crankedpvp.crankedcore.guis;

import net.crankedpvp.crankedutils.utils.CC;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.data.CrankedUser;
import net.crankedpvp.crankedcore.struct.kits.Kit;
import net.crankedpvp.crankedcore.struct.kits.KitManager;
import net.crankedpvp.crankedutils.utils.TimeUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.stream.Collectors;

public class GodlyKitsGUI {
    private final Player player;
    private KitManager kitManager = CrankedCore.getInstance().getKitManager();

    @Getter
    private final Gui gui;

    public GodlyKitsGUI(Player player) {
        this.player = player;
        this.gui = new Gui(1, "Godly Kits");
        this.gui.setDefaultClickAction(event -> event.setCancelled(true));
        for (Kit kit : kitManager.getCacheValues().stream().filter(Kit::isGkit).collect(Collectors.toList())) {
            if (kit.hasAccess(player)) {
                CrankedUser crankedUser = CrankedCore.getInstance().getCrankedUserManager().getCrankedUser(player.getUniqueId());
                if (crankedUser.hasCooldownOnKit(kit)) {
                    gui.addItem(new GuiItem(getCooldownKit(kit, player, crankedUser.getSecondsTillKitAvailable(kit)), event -> {
                        if (event.isRightClick()) {
                            KitPreviewGUI kitPreviewGUI = new KitPreviewGUI(player, kit);
                            kitPreviewGUI.getGui().open(player);
                        }
                    }));
                } else {
                    gui.addItem(new GuiItem(getAvailableKit(kit, player), event -> {
                        if(event.isLeftClick()) {
                            crankedUser.newCooldownOnKit(kit);
                            kit.supplyKit(player);
                            gui.updateItem(event.getSlot(), new GuiItem(getCooldownKit(kit, player, crankedUser.getSecondsTillKitAvailable(kit)), evente -> {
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
                gui.addItem(new GuiItem(getUnavailableKit(kit, player), event -> {
                    if (event.isRightClick()) {
                        KitPreviewGUI kitPreviewGUI = new KitPreviewGUI(player, kit);
                        kitPreviewGUI.getGui().open(player);
                    }
                }));
            }
        }
    }

    public ItemStack getUnavailableKit(Kit kit, Player player) {
        return new ItemBuilder(new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.RED.getData()))
                .setName(CC.translate("&f&ki&r&c&lGKIT&f&ki&r &f&l") + kit.getDisplayName())
                .addLore("&7Right-Click to preview this gkit")
                .addLore("")
                .addLore("&c&lNO PERMISSION")
                .addLore("")
                .addLore("&7Unlocked @ &cbuy.crankedpvp.org")
                .colorize()
                .build();
    }

    public ItemStack getAvailableKit(Kit kit, Player player) {
        return new ItemBuilder(Material.CHEST)
                .setName(CC.translate("&f&ki&r&c&lGKIT&f&ki&r &f&l") + kit.getDisplayName())
                .addLore("&7Left-Click to redeem this gkit")
                .addLore("&7Right-Click to preview this gkit")
                .addLore("")
                .addLore("&a&lAVAILABLE")
                .colorize()
                .build();
    }

    public ItemStack getCooldownKit(Kit kit, Player player, long secondsLeft) {
        return new ItemBuilder(new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.YELLOW.getData()))
                .setName(CC.translate("&f&ki&r&c&lGKIT&f&ki&r &f&l") + kit.getDisplayName())
                .addLore("&7Right-Click to preview this gkit")
                .addLore("")
                .addLore("&e&lON COOLDOWN &7(" + TimeUtils.formatSeconds(secondsLeft) + ")")
                .colorize()
                .build();
    }
}
