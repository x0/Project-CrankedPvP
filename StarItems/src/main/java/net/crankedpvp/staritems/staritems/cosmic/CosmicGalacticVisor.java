package net.crankedpvp.staritems.staritems.cosmic;

import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.CrankedArmorAPI;
import net.crankedpvp.crankedutils.utils.CC;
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
import java.util.Objects;

public class CosmicGalacticVisor extends StarItem {
    @Override
    public String getName() {
        return "Galactic Visor";
    }

    @Override
    public Material getHeldMaterial() {
        return Material.STAINED_GLASS;
    }

    @Override
    public Material getVisualMaterial() {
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
    public ArmorType getArmorType() {
        return ArmorType.HELMET;
    }

    @Override
    public void onIncomingDamage(Player victim, Entity attacker, EntityDamageByEntityEvent event) {
        if(attacker instanceof Player) {
            if (event.isCancelled()) return;
            if(victim.getHealth() < 5) {
                if(Math.random() > 0.2) return;
                Player attackingPlayer = (Player) attacker;
                if(CooldownUtils.isCooldownActive(victim, "PhoenixAbility")) return;
                CooldownUtils.registerCooldown(victim, new PhoenixAbilityCooldown("PhoenixAbility", 120));
                if(Objects.equals(CrankedArmorAPI.getCurrentArmorSet(attackingPlayer), CrankedArmor.getInstance().getArmorSetRegister().getArmorSetFromID("draco"))) {
                    victim.sendMessage(CC.translate("&5&lGalactic Visor &8➥ &cYour phoenix ability has been &nblocked&r &cby " + attackingPlayer.getName() + "'s draco set"));
                    victim.playSound(victim.getLocation(), Sound.ANVIL_BREAK, 1.0F, 1.0F);
                    attackingPlayer.sendMessage(CC.translate("&c&lDraco &8➥ &eYour draco set has &c&lBLOCKED &e" + victim.getName() + "'s phoenix ability"));
                    return;
                }
                if(StarItemsAPI.playerHasStarItemInCache(attackingPlayer)) {
                    if(StarItemsAPI.getStarItemFromCache(attackingPlayer).contains(super.getStarItemsPlugin().getStarItemManager().getStarItemFromID("blackoutblindfold"))) {
                        if(Math.random() < 0.5) {
                            victim.sendMessage(CC.translate("&5&lGalactic Visor &8➥ &cYour phoenix ability has been &nblocked&r &cby " + attackingPlayer.getName() + "'s blackout blindfold"));
                            victim.playSound(victim.getLocation(), Sound.ANVIL_BREAK, 1.0F, 1.0F);
                            return;
                        }
                    }
                }
                victim.setHealth(victim.getMaxHealth());
                victim.sendMessage(CC.translate("&5&lGalactic Visor &8➥ &eYour phoenix ability has &a&lHEALED &eyou to full health"));
                victim.playSound(victim.getLocation(), Sound.GHAST_DEATH, 1.0F, 1.0F);
            }
        }
    }
}
