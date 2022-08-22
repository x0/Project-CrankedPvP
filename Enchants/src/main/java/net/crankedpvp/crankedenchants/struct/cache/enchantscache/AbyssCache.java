package net.crankedpvp.crankedenchants.struct.cache.enchantscache;

import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedutils.utils.cache.Cache;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class AbyssCache extends Cache {

    @Getter
    @Setter
    private boolean isAffected;

    public AbyssCache() {
        super("abyss");
        this.isAffected = false;
    }


    public void applyAbyssEffect(Player player, int level) {
        player.setWalkSpeed(0.0f);
        this.setAffected(true);
        Bukkit.getScheduler().runTaskLaterAsynchronously(CrankedEnchants.getInstance(), ()-> {
            removeAbyssEffect(player);
        }, level* 20L);
    }

    public void removeAbyssEffect(Player player) {
        player.setWalkSpeed(0.2f);
        this.setAffected(false);
    }
}
