package net.crankedpvp.staritems.staritems;

import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.staritems.struct.ArmorType;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffectType;

import java.util.Arrays;
import java.util.List;

public class RustyBlindfold extends StarItem {
    @Override
    public String getName() {
        return "Rusty Blindfold";
    }

    @Override
    public Material getMaterial() {
        return Material.GOLD_PLATE;
    }

    @Override
    public short getData() {
        return 0;
    }

    @Override
    public String getDisplayName() {
        return "&6&lRusty Blindfold";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&fAlthough this blindfold is old..",
                "&fit comes with a great opportunity",
                ""
        );
    }

    @Override
    public List<String> getAbilities() {
        return Arrays.asList(
                "Permanent Speed IV effect",
                "15% Chance to negate enemy holy white scrolls",
                "+10% Outgoing damage to enemy players",
                "Chance to land a double strike while blinded",
                "Increased dodge chance"
        );
    }

    @Override
    public List<ArmorType> getArmorTypes() {
        return Arrays.asList(
                ArmorType.HELMET
        );
    }

    @Override
    public void onOutgoingDamage(Player attacker, Entity victim, EntityDamageByEntityEvent event) {
        if(victim instanceof Player) {
            super.getDamageHandler().increaseDamage(10, event, this.getName());
            if(Math.random() < 0.02 && attacker.hasPotionEffect(PotionEffectType.BLINDNESS)) {
                super.getDamageHandler().increaseDamage(25, event, this.getName() + " Blind Strike");
            }
        }
    }

    public void onEquip(Player player) {
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.SPEED, 4, "RustyBlindfold");
    }

    public void onUnequip(Player player) {
        PotionEffectUtils.removePotionEffect(player, "RustyBlindfold");
    }
}
