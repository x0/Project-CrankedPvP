package net.crankedpvp.tournaments.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.tournaments.CrankedTournaments;
import net.crankedpvp.tournaments.objects.Arena;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.Map;


public class TournamentInventory {
    private boolean active;
    private final Gui crankedTournamenmtsInventory;

    public Gui getUI() {
        return this.crankedTournamenmtsInventory;
    }


    public TournamentInventory(Player player) {
        this.active = CrankedTournaments.getInstance().getTournamentManager().isActive();
        this.crankedTournamenmtsInventory = new Gui(3, "Cranked Tournaments");
        this.crankedTournamenmtsInventory.setDefaultClickAction(event -> event.setCancelled(true));
        this.crankedTournamenmtsInventory.setItem(2, 5, new GuiItem(buildTournamentInfoItem()));

        if(player.hasPermission("cranked.admin")) {
            CrankedTournaments crankedTournaments = CrankedTournaments.getInstance();
            this.crankedTournamenmtsInventory.setItem(3, 9, new GuiItem(buildArmorSetPickerItem(), event -> {
                player.closeInventory();
                AdminArmorSetPickerInventory adminArmorSetPickerInventory = new AdminArmorSetPickerInventory(player);
                adminArmorSetPickerInventory.getUI().open(player);
            }));

            this.crankedTournamenmtsInventory.setItem(3, 8, new GuiItem(buildMaskPickerItem(), event -> {
                player.closeInventory();
                AdminMaskPickerInventory adminMaskPickerInventory = new AdminMaskPickerInventory(player);
                adminMaskPickerInventory.getUI().open(player);
            }));

            this.crankedTournamenmtsInventory.setItem(3, 7, new GuiItem(buildStarItemPickerItem(), event -> {
                player.closeInventory();
                AdminStarItemPickerInventory adminStarItemPickerInventory = new AdminStarItemPickerInventory(player);
                adminStarItemPickerInventory.getUI().open(player);
            }));

            this.crankedTournamenmtsInventory.setItem(3, 6, new GuiItem(buildAdminWeaponPickerItem(), event -> {
                player.closeInventory();
                AdminAdminWeaponPickerInventory adminAdminWeaponPickerInventory = new AdminAdminWeaponPickerInventory(player);
                adminAdminWeaponPickerInventory.getUI().open(player);
            }));
        }
    }

    private ItemStack buildArmorSetPickerItem() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.DIAMOND_CHESTPLATE, "&c&lArmor Set",
                "&7Admins can click here to choose",
                "&7which armor set should be used for",
                "&7the tournament");
        return itemBuilder.colorize().build();
    }

    private ItemStack buildStarItemPickerItem() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.SPONGE, 1, (short) 1, "&b&lStar Item",
                "&7Admins can click here to choose",
                "&7which star item should be used for",
                "&7the tournament");
        return itemBuilder.colorize().build();
    }

    private ItemStack buildMaskPickerItem() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.SKULL_ITEM, "&d&lMask",
                "&7Admins can click here to choose",
                "&7which mask should be used for",
                "&7the tournament");
        return itemBuilder.colorize().build();
    }

    private ItemStack buildAdminWeaponPickerItem() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.DIAMOND_SWORD, "&3&lAdmin Weapon",
                "&7Admins can click here to choose",
                "&7which admin weapon should be used",
                "&7for the tournament");
        return itemBuilder.colorize().build();
    }

    private ItemStack buildTournamentInfoItem() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.EYE_OF_ENDER, "&c&lCranked Tournaments &8(" + (this.active ? "&a&lACTIVE&" : "&c&lINACTIVE") + "&8)",
                "&7Tournaments are a series of duels until",
                "&7one team or player is the only one",
                "&7remaining.",
                "",
                "&7Compete for the best rewards in this",
                "&7event and prove to the players that",
                "&7you are the best.");


        if(this.active) {
            Map<String, Arena> arenaMap = CrankedTournaments.getInstance().getArenaRegister().getArenas();
            arenaMap.values().forEach(arena -> {
                if(arena.isInUse()) {
                    itemBuilder.addLoreLine("");
                    itemBuilder.addLoreLine("&c&l" + arena.getId());
                    itemBuilder.addLoreLine(" &f* &c" + arena.getCurrentlyFighting().getLeft().getLeader().getName() + "'s Team &fvs &c" + arena.getCurrentlyFighting().getRight().getLeader().getName() + "'s team");
                }
            });

            itemBuilder.addLoreLine("");
            itemBuilder.addLoreLine("&fPlayers Remaining: &c" + CrankedTournaments.getInstance().getTournamentManager().getTournamentParticipants().size());
        } else {
            itemBuilder.addLoreLine("");
            itemBuilder.addLoreLine("&fStatus: &c&lINACTIVE");
        }
        return itemBuilder.setGlowing().colorize().build();

    }


}
