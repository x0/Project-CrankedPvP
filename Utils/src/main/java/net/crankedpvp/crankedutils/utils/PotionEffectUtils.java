package net.crankedpvp.crankedutils.utils;

import lombok.Getter;
import net.crankedpvp.crankedutils.CrankedUtils;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public final class PotionEffectUtils {

    private PotionEffectUtils() {

    }

    @Getter
    private static final Set<PotionEffectType> debuffsList = new HashSet<>(Arrays.asList(
    PotionEffectType.BLINDNESS,
    PotionEffectType.CONFUSION,
    PotionEffectType.HARM,
    PotionEffectType.SLOW,
    PotionEffectType.SLOW_DIGGING,
    PotionEffectType.WEAKNESS,
    PotionEffectType.WITHER,
    PotionEffectType.POISON
    ));

    public static void bless(Player player) {
        for (PotionEffect potionEffect : player.getActivePotionEffects()) {
            if (getDebuffsList().contains(potionEffect.getType())) {
                player.removePotionEffect(potionEffect.getType());
            }
        }
    }

    public static int getPlayerEffectLevel(Player player, PotionEffectType effectType) {
        for (PotionEffect effect : player.getActivePotionEffects()) {
            if (effect.getType().equals(effectType)) {
                return effect.getAmplifier();
            }
        }
        return -1;
    }

    public static void addPotionEffectToPlayer(Player player, PotionEffectType effectType, int level, int durationInSeconds) {
        final int effectLevel = PotionEffectUtils.getPlayerEffectLevel(player, effectType);
        if (effectLevel == -1) {
            player.addPotionEffect(new PotionEffect(effectType, durationInSeconds*20, level - 1), true);
        } else {
            player.removePotionEffect(effectType);
            player.addPotionEffect(new PotionEffect(effectType, durationInSeconds*20, level-1, true));
            Bukkit.getScheduler().runTaskLater(CrankedUtils.getInstance(), ()-> player.addPotionEffect(new PotionEffect(effectType, durationInSeconds*20, effectLevel), true),durationInSeconds*20L);
        }
    }

    public static void addPotionEffectToPlayer(Player player, PotionEffectType effectType, int level) {
        final int effectLevel = PotionEffectUtils.getPlayerEffectLevel(player, effectType);
        if (effectLevel == -1) {
            player.addPotionEffect(new PotionEffect(effectType, Integer.MAX_VALUE, level - 1), true);
        } else {
            player.removePotionEffect(effectType);
            player.addPotionEffect(new PotionEffect(effectType, Integer.MAX_VALUE, level-1, true));
            Bukkit.getScheduler().runTaskLater(CrankedUtils.getInstance(), ()-> player.addPotionEffect(new PotionEffect(effectType, Integer.MAX_VALUE, effectLevel), true),Integer.MAX_VALUE);
        }
    }

    public static void removePotionEffectFromPlayer(Player player, PotionEffectType effectType) {
        player.removePotionEffect(effectType);
    }

    public static void addPotionEffectOnTopOfPotionFromPlayer(Player player, PotionEffectType effectType, int level) {
        int effectLevel = PotionEffectUtils.getPlayerEffectLevel(player, effectType);

        if (effectLevel == -1) {
            player.addPotionEffect(new PotionEffect(effectType, Integer.MAX_VALUE, level - 1), true);
        } else {
            player.removePotionEffect(effectType);
            player.addPotionEffect(new PotionEffect(effectType, Integer.MAX_VALUE, effectLevel + level, true));
        }
    }

    public static void removePotionEffectOnTopOfPotionFromPlayer(Player player, PotionEffectType effectType, int level) {
        int effectLevel = PotionEffectUtils.getPlayerEffectLevel(player, effectType);

        if (effectLevel <= level - 1) {
            player.removePotionEffect(effectType);
        } else {
            player.removePotionEffect(effectType);
            player.addPotionEffect(new PotionEffect(effectType, Integer.MAX_VALUE, effectLevel - level, true));
        }
    }

    public static void clearPlayerEffects(Player player) {
        player.getActivePotionEffects().forEach(potionEffect -> player.removePotionEffect(potionEffect.getType()));
    }
}
