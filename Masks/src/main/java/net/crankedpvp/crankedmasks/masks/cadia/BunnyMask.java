package net.crankedpvp.crankedmasks.masks.cadia;

import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.List;

public class BunnyMask extends Mask {
    @Override
    public String getName() {
        return "Bunny";
    }

    @Override
    public String getDisplayName() {
        return CC.translate("&d&lBunny Mask");
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTIxNjJkY2VmZmFjOTU3NDI5OGY5N2MyN2E3YWMyMzg2N2NjNTczYTlhMmYxNzg5ZDNkYjc2ZWE0ZDhlZDE1OSJ9fX0=";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&dAbilities:",
                "&f ● Gain a 1.25x Increased Spawner Rate within a chunk"
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&f\"Of course you realize, this means",
                "&fwar\"",
                " &7- &7&oBugs Bunny");
    }

    @Override
    public void onEquip(Player player) {

    }

    @Override
    public void onUnequip(Player player) {

    }
}
