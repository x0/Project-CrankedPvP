package net.crankedpvp.crankedmasks.masks.cadia;

import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.List;

public class BandageMask extends Mask {
    @Override
    public String getName() {
        return "Bandage";
    }

    @Override
    public String getDisplayName() {
        return CC.translate("&6&lBandage Mask");
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYTY0ZTRiODc0Y2RmN2IyNWFhMmIyODdlMmE3MDYzZDA4MmU2NGY5ZmYxNTEwYzEyMjY5MDUzNDhlMDA1YzNlIn19fQ==";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&6Abilities:",
                "&f ● Immune to Bleed effects."
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&f\"That which does not kill us, makes us",
                "&fstronger\"",
                " &7- &oFriedrich Nietzsche");
    }

    @Override
    public void onEquip(Player player) {

    }

    @Override
    public void onUnequip(Player player) {

    }
}
