package net.crankedpvp.staritems.staritems;

import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.staritems.struct.ArmorType;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffectType;

import java.util.Arrays;
import java.util.List;

public class BlackoutBlindfold extends StarItem {
    @Override
    public String getName() {
        return "Blackout Blindfold";
    }

    @Override
    public Material getHeldMaterial() {
        return Material.IRON_PLATE;
    }

    @Override
    public Material getVisualMaterial() {
        return Material.IRON_PLATE;
    }

    @Override
    public short getData() {
        return 0;
    }

    @Override
    public String getDisplayName() {
        return "&c&lBlackout Blindfold";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&fA pitch-black blindfold that",
                "&fenlightens your body",
                ""
        );
    }

    @Override
    public List<String> getAbilities() {
        return Arrays.asList(
                "Immune to blindness",
                "+2 seconds increased silence duration",
                "10% Chance to block solar ability"
        );
    }

    @Override
    public ArmorType getArmorType() {
        return ArmorType.HELMET;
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
