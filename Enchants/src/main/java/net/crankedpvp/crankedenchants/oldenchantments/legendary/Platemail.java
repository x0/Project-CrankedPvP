package net.crankedpvp.crankedenchants.oldenchantments.legendary;

import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorEquipEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.Player;

public class Platemail extends ArmorEquipEventEnchant {

    public Platemail() {
        super("Platemail", EnchantTier.LEGENDARY, false, 2, GearType.ARMOR, "This enchant is currently disabled");
        //"Gain damage resistance at the tradeoff", "of slowness."
    }

    @Override
    public void runArmorEquipEvent(Player player, int level) {

    }

    @Override
    public void runArmorUnEquipEvent(Player player, int level) {

    }
    /*

    @Override
    public void runArmorEquipEvent(Player player, int level) {
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.DAMAGE_RESISTANCE, level, "PlatemailEnchantRes");
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.SLOW, level, "PlatemailEnchantSlow");

        Language.EQUIP_POTION_ENCHANT.send(player,
                str -> str
                        .replace("{effect}", "Resistance")
                        .replace("{effect-level}", RomanNumeral.convertToRoman(level))
                        .replace("{enchant}", this.getName())
                        .replace("{enchant-level}", RomanNumeral.convertToRoman(level))
        );
        Language.EQUIP_POTION_ENCHANT.send(player,
                str -> str
                        .replace("{effect}", "Slowness")
                        .replace("{effect-level}", RomanNumeral.convertToRoman(level))
                        .replace("{enchant}", this.getName())
                        .replace("{enchant-level}", RomanNumeral.convertToRoman(level))
        );
    }

    @Override
    public void runArmorUnEquipEvent(Player player, int level) {
        PotionEffectUtils.removePotionEffect(player, "PlatemailEnchantRes");
        PotionEffectUtils.removePotionEffect(player, "PlatemailEnchantSlow");

        player.removePotionEffect(PotionEffectType.SLOW);
        Language.UNEQUIP_POTION_ENCHANT.send(player,
                str -> str
                        .replace("{effect}", "Resistance")
                        .replace("{enchant}", this.getName())
                        .replace("{enchant-level}", RomanNumeral.convertToRoman(level))
        );
        Language.UNEQUIP_POTION_ENCHANT.send(player,
                str -> str
                        .replace("{effect}", "Slowness")
                        .replace("{enchant}", this.getName())
                        .replace("{enchant-level}", RomanNumeral.convertToRoman(level))
        );
    }

     */
}
