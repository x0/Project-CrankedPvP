package net.crankedpvp.crankedenchants.enchantments.elite;

import net.crankedpvp.crankedenchants.language.Language;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorEquipEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import net.crankedpvp.crankedutils.utils.RomanNumeral;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class AntiGravity extends ArmorEquipEventEnchant {

    public AntiGravity() {
        super("Anti Gravity", EnchantTier.ELITE, false,3, EnchantType.BOOTS, "&fAdded extreme jump boost when equipped.");
    }

    @Override
    public void runArmorEquipEvent(Player player, int level) {
        player.addPotionEffect(new PotionEffect(PotionEffectType.JUMP, Integer.MAX_VALUE, level + 2), true);
        Language.EQUIP_POTION_ENCHANT.send(player,
                str -> str
                        .replace("{effect}", "Jump Boost")
                        .replace("{effect-level}", RomanNumeral.convertToRoman(level))
                        .replace("{enchant}", this.getName())
                        .replace("{enchant-level}", RomanNumeral.convertToRoman(level))
        );
    }

    @Override
    public void runArmorUnEquipEvent(Player player, int level) {
        player.removePotionEffect(PotionEffectType.JUMP);
        Language.UNEQUIP_POTION_ENCHANT.send(player,
                str -> str
                        .replace("{effect}", "Jump Boost")
                        .replace("{enchant}", this.getName())
                        .replace("{enchant-level}", RomanNumeral.convertToRoman(level))
        );
    }
}
