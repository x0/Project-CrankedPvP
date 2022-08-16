package net.crankedpvp.crankedmasks.masks;

import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.List;

public class ZeusMask extends Mask {
    @Override
    public String getName() {
        return "Zeus";
    }

    @Override
    public String getDisplayName() {
        return CC.translate("&b&lZeus Mask");
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZGNkOWRkZjRmYjllMjVlNjJkMmU5ODU5NWQ1MTY4ZGUyYjMzNjdiYTc4ZjM2OTdiZTFjNDc5ZjM1MTAyYWQ3NiJ9fX0=";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&bAbilities:",
                "&8 ● &bImmune to Nature Warth"
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&7&oLord Zeus, erm. Uncle, please",
                "&7&oaccept this offering from me",
                "&7&oand all my gratitude.");
    }

    @Override
    public void onEquip(Player player) {

    }

    @Override
    public void onUnequip(Player player) {

    }
}
