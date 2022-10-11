package net.crankedpvp.crankedutils.utils;

import lombok.Getter;

import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.potion.PotionManager;
import org.bukkit.Bukkit;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.*;

public final class PotionEffectUtils implements Listener {

    private static PotionManager potionManager = CrankedUtils.getInstance().getPotionManager();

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


    public static void addPotionEffect(Player player, PotionEffectType type, int level, String id, int durationInSeconds) {
        Bukkit.getScheduler().runTaskLater(CrankedUtils.getInstance(), () -> {
            potionManager.getCrankedPotionPlayer(player.getUniqueId()).addPotionEffect(type, level, durationInSeconds * 20, id);
        }, 1L);


    }

    public static void addPotionEffect(Player player, PotionEffectType type, int level, String id) {
        Bukkit.getScheduler().runTaskLater(CrankedUtils.getInstance(), () -> {

            potionManager.getCrankedPotionPlayer(player.getUniqueId()).addPotionEffect(type, level, id);
        }, 1L);

    }

    public static void removePotionEffect(Player player, String id) {
        potionManager.getCrankedPotionPlayer(player.getUniqueId()).removePotionEffect(id);
    }


    public static void clearPlayerEffects(Player player) {
        player.getActivePotionEffects().forEach(potionEffect -> player.removePotionEffect(potionEffect.getType()));
    }

}
