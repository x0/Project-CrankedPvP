package net.crankedpvp.crankedmasks.masks.cadia;

import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.List;

public class DavyJonesMask extends Mask {
    @Override
    public String getName() {
        return "Davy Jones";
    }

    @Override
    public String getDisplayName() {
        return CC.translate("&5&lDavy Jones Mask");
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYTU2ZWM3MGYwNDQxYzdkMWYwM2ZjOTcwOWZkZjcwZTU1OGY3ZDJlYzE5MWQzNzMwYjhjMDYyMWJlZjg5OWVkZSJ9fX0=";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&5Abilities:",
                "&f ● 33% Chance to negate Holy White Scrolls"
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&f\"Are you prepared for what comes after",
                "&fdeath?\"",
                " &7- &oDavy Jones");
    }

    @Override
    public void onEquip(Player player) {

    }

    @Override
    public void onUnequip(Player player) {

    }
}
