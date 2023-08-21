package net.crankedpvp.crankedarmor.bard.effects;

import com.lunarclient.bukkitapi.LunarClientAPI;
import com.lunarclient.bukkitapi.nethandler.client.LCPacketCooldown;
import net.crankedpvp.crankedarmor.bard.BardEffect;
import net.crankedpvp.crankedarmor.bard.BardEffectCooldown;
import net.crankedpvp.crankedutils.utils.*;
import net.crankedpvp.wildpvp.CagePvPPlugin;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffectType;

import java.util.List;
import java.util.concurrent.TimeUnit;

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
            if(PotionEffectUtils.hasPotionEffect(nearbyPlayer, "BardClickedSpeed")) continue;
            if (CagePvPPlugin.getInstance().getWildPvPManager().hasWildPvP(nearbyPlayer)) continue;
            PotionEffectUtils.addPotionEffect(nearbyPlayer, PotionEffectType.SPEED, 4, "BardHeldSpeed", getHeldDuration());
        }
    }

    @Override
    public void runEffectWhenClicked(Player player) {
        LunarClientAPI.getInstance().sendPacket(player, new LCPacketCooldown("bard", TimeUnit.SECONDS.toMillis(this.getCooldown()), Material.GOLD_CHESTPLATE.getId()));
        CooldownUtils.registerCooldown(player, new BardEffectCooldown(this.getCooldown()));
        for(Player nearbyPlayer : PlayerUtils.getNearbyPlayers(player, 10)) {
            if(!FactionUtils.inSameFaction(player, nearbyPlayer)) continue;
            if (CagePvPPlugin.getInstance().getWildPvPManager().hasWildPvP(nearbyPlayer)) continue;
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
