package net.crankedpvp.crankedmasks.masks;

import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.List;

public class UnderworldMask extends Mask {
    @Override
    public String getName() {
        return "Underworld";
    }

    @Override
    public String getDisplayName() {
        return CC.translate("&4&lUnderworld Mask");
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTRkNDEyZDhhNmI5NmNkN2FhYTgzMjJlZjc1ZmY1ZjQ0Yzc4ODhjZjMyMjQwYWQ4YzkyM2E1OGNlYTc0MDdhNiJ9fX0=";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&4Abilities:",
                "&8 ● &4+10% Outgoing damage to underworld mobs",
                "&8 ● &4-10% Incoming damage from underworld mobs"
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&7You aim to roam the lands of the underworld",
                "&7without having to look over your shoulder..");
    }

    @Override
    public void onEquip(Player player) {

    }

    @Override
    public void onUnequip(Player player) {

    }
}
