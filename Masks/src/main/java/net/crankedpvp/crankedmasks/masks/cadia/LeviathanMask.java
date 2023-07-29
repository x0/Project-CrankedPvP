package net.crankedpvp.crankedmasks.masks.cadia;

import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.List;

public class LeviathanMask extends Mask {
    @Override
    public String getName() {
        return "Leviathan";
    }

    @Override
    public String getDisplayName() {
        return CC.translate("&3&lLeviathan Mask");
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDIzOGYxYzM0OGQ4ZDNlOTJiYTk5YmM4NTUxNDVmOWZkODM3ZWVlN2E0NjA1OWYxYThjNjE1Mjk0Mjg5YzkzMiJ9fX0=";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&3Abilities:",
                "&8 ● &3Immune to enemy kraken pet"

        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&7&oA primordial sea serpent",
                "&7&othat harnesses the power of",
                "&7&othe kraken so that it cannot",
                "&7&obe used to destroy you");
    }

    @Override
    public void onEquip(Player player) {

    }

    @Override
    public void onUnequip(Player player) {

    }
}
