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
    public void runEffectWhenHeld(List<Player> players) {
        for(Player nearbyPlayer : players) {
            if(PotionEffectUtils.hasPotionEffect(nearbyPlayer, "BardClickedJump")) continue;
            if (CagePvPPlugin.getInstance().getWildPvPManager().hasWildPvP(nearbyPlayer)) continue;
            PotionEffectUtils.addPotionEffect(nearbyPlayer, PotionEffectType.JUMP, 2, "BardHeldJump", getHeldDuration());
        }
    }

    @Override
    public void runEffectWhenClicked(Player player) {
        LunarClientAPI.getInstance().sendPacket(player, new LCPacketCooldown("bard", TimeUnit.SECONDS.toMillis(this.getCooldown()), Material.GOLD_CHESTPLATE.getId()));
        CooldownUtils.registerCooldown(player, new BardEffectCooldown(this.getCooldown()));
        for(Player nearbyPlayer : PlayerUtils.getNearbyPlayers(player, 10)) {
            if(!FactionUtils.inSameFaction(player, nearbyPlayer)) continue;
            if (CagePvPPlugin.getInstance().getWildPvPManager().hasWildPvP(nearbyPlayer)) continue;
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
