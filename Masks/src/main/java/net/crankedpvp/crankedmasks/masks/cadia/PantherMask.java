package net.crankedpvp.crankedmasks.masks.cadia;

import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.List;

public class PantherMask extends Mask {
    @Override
    public String getName() {
        return "Panther";
    }

    @Override
    public String getDisplayName() {
        return CC.translate("&8&lPanther Mask");
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYTdlMDJiNDI5YzhjZTRmZmZkZWQ4MTkxNjU1NGZkM2RmYmI5MmQxNTc1ZTVmMmU0MWJkNTE1M2I1OGUxOCJ9fX0=";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&8Abilities:",
                "&f ● Immutable to Nitro's Tactical Nuke.",
                "&f ● Absorb damage and release it in bursts periodically"
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&f\"In life, death is not the end. It's",
                "&fmore of a stepping off point. You",
                "&freach out with both hands you are",
                "&fled into a green veld where you can",
                "&frun forever.\"",
                " &7- &7&oT'Challa");
    }

    @Override
    public void onEquip(Player player) {

    }

    @Override
    public void onUnequip(Player player) {

    }
}
