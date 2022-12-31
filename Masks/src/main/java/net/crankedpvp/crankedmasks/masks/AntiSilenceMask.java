package net.crankedpvp.crankedmasks.masks;

import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.List;

public class AntiSilenceMask extends Mask {
    @Override
    public String getName() {
        return "Anti Silence";
    }

    @Override
    public String getDisplayName() {
        return CC.translate("&f&lAnti-Silence Mask");
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTdhNTljNGVmNmIxYjM3ZWIxMzFkMzU2MWQzZTg0MDJiYTM4YWQ4NGQ2NmQ0ZWIyN2Q1MDdlZGM4OGJiZjcifX19";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&fAbilities:",
                "&8 ● &f-1s Incoming Silence Duration",
                "&8 ● &f+10% Chance to block silence"
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&7It has learned to defend itself, slowly.",
                "&7Removing time of feeling vulnerable is key.");
    }

    @Override
    public void onEquip(Player player) {

    }

    @Override
    public void onUnequip(Player player) {

    }
}
