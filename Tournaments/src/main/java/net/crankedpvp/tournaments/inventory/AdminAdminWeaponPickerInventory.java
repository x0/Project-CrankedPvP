package net.crankedpvp.tournaments.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.adminweapons.AdminWeaponsPlugin;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.tournaments.CrankedTournaments;
import org.bukkit.entity.Player;

public class AdminAdminWeaponPickerInventory {
    private final Gui crankedTournamenmtsInventory;

    public Gui getUI() {
        return this.crankedTournamenmtsInventory;
    }


    public AdminAdminWeaponPickerInventory(CrankedTournaments plugin, Player player) {
        this.crankedTournamenmtsInventory = new Gui(3, "Pick Admin Weapon to be used");
        this.crankedTournamenmtsInventory.setDefaultClickAction(event -> event.setCancelled(true));

        if(player.hasPermission("cranked.admin")) {
            AdminWeaponsPlugin.getInstance().getAdminWeaponRegister().getAdminWeapons().forEach(adminWeapon -> {
                this.crankedTournamenmtsInventory.addItem(new GuiItem(adminWeapon.buildItem(), event -> {
                    CrankedTournaments crankedTournaments = CrankedTournaments.getInstance();
                    crankedTournaments.getTournamentManager().setAdminWeapon(adminWeapon);
                    player.sendMessage(CC.translate("&aThe tournament will now use the " + adminWeapon.getName() + " admin weapon"));
                    player.closeInventory();
                    TournamentInventory tournamentInventory = new TournamentInventory(crankedTournaments, player);
                    tournamentInventory.getUI().open(player);
                }));
            });
        }
    }
}
