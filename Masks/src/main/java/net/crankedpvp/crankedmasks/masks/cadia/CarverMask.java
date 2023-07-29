package net.crankedpvp.crankedmasks.masks.cadia;

import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.List;

public class CarverMask extends Mask {
    @Override
    public String getName() {
        return "Carver";
    }

    @Override
    public String getDisplayName() {
        return CC.translate("&6&lCarver Mask");
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZTM0YTM2NzUyZmYxNjAzNTAwZDJiMDNhMDBlZjc4M2RmZTA5OGRkNGY3N2Q4MmI4MzcwODBiOWUxYzExM2IxZCJ9fX0=";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&6Abilities:",
                "&f ● Immune to Halloweenify."
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&f\"My body is different, I can take your soul\"",
                " &7- &oSleepy Hallow");
    }

    @Override
    public void onEquip(Player player) {

    }

    @Override
    public void onUnequip(Player player) {

    }
}
