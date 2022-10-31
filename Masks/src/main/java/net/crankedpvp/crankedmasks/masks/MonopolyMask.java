package net.crankedpvp.crankedmasks.masks;

import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.List;

public class MonopolyMask extends Mask {
    @Override
    public String getName() {
        return "Monopoly";
    }

    @Override
    public String getDisplayName() {
        return CC.translate("&b&lMonopoly Mask");
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYTExOThkYTBhOTg4NWJjM2I1OGMyNzg2MGQ0Mjc0MTQwOTllOGI0OTViYTkyYTU5MjFlZDVkNGUyN2E4YzMwZCJ9fX0=";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&bAbilities:",
                "&8 ● &b33% Holy White Scroll negation"
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&7The mask of a man who has it all,",
                "&7a truly powerful entity to contest with");
    }

    @Override
    public void onEquip(Player player) {

    }

    @Override
    public void onUnequip(Player player) {

    }
}
