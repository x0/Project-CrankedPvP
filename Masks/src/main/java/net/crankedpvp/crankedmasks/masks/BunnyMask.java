package net.crankedpvp.crankedmasks.masks;

import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffectType;

import java.util.Arrays;
import java.util.List;

public class BunnyMask extends Mask {
    @Override
    public String getName() {
        return "Bunny";
    }

    @Override
    public String getDisplayName() {
        return CC.translate("&d&lBunny Mask");
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTIxNjJkY2VmZmFjOTU3NDI5OGY5N2MyN2E3YWMyMzg2N2NjNTczYTlhMmYxNzg5ZDNkYjc2ZWE0ZDhlZDE1OSJ9fX0=";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&dAbilities:",
                "&8 ● &dPermanent Jump Boost III Effect"
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&7&oHippity Hoppity your set is",
                "&7&onow my property.. thanks.",
                " &7- &7&oBugs Bunny");
    }

    @Override
    public void onEquip(Player player) {
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.JUMP, 2, "BunnyMask");
    }

    @Override
    public void onUnequip(Player player) {
        PotionEffectUtils.removePotionEffect(player, "BunnyMask");
    }
}
