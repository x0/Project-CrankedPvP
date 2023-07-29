package net.crankedpvp.crankedmasks.masks.cadia;

import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.Arrays;
import java.util.List;

public class ZoidMask extends Mask {
    @Override
    public String getName() {
        return "Zoid";
    }

    @Override
    public String getDisplayName() {
        return CC.translate("&5&lZoid Mask");
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZTU4MjZiYTUwMTVkNjE2NjM0YjYyYmQxZGM2MWZhOTJlMTIxZDQ1MzIyNmQ4ZDc4MGVlMjFhMTg0MWE2ZDdjMyJ9fX0=";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&5Abilities:",
                "&f ● Immune to the Exotic Bone.",
                "&f ● Enjoy a 2.5% damage reduction."
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&fThis mask will make you a king against",
                "&fthose who consider themselves hardcore.",
                "&5&oViper Nest"
        );
    }

    @Override
    public void onAttacked(Player victim, Entity attacker, EntityDamageByEntityEvent event) {
        if(attacker instanceof Player) {
            super.getDamageHandler().reduceDamage(2.5, event, this.getName());
        }
    }

    @Override
    public void onEquip(Player player) {

    }

    @Override
    public void onUnequip(Player player) {

    }
}
