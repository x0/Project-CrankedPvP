package net.crankedpvp.tournaments.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.crankedmasks.struct.MasksRegister;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.tournaments.CrankedTournaments;
import org.bukkit.entity.Player;

public class AdminMaskPickerInventory {
    private final Gui crankedTournamenmtsInventory;

    public Gui getUI() {
        return this.crankedTournamenmtsInventory;
    }


    public AdminMaskPickerInventory(CrankedTournaments plugin, Player player) {
        this.crankedTournamenmtsInventory = new Gui(3, "Pick Mask to be used");
        this.crankedTournamenmtsInventory.setDefaultClickAction(event -> event.setCancelled(true));

        if(player.hasPermission("cranked.admin")) {
            MasksRegister.getInstance().getMasks().forEach(mask -> {
                this.crankedTournamenmtsInventory.addItem(new GuiItem(mask.getItem(), event -> {
                    CrankedTournaments crankedTournaments = CrankedTournaments.getInstance();
                    crankedTournaments.getTournamentManager().setMask(mask);
                    player.sendMessage(CC.translate("&aThe tournament will now use the " + mask.getName() + " mask"));
                    player.closeInventory();
                    TournamentInventory tournamentInventory = new TournamentInventory(crankedTournaments, player);
                    tournamentInventory.getUI().open(player);
                }));
            });

        }
    }
}
