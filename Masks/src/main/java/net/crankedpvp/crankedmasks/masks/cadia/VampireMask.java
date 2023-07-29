package net.crankedpvp.crankedmasks.masks.cadia;

import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.List;

public class VampireMask extends Mask {
    @Override
    public String getName() {
        return "Vampire";
    }

    @Override
    public String getDisplayName() {
        return CC.translate("&4&lVampire Mask");
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOGQ0NDc1NmUwYjRlY2U4ZDc0NjI5NmEzZDVlMjk3ZTE0MTVmNGJhMTc2NDdmZmUyMjgzODUzODNkMTYxYTkifX19";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&4Abilities:",
                "&f ● Immune to Lifesteal",
                "&f ● Increased Lifesteal Proc Chance"
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&f\"When them vamps outside, lil' b****,",
                "&fyou better be ready. \"",
                " &7- &7&oPlayboi Carti");
    }

    @Override
    public void onEquip(Player player) {

    }

    @Override
    public void onUnequip(Player player) {

    }
}
