package net.crankedpvp.crankedarmor.bard.effects;

import net.crankedpvp.crankedarmor.bard.BardEffect;
import net.crankedpvp.crankedutils.utils.*;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffectType;

public class IronIngot extends BardEffect {

    @Override
    public String getName() {
        return "IRON_INGOT";
    }

    @Override
    public int getEnergyCost() {
        return 45;
    }

    @Override
    public int getHeldDuration() {
        return 3;
    }

    @Override
    public int getClickedDuration() {
        return 5;
    }

    @Override
    public int getCooldown() {
        return 30;
    }


    @Override
    public void runEffectWhenHeld(Player player) {
        for(Player nearbyPlayer : PlayerUtils.getNearbyPlayers(player, 10)) {
            if(!FactionUtils.inSameFaction(player, nearbyPlayer)) continue;
            if(PotionEffectUtils.hasPotionEffect(nearbyPlayer, "BardClickedResistance")) continue;
            PotionEffectUtils.addPotionEffect(nearbyPlayer, PotionEffectType.DAMAGE_RESISTANCE, 1, "BardHeldResistance", getHeldDuration());
        }
    }

    @Override
    public void runEffectWhenClicked(Player player) {
        CooldownUtils.registerCooldown(player, new BardEffectCooldown(this.getCooldown()));
        for(Player nearbyPlayer : PlayerUtils.getNearbyPlayers(player, 10)) {
            if(!FactionUtils.inSameFaction(player, nearbyPlayer)) continue;
            PotionEffectUtils.addPotionEffect(nearbyPlayer, PotionEffectType.DAMAGE_RESISTANCE, 3, "BardClickedResistance", getClickedDuration());
            new ActionBarUtils(CC.translate("&6Bard&8: &7Resistance " + RomanNumeral.convertToRoman(3) + " &7(" + getClickedDuration() + "s) &8" + Arrow.arrow() + " &7From: &f" + player.getName())).sendToPlayer(nearbyPlayer);
        }
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.DAMAGE_RESISTANCE, 3, "BardClickedResistance", getClickedDuration());
        new ActionBarUtils(CC.translate("&6Bard&8: &7Resistance " + RomanNumeral.convertToRoman(3) + " &7(" + getClickedDuration() + "s) &8" + Arrow.arrow() + " &7From: &f" + player.getName())).sendToPlayer(player);

    }

}
