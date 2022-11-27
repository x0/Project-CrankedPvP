package net.crankedpvp.staritems.staritems;

import com.massivecraft.factions.util.CC;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import net.crankedpvp.staritems.StarItemsAPI;
import net.crankedpvp.staritems.cooldowns.PhoenixAbilityCooldown;
import net.crankedpvp.staritems.struct.ArmorType;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.Arrays;
import java.util.List;

public class GalacticVisor extends StarItem {
    @Override
    public String getName() {
        return "Galactic Visor";
    }

    @Override
    public Material getMaterial() {
        return Material.STAINED_GLASS;
    }

    @Override
    public short getData() {
        return 2;
    }

    @Override
    public String getDisplayName() {
        return "&5&lGalactic Visor";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&fBecome one with space, this visor",
                "&fguides you through the cosmoverse.",
                ""
        );
    }

    @Override
    public List<String> getAbilities() {
        return Arrays.asList("75% Holy White Scroll Negation", "Phoenix Ability");
    }

    @Override
    public List<ArmorType> getArmorTypes() {
        return Arrays.asList(
                ArmorType.HELMET
        );
    }

    @Override
    public void onIncomingDamage(Player victim, Entity attacker, EntityDamageByEntityEvent event) {
        if(attacker instanceof Player) {
            if(victim.getHealth() < 5) {
                if(Math.random() > 0.03) return;
                if(CooldownUtils.isCooldownActive(victim, "PhoenixAbility")) return;
                CooldownUtils.registerCooldown(victim, new PhoenixAbilityCooldown("PhoenixAbility", 120));
                Player attackingPlayer = (Player)attacker;
                if(StarItemsAPI.playerHasStarItemInCache(attackingPlayer)) {
                    if(StarItemsAPI.getStarItemFromCache(attackingPlayer).contains(super.getStarItemsPlugin().getStarItemManager().getStarItemFromID("modernblindfold"))) {
                        victim.sendMessage(CC.translate("&5&lGalactic Visor &8➥ &cYour phoenix ability has been &nblocked&r &cby " + attackingPlayer.getName() + "'s modern blindfold"));
                        victim.playSound(victim.getLocation(), Sound.ANVIL_BREAK, 1.0F, 1.0F);
                        return;
                    }
                }
                victim.setHealth(victim.getMaxHealth());
                victim.sendMessage(CC.translate("&5&lGalactic Visor &8➥ &eYour phoenix ability has &a&lHEALED &eyou to full health"));
                victim.playSound(victim.getLocation(), Sound.GHAST_DEATH, 1.0F, 1.0F);
            }
        }
    }
}
