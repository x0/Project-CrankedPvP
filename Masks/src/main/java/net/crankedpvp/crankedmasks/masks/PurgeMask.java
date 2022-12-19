package net.crankedpvp.crankedmasks.masks;

import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.Arrays;
import java.util.List;

public class PurgeMask extends Mask {
    @Override
    public String getName() {
        return "Purge";
    }

    @Override
    public String getDisplayName() {
        return CC.translate("&c&lPurge Mask");
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOGJlNTgwNWViN2M4MjVhZmQxZjMyOTI4ZDY4ODU1YTQzNTIyNjgzYTViMGMyYzhmN2M5M2M1ZDBiOTAzYjhmMSJ9fX0=";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&cAbilities:",
                "&8 ● &c+2.5% Outgoing Damage"

        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&7&oYou're going to Camp Blood, ain't ya?",
                "&7&oYou'll never come back again.",
                "&7&oIt's got a death curse!");
    }

    @Override
    public void onEquip(Player player) {

    }

    @Override
    public void onUnequip(Player player) {

    }

    @Override
    public void onAttack(Player attacker, Entity victim, EntityDamageByEntityEvent event) {
        if(victim instanceof Player) {
            super.getDamageHandler().increaseDamage(2.5, event, "Purge Mask");
        }
    }
}
