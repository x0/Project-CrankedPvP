package net.crankedpvp.staritems.staritems.cosmic;

import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.staritems.struct.ArmorType;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffectType;

import java.util.Arrays;
import java.util.List;

public class CosmicHermesBoots extends StarItem {
    @Override
    public String getName() {
        return "Hermes Boots";
    }

    @Override
    public Material getHeldMaterial() {
        return Material.DIAMOND_BOOTS;
    }

    @Override
    public Material getVisualMaterial() {
        return Material.DIAMOND_BOOTS;
    }

    @Override
    public short getData() {
        return 0;
    }

    @Override
    public String getDisplayName() {
        return "&6&lHermes Boots";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&fAn underdeveloped pair of boots",
                "&fwhich allow for faster, cleaner",
                "&fmovement throughout the warzone",
                ""
        );
    }

    @Override
    public List<String> getAbilities() {
        return Arrays.asList("Permanent Speed IV Effect");
    }

    @Override
    public ArmorType getArmorType() {
        return ArmorType.BOOTS;
    }

    public void onEquip(Player player) {
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.SPEED, 4, "Hermes Boots");
    }

    public void onUnequip(Player player) {
        PotionEffectUtils.removePotionEffect(player, "Hermes Boots");
    }

}
