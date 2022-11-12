package net.crankedpvp.adminweapons.adminweapons;

import net.crankedpvp.adminweapons.struct.AdminWeapon;
import org.bukkit.Material;

import java.util.Arrays;
import java.util.List;

public class Shigenjo extends AdminWeapon {

    @Override
    public String getName() {
        return "Shigenjo";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_SWORD;
    }

    @Override
    public String getDisplayName() {
        return "&f&ki&r&b✦&f&ki&r &b&lS&f&lh&b&li&f&lg&b&le&f&ln&b&lj&f&lo &f&ki&r&b✦&f&ki&r";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "",
                "&bAbilities:",
                " &f• +10% Outgoing damage while submerged in lava",
                " &f• +15% Outgoing damage while behind your enemy",
                " &f• Ninja Ability",
                "",
                "&bA hasty spy once wielded this weapon..",
                "&bHe diligently conquered no mans land",
                "&bwith his ability to disguise in plain sight"
        );
    }
}
