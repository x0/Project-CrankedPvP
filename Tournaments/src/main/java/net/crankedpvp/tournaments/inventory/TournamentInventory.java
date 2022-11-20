package net.crankedpvp.tournaments.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.tournaments.CrankedTournaments;
import net.crankedpvp.tournaments.objects.Arena;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.Arrays;
import java.util.Map;


public class TournamentInventory {
    private final Gui crankedTournamenmtsInventory;

    public Gui getUI() {
        return this.crankedTournamenmtsInventory;
    }


    public TournamentInventory(CrankedTournaments plugin, Player player) {
        Map<String, Arena> arenaMap = plugin.getArenaRegister().getArenas();
        this.crankedTournamenmtsInventory = new Gui(1, "Cranked Tournaments");
        this.crankedTournamenmtsInventory.setDefaultClickAction(event -> event.setCancelled(true));
        this.crankedTournamenmtsInventory.setItem(1, 9, new GuiItem(createExitItem(), event -> {
            player.closeInventory();
        }));

        arenaMap.values().forEach(arena -> {
            ItemBuilder itemBuilder = new ItemBuilder(Material.WOOL, "&fArena: " + arena.getId());
            itemBuilder.setColor(DyeColor.WHITE);
            if(arena.isInUse()) {
                Player player1 = arena.getCurrentlyFighting().getLeft().getTournamentTeamLeader();
                Player player2 = arena.getCurrentlyFighting().getRight().getTournamentTeamLeader();
                itemBuilder.setColor(DyeColor.RED);
                itemBuilder.setLore(Arrays.asList(
                        "&bTeam One: &f" + player1.getName() + " &7&o(" + NumberUtils.round(player1.getHealth(), 1) + ")",
                        "&bTeam Two: &f" + player2.getName() + " &7&o(" + NumberUtils.round(player2.getHealth(), 1) + ")"

                ));
            }
            this.crankedTournamenmtsInventory.addItem(new GuiItem(itemBuilder.colorize().build()));
        });
    }

    private ItemStack createExitItem() {
        return new ItemBuilder(Material.FENCE_GATE, "&cExit tournament menu", "&7You can execute /tournament leave", "&7to leave the tournament event").colorize().build();
    }

}
