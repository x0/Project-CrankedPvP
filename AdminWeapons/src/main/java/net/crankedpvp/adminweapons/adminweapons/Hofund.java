package net.crankedpvp.adminweapons.adminweapons;

import net.crankedpvp.adminweapons.struct.AdminWeapon;
import org.bukkit.Material;

import java.util.Arrays;
import java.util.List;

public class Hofund extends AdminWeapon {

    @Override
    public String getName() {
        return "Hofund";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_SWORD;
    }

    @Override
    public String getDisplayName() {
        return "&f&ki&r&3✦&f&ki&r &b&lH&3&lo&b&lf&3&lu&b&ln&3&ld &f&ki&r&3✦&f&ki&r";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "",
                "&3Abilities:",
                " &f• -7.5% Incoming Damage",
                " &f• Absorb Ability",
                "",
                "&3Heimdall has &bfallen&r",
                "&3are you worthy enough to wield his sword",
                "&3and protect the &bbifrost bridge"
        );
    }
}