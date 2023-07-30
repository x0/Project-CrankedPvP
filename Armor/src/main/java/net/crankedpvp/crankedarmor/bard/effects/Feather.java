package net.crankedpvp.crankedarmor.bard.effects;


import net.crankedpvp.crankedarmor.bard.BardEffect;
import net.crankedpvp.crankedutils.utils.*;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffectType;

public class Feather extends BardEffect {

    @Override
    public String getName() {
        return "FEATHER";
    }

    @Override
    public int getEnergyCost() {
        return 25;
    }

    @Override
    public int getHeldDuration() {
        return 4;
    }

    @Override
    public int getClickedDuration() {
        return 7;
    }

    @Override
    public int getCooldown() {
        return 10;
    }


    @Override
    public void runEffectWhenHeld(Player player) {
        for(Player nearbyPlayer : PlayerUtils.getNearbyPlayers(player, 10)) {
            if(!FactionUtils.inSameFaction(player, nearbyPlayer)) continue;
            if(PotionEffectUtils.hasPotionEffect(nearbyPlayer, "BardClickedJump")) continue;
            PotionEffectUtils.addPotionEffect(nearbyPlayer, PotionEffectType.JUMP, 2, "BardHeldJump", getHeldDuration());
        }
    }

    @Override
    public void runEffectWhenClicked(Player player) {
        CooldownUtils.registerCooldown(player, new BardEffectCooldown(this.getCooldown()));
        for(Player nearbyPlayer : PlayerUtils.getNearbyPlayers(player, 10)) {
            if(!FactionUtils.inSameFaction(player, nearbyPlayer)) continue;
            int currentLevel = PotionEffectUtils.getPlayerEffectLevel(nearbyPlayer, PotionEffectType.JUMP);
            if(currentLevel < 2) currentLevel = 2;
            currentLevel++;
            PotionEffectUtils.addPotionEffect(nearbyPlayer, PotionEffectType.JUMP, currentLevel, "BardClickedJump", getClickedDuration());
            new ActionBarUtils(CC.translate("&6Bard&8: &bJump " + RomanNumeral.convertToRoman(currentLevel) + " &7(" + getClickedDuration() + "s) &8" + Arrow.arrow() + " &7From: &f" + player.getName())).sendToPlayer(nearbyPlayer);
        }
        int currentLevel = PotionEffectUtils.getPlayerEffectLevel(player, PotionEffectType.JUMP);
        if(currentLevel < 2) currentLevel = 2;
        currentLevel++;
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.JUMP, currentLevel, "BardClickedSpeed", getClickedDuration());
        new ActionBarUtils(CC.translate("&6Bard&8: &bJump " + RomanNumeral.convertToRoman(currentLevel) + " &7(" + getClickedDuration() + "s) &8" + Arrow.arrow() + " &7From: &f" + player.getName())).sendToPlayer(player);

    }

}
