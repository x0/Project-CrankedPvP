package net.crankedpvp.adminweapons.adminweapons;

import net.crankedpvp.adminweapons.struct.AdminWeapon;
import org.bukkit.Material;

import java.util.Arrays;
import java.util.List;

public class Purifier extends AdminWeapon {

    @Override
    public String getName() {
        return "Purifier";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_SWORD;
    }

    @Override
    public String getDisplayName() {
        return "&f&ki&r&6✦&f&ki&r &6&lP&e&lU&6&lR&e&lI&6&lF&e&lI&6&lE&e&lR  &f&ki&r&6✦&f&ki&r";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "",
                "&6Abilities:",
                " &f• +15% Outgoing damage to enemy players",
                " &f• +5% Outgoing Damage to players wielding axes",
                " &f• Infernal Ability",
                "",
                "&6The return of Tyranny calls for the return of the purifier.",
                "&6A blade of anguish and destruction that",
                "&6ravages through those who oppress..."
        );
    }
}