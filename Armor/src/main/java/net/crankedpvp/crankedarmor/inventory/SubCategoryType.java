package net.crankedpvp.crankedarmor.inventory;

import lombok.Getter;
import org.bukkit.Material;

@Getter
public enum SubCategoryType {
    PLAIN(Material.CHEST, "&e&lPlain Armor Set (%set%&e&l)"),
    ENCHANTED_MAX(Material.ENDER_CHEST, "&d&lMax Enchanted Set (%set%&d&l)"),
    ENCHANTED_RANDOM(Material.ENDER_CHEST, "&d&lRandom Enchanted Set (%set%&d&l)")
    ;

    private final Material material;
    private final String name;

    SubCategoryType(Material material, String name) {
        this.material = material;
        this.name = name;

    }
}
