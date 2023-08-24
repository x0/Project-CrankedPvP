package net.crankedpvp.crankedarmor.bard.effects;

import com.lunarclient.bukkitapi.LunarClientAPI;
import com.lunarclient.bukkitapi.nethandler.client.LCPacketCooldown;
import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.bard.BardEffect;
import net.crankedpvp.crankedarmor.bard.BardEffectCooldown;
import net.crankedpvp.crankedutils.utils.*;
import net.crankedpvp.wildpvp.CagePvPPlugin;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffectType;

import java.util.List;
import java.util.concurrent.TimeUnit;

public class BlazePowder extends BardEffect {

    private final static int POTION_LEVEL = 5;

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
        return 20;
    }


    @Override
    public void runEffectWhenHeld(List<Player> players) {
        for(Player nearbyPlayer : players) {
            if(PotionEffectUtils.hasPotionEffect(nearbyPlayer, "BardClickedStrength")) continue;
            if (CagePvPPlugin.getInstance().getWildPvPManager().hasWildPvP(nearbyPlayer)) continue;
            CrankedArmor.getInstance().getBardStrengthCache().addPlayerToCache(nearbyPlayer, this.getHeldDuration() * 1000L);
            //PotionEffectUtils.addPotionEffect(nearbyPlayer, PotionEffectType.INCREASE_DAMAGE, 3, "BardHeldStrength", getHeldDuration());
        }
    }

    @Override
    public void runEffectWhenClicked(Player player) {
        LunarClientAPI.getInstance().sendPacket(player, new LCPacketCooldown("bard", TimeUnit.SECONDS.toMillis(this.getCooldown()), Material.GOLD_CHESTPLATE.getId()));
        CooldownUtils.registerCooldown(player, new BardEffectCooldown(this.getCooldown()));
        for(Player nearbyPlayer : PlayerUtils.getNearbyPlayers(player, 10)) {
            if(!FactionUtils.inSameFaction(player, nearbyPlayer)) continue;
            if (CagePvPPlugin.getInstance().getWildPvPManager().hasWildPvP(nearbyPlayer)) continue;
            PotionEffectUtils.addPotionEffect(nearbyPlayer, PotionEffectType.INCREASE_DAMAGE, POTION_LEVEL, "BardClickedStrength", getClickedDuration());
            new ActionBarUtils(CC.translate("&6Bard&8: &cStrength " + RomanNumeral.convertToRoman(POTION_LEVEL) + " &7(" + getClickedDuration() + "s) &8" + Arrow.arrow() + " &7From: &f" + player.getName())).sendToPlayer(nearbyPlayer);
        }
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.INCREASE_DAMAGE, POTION_LEVEL, "BardClickedStrength", getClickedDuration());
        new ActionBarUtils(CC.translate("&6Bard&8: &cStrength " + RomanNumeral.convertToRoman(POTION_LEVEL) + " &7(" + getClickedDuration() + "s) &8" + Arrow.arrow() + " &7From: &f" + player.getName())).sendToPlayer(player);

    }

}
