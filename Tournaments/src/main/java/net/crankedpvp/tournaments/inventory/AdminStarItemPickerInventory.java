package net.crankedpvp.tournaments.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.staritems.StarItemsPlugin;
import net.crankedpvp.tournaments.CrankedTournaments;
import org.bukkit.entity.Player;

public class AdminStarItemPickerInventory {
    private final Gui crankedTournamenmtsInventory;

    public Gui getUI() {
        return this.crankedTournamenmtsInventory;
    }


    public AdminStarItemPickerInventory(CrankedTournaments plugin, Player player) {
        this.crankedTournamenmtsInventory = new Gui(3, "Pick Star Item to be used");
        this.crankedTournamenmtsInventory.setDefaultClickAction(event -> event.setCancelled(true));

        if(player.hasPermission("cranked.admin")) {
            StarItemsPlugin.getInstance().getStarItemManager().getStarItems().forEach(starItem -> {
                this.crankedTournamenmtsInventory.addItem(new GuiItem(starItem.buildItem(), event -> {
                    CrankedTournaments crankedTournaments = CrankedTournaments.getInstance();
                    crankedTournaments.getTournamentManager().setStarItem(starItem);
                    player.sendMessage(CC.translate("&aThe tournament will now use the " + starItem.getName() + " star item"));
                    player.closeInventory();
                    TournamentInventory tournamentInventory = new TournamentInventory(crankedTournaments, player);
                    tournamentInventory.getUI().open(player);
                }));
            });
        }
    }
}
