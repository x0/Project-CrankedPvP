package net.crankedpvp.crankedmasks.masks;

import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffectType;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class WitchMask extends Mask {
    @Override
    public String getName() {
        return "Witch";
    }

    @Override
    public String getDisplayName() {
        return CC.translate("&d&lWitch Mask");
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjEwMDVlY2I2OGIzZGY3MThlNzQwYjk5NGE2M2I4ODM2NDk0YTQ5OTJkMzYzZWEzODAxYzM5YjZhZTM2N2M2OCJ9fX0=";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&dAbilities:",
                "&8 ● &dChance to give enemies potion debuffs",
                "&8 ● &dEnemy debuffs have a chance to heal you"

        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&7Those who don't believe in magic,",
                "&7will never find it..");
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
            if(ThreadLocalRandom.current().nextInt(201) == 1) {
                Player victimPlayer = (Player) victim;
                PotionEffectUtils.addPotionEffect(victimPlayer, PotionEffectType.SLOW, 1, "Witch Mask", 5);
                PotionEffectUtils.addPotionEffect(victimPlayer, PotionEffectType.SLOW_DIGGING, 1, "Witch Mask", 5);
                PotionEffectUtils.addPotionEffect(victimPlayer, PotionEffectType.WITHER, 1, "Witch Mask", 5);
            }
        }
    }
}
