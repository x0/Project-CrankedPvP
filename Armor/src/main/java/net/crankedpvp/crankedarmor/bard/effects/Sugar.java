package net.crankedpvp.crankedarmor.bard.effects;

import net.crankedpvp.crankedarmor.bard.BardEffect;
import net.crankedpvp.crankedutils.utils.*;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffectType;

public class Sugar extends BardEffect {

    @Override
    public String getName() {
        return "SUGAR";
    }

    @Override
    public int getEnergyCost() {
        return 30;
    }

    @Override
    public int getHeldDuration() {
        return 5;
    }

    @Override
    public int getClickedDuration() {
        return 7;
    }

    @Override
    public int getCooldown() {
        return 20;
    }


    @Override
    public void runEffectWhenHeld(Player player) {
        for(Player nearbyPlayer : PlayerUtils.getNearbyPlayers(player, 10)) {
            if(!FactionUtils.inSameFaction(player, nearbyPlayer)) continue;
            if(PotionEffectUtils.hasPotionEffect(nearbyPlayer, "BardClickedSpeed")) continue;
            PotionEffectUtils.addPotionEffect(nearbyPlayer, PotionEffectType.SPEED, 4, "BardHeldSpeed", getHeldDuration());
        }
    }

    @Override
    public void runEffectWhenClicked(Player player) {
        CooldownUtils.registerCooldown(player, new BardEffectCooldown(this.getCooldown()));
        for(Player nearbyPlayer : PlayerUtils.getNearbyPlayers(player, 10)) {
            if(!FactionUtils.inSameFaction(player, nearbyPlayer)) continue;
            int currentLevel = PotionEffectUtils.getPlayerEffectLevel(nearbyPlayer, PotionEffectType.SPEED);
            if(currentLevel < 4) currentLevel = 4;
            currentLevel++;
            PotionEffectUtils.addPotionEffect(nearbyPlayer, PotionEffectType.SPEED, currentLevel, "BardClickedSpeed", getClickedDuration());
            new ActionBarUtils(CC.translate("&6Bard&8: &aSpeed " + RomanNumeral.convertToRoman(currentLevel) + " &7(" + getClickedDuration() + "s) &8" + Arrow.arrow() + " &7From: &f" + player.getName())).sendToPlayer(nearbyPlayer);
        }
        int currentLevel = PotionEffectUtils.getPlayerEffectLevel(player, PotionEffectType.SPEED);
        if(currentLevel < 4) currentLevel = 4;
        currentLevel++;
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.SPEED, currentLevel, "BardClickedSpeed", getClickedDuration());
        new ActionBarUtils(CC.translate("&6Bard&8: &aSpeed " + RomanNumeral.convertToRoman(currentLevel) + " &7(" + getClickedDuration() + "s) &8" + Arrow.arrow() + " &7From: &f" + player.getName())).sendToPlayer(player);

    }

}
