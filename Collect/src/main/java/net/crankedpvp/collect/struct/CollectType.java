package net.crankedpvp.collect.struct;

import org.bukkit.Material;

public enum CollectType {
    REVIVE(Material.ENDER_CHEST),
;

    Material material;

    CollectType(Material material) {
        this.material = material;
    }

    public Material getMaterial() {
        return this.material;
    }
}
