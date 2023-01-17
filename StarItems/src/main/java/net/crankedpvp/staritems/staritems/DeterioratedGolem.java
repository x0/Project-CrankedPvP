package net.crankedpvp.staritems.staritems;

import net.crankedpvp.crankedutils.utils.*;
import net.crankedpvp.staritems.cooldowns.ShackleAbilityCooldown;
import net.crankedpvp.staritems.struct.ArmorType;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffectType;

import java.util.Arrays;
import java.util.List;

public class DeterioratedGolem extends StarItem {

    private final static double ABILITY_CHANCE = 0.01;
    private final static double ABILITY_DURATION_IN_TICKS = 20;
    private final static int ABILITY_COOLDOWN = 150;

    @Override
    public String getName() {
        return "Deteriorated Golem";
    }

    @Override
    public Material getMaterial() {
        return Material.IRON_BLOCK;
    }

    @Override
    public short getData() {
        return 0;
    }

    @Override
    public String getDisplayName() {
        return "&7&lDeteriorated Golem";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&fThe golem is a piece of art.",
                "&fHowever its strengths are never",
                "&fto be undermined..",
                ""
        );
    }

    @Override
    public List<String> getAbilities() {
        return Arrays.asList(
                "-10% Incoming Damage",
                "Shackle Ability",
                "+35% Critical Strike Modifier"
        );
    }

    @Override
    public ArmorType getArmorType() {
        return ArmorType.HELMET;
    }

    @Override
    public void onIncomingDamage(Player victim, Entity attacker, EntityDamageByEntityEvent event) {
        if(attacker instanceof Player) {
            super.getDamageHandler().reduceDamage(10, event, this.getName());

            if(Math.random() > ABILITY_CHANCE) return;
            if (CooldownUtils.isCooldownActive(victim, "shackleAbility")) return;
            CooldownUtils.registerCooldown(victim, new ShackleAbilityCooldown("shackleAbility", ABILITY_COOLDOWN));

            Player att = (Player) attacker;
            att.setWalkSpeed(0.0F);
            PotionEffectUtils.addPotionEffect(att, PotionEffectType.JUMP, 129, "shackleAbility", 5);
            att.playSound(att.getLocation(), Sound.PISTON_RETRACT, 2.0F, 3.0F);
            TitleUtils.sendTitle(att, CC.translate("&7&l* SHACKLED *"), CC.translate("&fYou have been shackled in place"), 1, 2, 1);
            Bukkit.getScheduler().runTaskLater(super.getStarItemsPlugin(), () -> att.setWalkSpeed(0.2F), (long) ABILITY_DURATION_IN_TICKS );
        }
    }

    @Override
    public void onOutgoingDamage(Player attacker, Entity victim, EntityDamageByEntityEvent event) {
        if(victim instanceof Player) {
            if(!PVPUtils.isCritical(attacker)) return;
            super.getDamageHandler().increaseDamage(10, event, this.getName() + " Critical");
        }
    }
}
