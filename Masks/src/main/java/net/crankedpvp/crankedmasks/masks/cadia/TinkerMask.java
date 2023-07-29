package net.crankedpvp.crankedmasks.masks.cadia;

import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.List;

public class TinkerMask extends Mask {
    @Override
    public String getName() {
        return "Tinker";
    }

    @Override
    public String getDisplayName() {
        return CC.translate("&e&lTinker Mask");
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYTdlMDJiNDI5YzhjZTRmZmZkZWQ4MTkxNjU1NGZkM2RmYmI5MmQxNTc1ZTVmMmU0MWJkNTE1M2I1OGUxOCJ9fX0=";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&eAbilities:",
                "&f ● Receive up to a a 1.45x XP Multiplier."
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&f\"You can't cheat the game. You can't",
                "&fcheat the grind. You get out what you",
                "&fput in at the end of the day\"",
                " &7- &7&oDaBaby");
    }

    @Override
    public void onEquip(Player player) {

    }

    @Override
    public void onUnequip(Player player) {

    }
}
