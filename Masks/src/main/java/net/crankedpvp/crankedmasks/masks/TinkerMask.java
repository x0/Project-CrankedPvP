package net.crankedpvp.crankedmasks.masks;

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
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZmFhYjJmZDAzN2MzOTk3MTAxYmNmNWNkNDgzODQwNDk0ZmFlMjEzMmViYWY5MjM0MmQ5YmUxZTRiOGI2N2VjIn19fQ==";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&eAbilities:",
                "&8 ● &e1.5x EXP Multiplier"
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&7&oYou can't cheat the game, you can't",
                "&7&ocheat the grind. You get out what you",
                "&7&oput in at the end of the day.");
    }

    @Override
    public void onEquip(Player player) {

    }

    @Override
    public void onUnequip(Player player) {

    }
}
