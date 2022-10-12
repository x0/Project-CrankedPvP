package net.crankedpvp.crankedenchants.struct.cache.enchantscache;

import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.crankedutils.utils.cache.Cache;
import lombok.Getter;
import lombok.Setter;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class NaturesWrathCache extends Cache {

    @Getter @Setter
    private boolean isAffected;

    public NaturesWrathCache() {
        super("natures-wrath");
        this.isAffected = false;
    }


    public void applyNaturesWrathEffect(Player player, int level) {
        player.setWalkSpeed(0.0f);
        player.removePotionEffect(PotionEffectType.JUMP);
        player.removePotionEffect(PotionEffectType.SLOW);

        PotionEffectUtils.addPotionEffect(player, PotionEffectType.JUMP, 129, "NatureWrathJump", (7 + level) * 20);
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.SLOW, 129, "NatureWrathSlowness", (7 + level) * 20);
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.WEAKNESS, 3, "NatureWrathWeakness", (7 + level) * 20);


        player.playSound(player.getLocation(), Sound.ENDERDRAGON_GROWL, 2.0f, 2.0f);
        this.setAffected(true);
    }

    public void removeNaturesWrathEffect(Player player) {
        player.setWalkSpeed(0.2f);
        PotionEffectUtils.removePotionEffect(player, "NatureWrathJump");
        PotionEffectUtils.removePotionEffect(player, "NatureWrathSlowness");
        PotionEffectUtils.removePotionEffect(player, "NatureWrathWeakness");

        Enchantment springs = EnchantRegister.getInstance().getEnchantmentFromID("springs");
        if (CrankedEnchantsAPI.hasEnchantment(player, springs)) {
            int springsLevel = CrankedEnchantsAPI.getEnchantmentLevel(player, springs);
            PotionEffectUtils.addPotionEffect(player, PotionEffectType.JUMP, springsLevel, "NatureWrathJump");
        }

        Enchantment antigravity = EnchantRegister.getInstance().getEnchantmentFromID("antigravity");
        if (CrankedEnchantsAPI.hasEnchantment(player, antigravity)) {
            int antigravityLevel = CrankedEnchantsAPI.getEnchantmentLevel(player, antigravity);
            PotionEffectUtils.addPotionEffect(player, PotionEffectType.JUMP, antigravityLevel + 1, "NatureWrathJump");

        }
        this.setAffected(false);
    }
}
