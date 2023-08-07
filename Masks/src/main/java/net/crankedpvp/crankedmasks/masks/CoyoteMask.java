package net.crankedpvp.crankedmasks.masks;



import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.List;

public class CoyoteMask extends Mask {
    @Override
    public String getName() {
        return "Coyote";
    }

    @Override
    public String getDisplayName() {
        return CC.translate("&6&lCoyote Mask");
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvY2Q4NTZhNWM0MGU4ZTcyMDY0ZmQ5YmVmOGVjOTBhODZlZTEzMGE0ZGE0YmVlYWJkYmRiNjM0YjcyMmJjYjBiYSJ9fX0=";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&6Abilities:",
                "&8 ● &6Immune to cactus"
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&7&oThe coyote hunts its prey in",
                "&7&ostyle, a silent predator..");
    }

    @Override
    public void onEquip(Player player) {
    }

    @Override
    public void onUnequip(Player player) {
    }
}
