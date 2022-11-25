package net.crankedpvp.staritems.staritems;

import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.staritems.struct.ArmorType;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffectType;

import java.util.Arrays;
import java.util.List;

public class ModernBlindfold extends StarItem {
    @Override
    public String getName() {
        return "Modern Blindfold";
    }

    @Override
    public Material getMaterial() {
        return Material.IRON_PLATE;
    }

    @Override
    public short getData() {
        return 0;
    }

    @Override
    public String getDisplayName() {
        return "&6&lModern Blindfold";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&fA modernised blindfold that",
                "&fallows you to see through it",
                ""
        );
    }

    @Override
    public List<String> getAbilities() {
        return Arrays.asList(
                "Immune to blindness",
                "+2 seconds increased silence duration",
                "-5% Incoming damage from enemies",
                "Permanent Speed IV effect",
                "10% Chance to block solar ability"
        );
    }

    @Override
    public List<ArmorType> getArmorTypes() {
        return Arrays.asList(
                ArmorType.HELMET
        );
    }


    @Override
    public void onEquip(Player player) {
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.SPEED, 4, "ModernBlindfold");
    }

    @Override
    public void onUnequip(Player player) {
        PotionEffectUtils.removePotionEffect(player, "ModernBlindfold");
    }
}
