package net.crankedpvp.crankedmasks.masks.cadia;

import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.List;

public class SorcererMask extends Mask {
    @Override
    public String getName() {
        return "Sorcerer";
    }

    @Override
    public String getDisplayName() {
        return CC.translate("&3&lSorcerer Mask");
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjkzMTk1MjU4MjVmMWYzMDcyN2ViOTQwZDNhMDY0MjZiYzRjZWMwN2ZiZDgwYWY1Y2QxNDZlM2ViMzg3OWY2OCJ9fX0=";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&3Abilities:",
                "&f ● Wither and poison damage has a chance to heal the wearer."
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&f\"Healing is not a process enacted by",
                "&fsorcery alone. The patient must fight",
                "&fat least as hard as the physician, if",
                "&fnot much harder.\"",
                " &7- &7&oPaul Krueger");
    }

    @Override
    public void onEquip(Player player) {

    }

    @Override
    public void onUnequip(Player player) {

    }
}
