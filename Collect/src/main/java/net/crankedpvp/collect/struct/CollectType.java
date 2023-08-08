package net.crankedpvp.collect.struct;

import org.bukkit.Material;

public enum CollectType {
    REVIVE(Material.ENDER_CHEST),
    ITEMFLIP(Material.ENCHANTMENT_TABLE),
    DUEL(Material.DIAMOND_SWORD),
    NETHER_PVP(Material.BLAZE_POWDER),
;

    Material material;

    CollectType(Material material) {
        this.material = material;
    }

    public Material getMaterial() {
        return this.material;
    }
}
