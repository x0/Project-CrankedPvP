package net.crankedpvp.tournaments.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.crankedarmor.struct.ArmorSetRegister;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.tournaments.CrankedTournaments;
import org.bukkit.entity.Player;

public class AdminArmorSetPickerInventory {
    private final Gui crankedTournamenmtsInventory;

    public Gui getUI() {
        return this.crankedTournamenmtsInventory;
    }


    public AdminArmorSetPickerInventory(CrankedTournaments plugin, Player player) {
        this.crankedTournamenmtsInventory = new Gui(3, "Pick Armor Set to be used");
        this.crankedTournamenmtsInventory.setDefaultClickAction(event -> event.setCancelled(true));

        if(player.hasPermission("cranked.admin")) {
            ArmorSetRegister.getInstance().getArmorSets().forEach(armorSet -> {
                this.crankedTournamenmtsInventory.addItem(new GuiItem(armorSet.getDisplayItem(), event -> {
                    CrankedTournaments crankedTournaments = CrankedTournaments.getInstance();
                    crankedTournaments.getTournamentManager().setArmorSet(armorSet);
                    player.sendMessage(CC.translate("&aThe tournament will now use the " + armorSet.getName() + " armor set"));
                    player.closeInventory();
                    TournamentInventory tournamentInventory = new TournamentInventory(crankedTournaments, player);
                    tournamentInventory.getUI().open(player);
                }));
            });
        }
    }

}
