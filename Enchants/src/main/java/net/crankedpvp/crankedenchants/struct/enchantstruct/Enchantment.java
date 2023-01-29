package net.crankedpvp.crankedenchants.struct.enchantstruct;

import net.crankedpvp.crankedenchants.struct.cache.cooldowns.EnchantCooldownCache;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.HeroicEnchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.DamageHandler;
import net.crankedpvp.crankedutils.utils.cache.CacheManager;
import net.crankedpvp.crankedutils.utils.cache.CachedPlayer;
import lombok.Getter;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.UnaryOperator;

@Getter
public abstract class Enchantment implements Listener {

    private final String name;
    private final List<String> description;
    private final EnchantTier tier;
    private final boolean stackable;
    private final int max;
    private final GearType type;
    private final DamageHandler damageHandler;

    public Enchantment(String name, EnchantTier tier, boolean stackable, int max, GearType type, String... description) {
        this.name = name;
        this.description = Arrays.asList(description);
        this.tier = tier;
        this.stackable = stackable;
        this.max = max;
        this.type = type;
        this.damageHandler = CrankedUtils.instance.getDamageHandler();
    }

    public String getID() {
        return this.getName().replace(" ", "").toLowerCase(Locale.ROOT);
    }

    public void registerCooldown(Player player, long cooldown) {
        CachedPlayer cacheManager = CacheManager.getInstance().getCachedPlayer(player);

        if (this instanceof HeroicEnchantment) {
            cacheManager.registerCache(new EnchantCooldownCache(((HeroicEnchantment) this).getBaseEnchantment(), cooldown));
        } else {
            cacheManager.registerCache(new EnchantCooldownCache(this, cooldown));
        }
    }

    public boolean isOnCooldown(Player player) {
        CachedPlayer cacheManager = CacheManager.getInstance().getCachedPlayer(player);

        if (this instanceof HeroicEnchantment) {
            HeroicEnchantment heroicEnchantment = ((HeroicEnchantment) this);
            if (!cacheManager.hasCache("enchant_cooldown_" + heroicEnchantment.getBaseEnchantment())) return false;
            return ((EnchantCooldownCache) cacheManager.getCache("enchant_cooldown_" + heroicEnchantment.getBaseEnchantment())).isActive();
        }

        if (!cacheManager.hasCache("enchant_cooldown_" + this.getID())) return false;
        return ((EnchantCooldownCache) cacheManager.getCache("enchant_cooldown_" + this.getID())).isActive();
    }

    public int getEnchantTierWeight() {
        return this.getTier().getWeight();
    }

    protected void sendMessage(LivingEntity player, String message, UnaryOperator<String> function) {
        player.sendMessage(CC.translate(function.apply(message)));
    }

    protected void sendMessage(LivingEntity player, String message) {
        player.sendMessage(CC.translate(message));
    }

    protected void sendMessage(LivingEntity player, List<String> message) {
        message.stream()
                .map(CC::translate)
                .forEach(player::sendMessage);
    }
    protected void sendMessage(LivingEntity player, List<String> message, UnaryOperator<String> function) {
        message.stream()
                .map(function)
                .map(CC::translate)
                .forEach(player::sendMessage);
    }

    public int getRandomLevel() {
        return ThreadLocalRandom.current().nextInt(1, this.max + 1);
    }
}
