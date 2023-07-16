package net.crankedpvp.crankedmasks.masks;

import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.List;

public class DreamMask extends Mask {
    @Override
    public String getName() {
        return "Dream";
    }

    @Override
    public String getDisplayName() {
        return CC.translate("&d&lDream Mask");
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzg0ODMwNzlkNzAyOWUzNDhlMWJjMmMwN2MzMjIyODBlMTNmM2FhMjlhM2ZhZmViZDdhNGExZmJmYzMwODczMSJ9fX0=";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&dAbilities:",
                "&8 ● &dImmune to (Nightmare) Headless Ability"
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&7The attraction of the future..",
                "&7All men of action are dreamers.");
    }

    @Override
    public void onEquip(Player player) {

    }

    @Override
    public void onUnequip(Player player) {

    }
}
