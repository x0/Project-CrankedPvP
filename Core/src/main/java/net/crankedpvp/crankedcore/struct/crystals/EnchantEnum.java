package net.crankedpvp.crankedcore.struct.crystals;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.bukkit.enchantments.Enchantment;

@Getter
@AllArgsConstructor
public enum EnchantEnum {

    SHARPNESS(Enchantment.DAMAGE_ALL, "Sharpness", 6),
    UNBREAKING(Enchantment.DURABILITY, "Unbreaking", 4),
    DEPTHSTRIDER(Enchantment.DEPTH_STRIDER, "Depth Strider", 3),
    FEATHERFALLING(Enchantment.PROTECTION_FALL, "Feather Falling", 4),
    PROTECTION(Enchantment.PROTECTION_ENVIRONMENTAL, "Protection", 5),
    EFFICIENCY(Enchantment.DIG_SPEED, "Efficiency", 6),
    SILKTOUCH(Enchantment.SILK_TOUCH, "Silk Touch", 1),
    KNOCKBACK(Enchantment.KNOCKBACK, "Knockback", 2),
    PUNCH(Enchantment.ARROW_KNOCKBACK, "Punch", 2),
    PROJECTILEPROTECTION(Enchantment.PROTECTION_PROJECTILE, "Projectile Protection", 5),
    LOOTING(Enchantment.LOOT_BONUS_MOBS, "Looting", 4);

    private final Enchantment enchantment;
    private final String name;
    private final int maxLevel;
}
