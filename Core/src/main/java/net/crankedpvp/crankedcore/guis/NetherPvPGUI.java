package net.crankedpvp.crankedcore.guis;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.struct.netherpvp.NetherPvPQueueManager;
import net.crankedpvp.crankedutils.utils.*;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.SkullUtils;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;

public class NetherPvPGUI {

    @Getter
    private final PaginatedGui gui;
    private final NetherPvPQueueManager netherPvPQueueManager;

    public NetherPvPGUI() {
        this.netherPvPQueueManager = CrankedCore.getInstance().getNetherPvPQueueManager();
        this.gui = Gui.paginated()
                .title(Component.text("Nether PvP"))
                .disableAllInteractions()
                .pageSize(27)
                .rows(4)
                .create();

        this.gui.setDefaultClickAction(event -> event.setCancelled(true));
        this.gui.getFiller().fillBottom(GuiUtil.createFillerGuiItem());
        this.gui.setItem(4, 1, new GuiItem(GuiUtil.createPreviousItem(), event -> this.gui.previous()));
        this.gui.setItem(4, 9, new GuiItem(GuiUtil.createNextItem(), event -> this.gui.next()));
        this.gui.setItem(4, 5, this.getJoinQueueItem());
        for (Player player : this.netherPvPQueueManager.getPlayersFromPvpQueue()) {
            this.gui.addItem(this.getPlayerItem(player));
        }
    }

    private GuiItem getJoinQueueItem() {
        return new GuiItem(new ItemBuilder(Material.FIREBALL)
                .setName("&4&lNether Arena 1v1")
                .setLore(
                        "&fFight to the death in a 1v1 match",
                        "&fat the Nether Warp Arena",
                        "",
                        "&cInformation:",
                        "&f• Located at &c/warp nether",
                        "&f• Holy White Scrolls are &cdisabled",
                        "",
                        "&cClick to &4&lCREATE&c a match!"
                )
                .colorize()
                .build(), event -> {
            Player player = (Player) event.getWhoClicked();
            if (this.netherPvPQueueManager.isPlayerInPvPQueue(player)) return;
            this.netherPvPQueueManager.addPlayerToPvpQueue(player);
            player.closeInventory();
            SoundUtils.playSuccessSound(player);
            //player.sendMessage(CC.translate("&c&lNetherPvP &8" + Arrow.arrow() + "&7 You have successfully created a NetherPvP match, make sure you stay in &aSafezone&7 for the match to start"));
            Bukkit.broadcastMessage((CC.translate("&c&lNetherPvP &8" + Arrow.arrow() + " " + LuckpermUtils.getDisplayName(player) +  "&f has created a NetherPvP match, go defeat them (&c/netherpvp&f)!")));
            player.sendMessage(CC.translate("&c&lNetherPvP &8" + Arrow.arrow() + "&7 You have successfully created a NetherPvP match, make sure you stay in &aSafezone&7 for the match to start!"));
            Clickable clickable = new Clickable("&c[Click here to leave]", "&7&o/netherpvp leave", "/netherpvp leave");
            clickable.sendToPlayer(player);
        });
    }

    private GuiItem getPlayerItem(Player player) {
        return new GuiItem(new ItemBuilder(SkullUtils.getSkullFromPlayer(player))
                .setName(CC.Red + player.getName())
                .setLore(
                        "",
                        "&aLeft-Click&7 to accept match",
                        "&cRight-Click&7 to view inventory"
                )
                .colorize()
                .build(), event -> {
            Player playerWhoClicked = (Player) event.getWhoClicked();

            if (event.getClick().isLeftClick()) {
                if (player == playerWhoClicked) {
                    SoundUtils.playErrorSound(playerWhoClicked);
                    playerWhoClicked.sendMessage(CC.translate("&c&lNetherPvP &8" + Arrow.arrow() + "&7 You cannot accept your own match"));
                    return;
                }
                boolean matchStarted = this.netherPvPQueueManager.acceptMatch(player, playerWhoClicked);
                if (matchStarted) {
                    this.netherPvPQueueManager.removePlayerFromPvpQueue(player);
                }
            } else if (event.getClick().isRightClick()) {
                if (player == playerWhoClicked) {
                    SoundUtils.playErrorSound(playerWhoClicked);
                    playerWhoClicked.sendMessage(CC.translate("&c&lNetherPvP &8" + Arrow.arrow() + "&7 You cannot invsee yourself"));
                    return;
                }
                playerWhoClicked.closeInventory();
                playerWhoClicked.performCommand("invsee " + player.getName());
            }
        });
    }
}
