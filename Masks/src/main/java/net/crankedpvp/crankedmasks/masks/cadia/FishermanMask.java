package net.crankedpvp.crankedmasks.masks.cadia;

import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.Arrays;
import java.util.List;

public class FishermanMask extends Mask {
    @Override
    public String getName() {
        return "Fisherman";
    }

    @Override
    public String getDisplayName() {
        return CC.translate("&e&lFisherman Mask");
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDgwNGU0MmVjOWIwN2ZjZTFjZTAwNThiNzhkZjU3NjNmNmU0MTBkOWNlODJlZjFlYmI5NTk3YTE1MmI2ZDRjOCJ9fX0=";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&eAbilities:",
                "&f ● Immune to being attacked by a fishing rod.",
                "&f ● Enjoy a 5% damage reduction."
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&f\"Not a scam. It's called fishing, not",
                "&fphishing.\"",
                " &7- &oFishing Businessman");
    }

    @Override
    public void onAttacked(Player victim, Entity attacker, EntityDamageByEntityEvent event) {
        if(attacker instanceof Player) {
            super.getDamageHandler().reduceDamage(5, event, this.getName());
        }
    }

    @Override
    public void onEquip(Player player) {

    }

    @Override
    public void onUnequip(Player player) {

    }
}
