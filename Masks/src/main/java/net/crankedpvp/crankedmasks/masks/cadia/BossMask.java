package net.crankedpvp.crankedmasks.masks.cadia;

import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.List;

public class BossMask extends Mask {
    @Override
    public String getName() {
        return "Boss";
    }

    @Override
    public String getDisplayName() {
        return CC.translate("&6&lBoss Mask");
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNDRiOTc4ZTM0YTAyN2VhYzE2Mzc2NDQ4YWY2NmY5MDVkYzAwN2NjOGZhYjFlM2E0MzM4ODVlOTJhZmUzOGY3NSJ9fX0=";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&6Abilities:",
                "&8 ● &6+15% Outgoing damage to bosses",
                "&8 ● &6-20% Incoming damage to bosses"
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&7A seasoned monster hunter, you pride",
                "&7yourself on your boss slaying record.");
    }

    @Override
    public void onEquip(Player player) {

    }

    @Override
    public void onUnequip(Player player) {

    }
}
