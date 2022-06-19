package net.crankedpvp.crankedenchants.enchantments.legendary;

import net.crankedpvp.crankedenchants.language.Language;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorEquipEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import net.crankedpvp.crankedutils.utils.RomanNumeral;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class Drunk extends ArmorEquipEventEnchant {

    public Drunk() {
        super("Drunk", EnchantTier.LEGENDARY, false, 4, EnchantType.HELMET, "Slowness and slow swing with", "buffed strength.");
    }

    @Override
    public void runArmorEquipEvent(Player player, int level) {
        player.addPotionEffect(new PotionEffect(PotionEffectType.INCREASE_DAMAGE, Integer.MAX_VALUE, Math.min(level - 1, 2)), true);
        player.addPotionEffect(new PotionEffect(PotionEffectType.SLOW, Integer.MAX_VALUE, Math.min(level - 1, 2)), true);
        player.addPotionEffect(new PotionEffect(PotionEffectType.SLOW_DIGGING, Integer.MAX_VALUE, 2), true);
        Language.EQUIP_POTION_ENCHANT.send(player,
                str -> str
                        .replace("{effect}", "Strength")
                        .replace("{effect-level}", RomanNumeral.convertToRoman(Math.min(level, 3)))
                        .replace("{enchant}", this.getName())
                        .replace("{enchant-level}", RomanNumeral.convertToRoman(level))
        );
        Language.EQUIP_POTION_ENCHANT.send(player,
                str -> str
                        .replace("{effect}", "Slowness")
                        .replace("{effect-level}", RomanNumeral.convertToRoman(Math.min(level, 3)))
                        .replace("{enchant}", this.getName())
                        .replace("{enchant-level}", RomanNumeral.convertToRoman(level))
        );
        Language.EQUIP_POTION_ENCHANT.send(player,
                str -> str
                        .replace("{effect}", "Mining Fatigue")
                        .replace("{effect-level}", RomanNumeral.convertToRoman(3))
                        .replace("{enchant}", this.getName())
                        .replace("{enchant-level}", RomanNumeral.convertToRoman(level))
        );
    }

    @Override
    public void runArmorUnEquipEvent(Player player, int level) {
        player.removePotionEffect(PotionEffectType.INCREASE_DAMAGE);
        player.removePotionEffect(PotionEffectType.SLOW);
        player.removePotionEffect(PotionEffectType.SLOW_DIGGING);
        Language.UNEQUIP_POTION_ENCHANT.send(player,
                str -> str
                        .replace("{effect}", "Strength")
                        .replace("{enchant}", this.getName())
                        .replace("{enchant-level}", RomanNumeral.convertToRoman(level))
        );
        Language.UNEQUIP_POTION_ENCHANT.send(player,
                str -> str
                        .replace("{effect}", "Slowness")
                        .replace("{enchant}", this.getName())
                        .replace("{enchant-level}", RomanNumeral.convertToRoman(level))
        );
        Language.UNEQUIP_POTION_ENCHANT.send(player,
                str -> str
                        .replace("{effect}", "Mining Fatigue")
                        .replace("{enchant}", this.getName())
                        .replace("{enchant-level}", RomanNumeral.convertToRoman(level))
        );
    }
}
