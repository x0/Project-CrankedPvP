package net.crankedpvp.crankedarmor.struct;

import org.bukkit.Material;

import java.util.List;

public interface Weapon {
    String getWeaponName();
    List<String> getWeaponLore();
    Material[] getWeaponMaterials();
}
