package net.crankedpvp.crankedenchants.enchantments.legendary;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.enchantscache.RageStacksCache;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.Reloadable;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.utils.CacheUtils;
import net.crankedpvp.crankedutils.utils.PVPUtils;
import net.crankedpvp.staritems.StarItemsAPI;
import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;
import org.bukkit.Material;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import xyz.xenondevs.particle.ParticleBuilder;
import xyz.xenondevs.particle.ParticleEffect;
import xyz.xenondevs.particle.data.texture.BlockTexture;

public class Rage extends WeaponDamageEventEnchant implements Reloadable {

    @ConfigValue
    private String damageFormula = "(level * rageStack) * 2";
    private Expression damageExpression;
    private ParticleBuilder particle;

    @ConfigValue
    private int particleAmount = 1000;
    @ConfigValue
    private double particleYoffset = 1.2;
    @ConfigValue
    private double particleSpeed = 0.05;

    public Rage() {
        super("Rage", EnchantTier.LEGENDARY, 6, GearType.WEAPON, "More consecutive hits cause more", "damage to be dealt.");
        this.reloadValues();
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, int level) {
        if (!(victim instanceof Player)) return;

        Player victimPlayer = (Player) victim;
        RageStacksCache rageStacksCache = CacheUtils.getRageStackCache(attacker);

        if (rageStacksCache.getLastRageStackTime() + 30000 < System.currentTimeMillis() || !rageStacksCache.isSameVictim(victimPlayer)) {
            rageStacksCache.updateLastRageStackTime();
            rageStacksCache.resetRageStack();
            rageStacksCache.updateVictim(victimPlayer);
            return;
        }

        double rageDamage = this.damageExpression
                .setVariable("level", level)
                .setVariable("rageStack", rageStacksCache.getRageStack())
                .evaluate();
        //if(AdminWeaponsAPI.hasAdminWeaponEquipped(attacker, "nanoblackreaper")) rageDamage *= 1.075;
        //if(AdminWeaponsAPI.hasAdminWeaponEquipped(attacker, "elementalexcalibur")) rageDamage *= 1.035;
        if(StarItemsAPI.playerHasStarItem(attacker, "combo")) rageDamage*=1.25;
        super.getDamageHandler().increaseDamage(rageDamage, event, this.getName());

        if (rageStacksCache.getRageStack() > 1) {
            this.particle.setLocation(victim.getLocation()).display(PVPUtils.getNearbyPlayersExceptPlayer(victimPlayer, 20));
        }

        rageStacksCache.incrementRageStack();
        rageStacksCache.updateLastRageStackTime();
        rageStacksCache.updateVictim(victimPlayer);
    }

    @EventHandler
    public void onDamage(EntityDamageByEntityEvent event) {
        if (event.getEntity() instanceof Player && event.getDamager() instanceof Player) {
            Player player = (Player) event.getEntity();
            RageStacksCache victimRageStack = CacheUtils.getRageStackCache(player);
            if (victimRageStack.getRageStack() > 0) {
                victimRageStack.resetRageStack();
            }

        }
    }

    @Override
    public void reloadValues() {
        this.damageExpression = new ExpressionBuilder(this.damageFormula).variable("level").variable("rageStack").build();
        this.particle = new ParticleBuilder(ParticleEffect.BLOCK_DUST)
                .setParticleData(new BlockTexture(Material.REDSTONE_BLOCK))
                .setAmount(this.particleAmount)
                .setOffsetY((float) this.particleYoffset)
                .setSpeed((float) this.particleSpeed);
    }
}
