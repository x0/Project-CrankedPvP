package net.crankedpvp.crankedmasks.masks.cadia;

import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.List;

public class GhostMask extends Mask {
    @Override
    public String getName() {
        return "Ghost";
    }

    @Override
    public String getDisplayName() {
        return CC.translate("&9&lGhost Mask");
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTgxOTc3OTE4YTExODBlMGRlYzg3OWU2YmNkMWFhMzk0OTQ5NzdiYjkxM2JlMmFiMDFhZmYxZGIxZmE0In19fQ==";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&9Abilities:",
                "&f ● Immune to /invsee."
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&f\"A lot of hard work is hidden behind",
                "&fnice things.\"",
                " &7- &7&oRalph Lauren");
    }

    @Override
    public void onEquip(Player player) {

    }

    @Override
    public void onUnequip(Player player) {

    }
}
