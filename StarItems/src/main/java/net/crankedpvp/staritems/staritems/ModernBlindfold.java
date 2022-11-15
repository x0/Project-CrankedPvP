package net.crankedpvp.staritems.staritems;

import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffectType;

import java.util.Arrays;
import java.util.List;

public class ModernBlindfold extends StarItem {
    @Override
    public String getName() {
        return "Modern Blindfold";
    }

    @Override
    public Material getMaterial() {
        return Material.IRON_PLATE;
    }

    @Override
    public short getData() {
        return 0;
    }

    @Override
    public String getDisplayName() {
        return "&6&lModern Blindfold";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&fA modernised blindfold that",
                "&fallows you to see through it",
                ""
        );
    }

    @Override
    public List<String> getAbilities() {
        return Arrays.asList(
                "Immune to blindness",
                "Increased outgoing silence time",
                "10% Chance to negate enemy holy white scrolls",
                "Permanent Speed IV effect",
                "10% Chance to block solar ability"
        );
    }

    @Override
    public void onOutgoingDamage(Player attacker, Entity victim, EntityDamageByEntityEvent event) {
        if(victim instanceof Player) {
        }
    }

    public void onEquip(Player player) {
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.SPEED, 4, "ModernBlindfold");
    }

    public void onUnequip(Player player) {
        PotionEffectUtils.removePotionEffect(player, "ModernBlindfold");
    }
}
