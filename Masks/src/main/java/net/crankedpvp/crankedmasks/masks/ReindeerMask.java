package net.crankedpvp.crankedmasks.masks;

import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffectType;

import java.util.Arrays;
import java.util.List;

public class ReindeerMask extends Mask {
    @Override
    public String getName() {
        return "Reindeer";
    }

    @Override
    public String getDisplayName() {
        return CC.translate("&a&lReindeer Mask");
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZWJkNDZiMzhiMjFiMzQyY2FmOTE3YWQ5Y2E0MmFmYjY4Mzg4YTU1OTFiY2M5YWRlZDFlOGUzNDZlMTg4OTAifX19";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&aAbilities:",
                "&8 ● &aPermanent Speed IV Effect"
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&7&oThe forecast this Christmas",
                "&7&ois cloudy with a chance",
                "&7&oof reindeer buddies.");
    }

    @Override
    public void onEquip(Player player) {
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.SPEED, 4, "ReindeerMask");
    }

    @Override
    public void onUnequip(Player player) {
        PotionEffectUtils.removePotionEffect(player, "ReindeerMask");
    }
}
