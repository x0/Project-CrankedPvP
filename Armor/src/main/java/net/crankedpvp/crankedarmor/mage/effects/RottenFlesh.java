package net.crankedpvp.crankedarmor.mage.effects;

import net.crankedpvp.crankedarmor.mage.MageEffect;
import net.crankedpvp.crankedarmor.mage.MageEffectCooldown;
import net.crankedpvp.crankedutils.utils.*;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffectType;

public class RottenFlesh extends MageEffect {
    private final static int POTION_LEVEL = 2;

    @Override
    public String getName() {
        return "ROTTEN_FLESH";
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
    public void runEffectWhenClicked(Player player) {
        CooldownUtils.registerCooldown(player, new MageEffectCooldown(this.getCooldown()));
        for(Player nearbyPlayer : PlayerUtils.getNearbyPlayers(player, 10)) {
            if(!WorldGuardUtils.canPvPInRegion(nearbyPlayer)) continue;
            if(FactionUtils.inSameFaction(player, nearbyPlayer)) continue;
            PotionEffectUtils.addPotionEffect(nearbyPlayer, PotionEffectType.HUNGER, POTION_LEVEL, "MageClickedHunger", getClickedDuration());
            new ActionBarUtils(CC.translate("&2Mage&8: &eHunger " + RomanNumeral.convertToRoman(POTION_LEVEL) + " &7(" + getClickedDuration() + "s) &8" + Arrow.arrow() + " &7From: &f" + player.getName())).sendToPlayer(nearbyPlayer);
        }

    }
}
