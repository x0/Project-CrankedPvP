package net.crankedpvp.crankedmasks.masks.cadia;

import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffectType;

import java.util.Arrays;
import java.util.List;

public class ParrotMask extends Mask {
    @Override
    public String getName() {
        return "Parrot";
    }

    @Override
    public String getDisplayName() {
        return CC.translate("&6&lParrot Mask");
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNWRmNGIzNDAxYTRkMDZhZDY2YWM4YjVjNGQxODk2MThhZTYxN2Y5YzE0MzA3MWM4YWMzOWE1NjNjZjRlNDIwOCJ9fX0=";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&6Abilities:",
                "&f ● Permanent Speed III effect",
                "&f ● Rocket Escape III effect"
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&f\"The bird who dares to fall is the",
                "&fbird who learns to fly\"",
                " &7- &7&oA bird");
    }

    @Override
    public void onEquip(Player player) {
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.SPEED, 3, this.getName());
    }

    @Override
    public void onUnequip(Player player) {
        PotionEffectUtils.removePotionEffect(player, this.getName());

    }
}
