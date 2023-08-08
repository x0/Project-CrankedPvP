package net.crankedpvp.crankedcore.guis;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.struct.netherpvp.NetherPvPQueueManager;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.SkullUtils;
import net.kyori.adventure.text.Component;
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

        this.gui.setItem(4, 5, this.getJoinQueueItem());
        for (Player player : this.netherPvPQueueManager.getPlayersFromPvpQueue()) {
            this.gui.addItem(this.getPlayerItem(player));
        }
    }

    private GuiItem getJoinQueueItem() {
        return new GuiItem(new ItemBuilder(Material.FIREBALL).setName("&cNether PvP").colorize().build(), event -> {
            this.netherPvPQueueManager.addPlayerToPvpQueue(((Player) event.getWhoClicked()));
        });
    }

    private GuiItem getPlayerItem(Player player) {
        return new GuiItem(new ItemBuilder(SkullUtils.getSkullFromPlayer(player)).build(), event -> {
            this.netherPvPQueueManager.acceptMatch(player, ((Player) event.getWhoClicked()));
        });
    }
}
