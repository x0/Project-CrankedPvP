package net.crankedpvp.crankedarmor.bard.effects;

import net.crankedpvp.crankedarmor.bard.BardEffect;
import net.crankedpvp.crankedutils.utils.*;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffectType;

public class BlazePowder extends BardEffect {

    @Override
    public String getName() {
        return "BLAZE_POWDER";
    }

    @Override
    public int getEnergyCost() {
        return 45;
    }

    @Override
    public int getHeldDuration() {
        return 7;
    }

    @Override
    public int getClickedDuration() {
        return 7;
    }

    @Override
    public int getCooldown() {
        return 30;
    }


    @Override
    public void runEffectWhenHeld(Player player) {
        for(Player nearbyPlayer : PlayerUtils.getNearbyPlayers(player, 10)) {
            if(!FactionUtils.inSameFaction(player, nearbyPlayer)) continue;
            if(PotionEffectUtils.hasPotionEffect(nearbyPlayer, "BardClickedStrength")) continue;
            PotionEffectUtils.addPotionEffect(nearbyPlayer, PotionEffectType.INCREASE_DAMAGE, 2, "BardHeldStrength", getHeldDuration());
        }
    }

    @Override
    public void runEffectWhenClicked(Player player) {
        CooldownUtils.registerCooldown(player, new BardEffectCooldown(this.getCooldown()));
        for(Player nearbyPlayer : PlayerUtils.getNearbyPlayers(player, 10)) {
            if(!FactionUtils.inSameFaction(player, nearbyPlayer)) continue;
            int currentLevel = PotionEffectUtils.getPlayerEffectLevel(nearbyPlayer, PotionEffectType.INCREASE_DAMAGE);
            if(currentLevel < 3) currentLevel = 3;
            currentLevel = currentLevel + 1;
            PotionEffectUtils.addPotionEffect(nearbyPlayer, PotionEffectType.INCREASE_DAMAGE, currentLevel, "BardClickedStrength", getClickedDuration());
            new ActionBarUtils(CC.translate("&6Bard&8: &cStrength " + RomanNumeral.convertToRoman(currentLevel) + " &7(" + getClickedDuration() + "s) &8" + Arrow.arrow() + " &7From: &f" + player.getName())).sendToPlayer(nearbyPlayer);
        }
        int currentLevel = PotionEffectUtils.getPlayerEffectLevel(player, PotionEffectType.INCREASE_DAMAGE);
        if(currentLevel < 3) currentLevel = 3;
        currentLevel = currentLevel + 1;
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.INCREASE_DAMAGE, currentLevel, "BardClickedStrength", getClickedDuration());
        new ActionBarUtils(CC.translate("&6Bard&8: &cStrength " + RomanNumeral.convertToRoman(currentLevel) + " &7(" + getClickedDuration() + "s) &8" + Arrow.arrow() + " &7From: &f" + player.getName())).sendToPlayer(player);

    }

}
