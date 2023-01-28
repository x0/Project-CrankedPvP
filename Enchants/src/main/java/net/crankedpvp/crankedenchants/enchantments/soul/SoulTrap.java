package net.crankedpvp.crankedenchants.enchantments.soul;

import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.events.EnchantProcEvent;
import net.crankedpvp.crankedenchants.events.EnchantProcOnEntityEvent;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.utils.CacheUtils;
import org.bukkit.Bukkit;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerKickEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class SoulTrap extends WeaponDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.1;

    public SoulTrap() {
        super("SoulTrap", EnchantTier.SOUL, 3, GearType.AXE, "Active soul enchant. Your axe is", "imbued with sealing magic, and has a", "chance to disable/negate all soul", "enchantments of your enemies on hit", "for (level x 4) seconds.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, int enchantLevel) {
        if (!(victim instanceof Player)) return;
        if (Math.random() < procChance) {
            if (!CacheUtils.getSoulTrapCache(attacker).isSoulTrapped()) {
                CacheUtils.getSoulTrapCache(attacker).setSoulTrapped(true);
                Bukkit.getScheduler().runTaskLater(CrankedEnchants.getInstance(), () -> {
                    CacheUtils.getSoulTrapCache(attacker).setSoulTrapped(false);
                }, (long) enchantLevel * 4 * 20);
            }
        }
    }

    @EventHandler
    public void playerLeaveWhileSoulTrapped(PlayerQuitEvent event) {
        if (CacheUtils.getSoulTrapCache(event.getPlayer()).isSoulTrapped())
            CacheUtils.getSoulTrapCache(event.getPlayer()).setSoulTrapped(false);
    }

    @EventHandler
    public void playerLeaveWhileSoulTrapped(PlayerKickEvent event) {
        if (CacheUtils.getSoulTrapCache(event.getPlayer()).isSoulTrapped())
            CacheUtils.getSoulTrapCache(event.getPlayer()).setSoulTrapped(false);
    }

    @EventHandler
    public void PlayerSoulEnchantProcWhileSoulTrapped(EnchantProcOnEntityEvent event) {
        if (event.getEnchantment().getTier() != EnchantTier.SOUL) return;
        if (!(event.getVictim() instanceof Player)) return;
        if (!CacheUtils.getSoulTrapCache((Player) event.getVictim()).isSoulTrapped()) return;
        event.setCancelled(true);
    }
}
