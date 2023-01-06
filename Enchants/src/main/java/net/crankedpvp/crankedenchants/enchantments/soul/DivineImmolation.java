package net.crankedpvp.crankedenchants.enchantments.soul;

import com.earth2me.essentials.Essentials;
import com.earth2me.essentials.User;
import com.massivecraft.factions.FPlayer;
import com.massivecraft.factions.FPlayers;
import com.massivecraft.factions.perms.Relation;
import net.crankedpvp.adminweapons.AdminWeaponsAPI;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.DrainSoulEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.Reloadable;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.utils.CacheUtils;
import net.crankedpvp.crankedutils.utils.EssentialsUtils;
import net.crankedpvp.crankedutils.utils.PVPUtils;
import net.crankedpvp.staritems.StarItemsAPI;
import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;
import org.bukkit.GameMode;
import org.bukkit.Sound;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import xyz.xenondevs.particle.ParticleBuilder;
import xyz.xenondevs.particle.ParticleEffect;

import java.util.List;

public class DivineImmolation extends WeaponDamageEventEnchant implements DrainSoulEnchant, Reloadable {

    @ConfigValue
    private String damageFormula = "level * 1.1";
    @ConfigValue
    private String message = "&c&l** DIVINE IMMOLATION **";
    private Expression damageExpression;
    private ParticleBuilder particle;
    private Essentials essentials;

    public DivineImmolation() {
        super("Divine Immolation", EnchantTier.SOUL, 4, GearType.SWORD, "Active soul enchant. Your weapons are imbued with divine fire,", "turning all your physical attacks into Area of Effect spells", "and igniting divine fire upon all nearby enemies.");
        this.reloadValues();
        this.essentials = EssentialsUtils.getEssentials();
        this.particle = new ParticleBuilder(ParticleEffect.LAVA)
                .setAmount(50)
                .setOffsetY(1)
                .setSpeed(0.15f);


    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, int level) {
        if (!(victim instanceof Player)) return;
        FPlayer fPlayer = FPlayers.getInstance().getByPlayer(attacker);

        if (AdminWeaponsAPI.hasAdminWeaponEquipped(attacker, "elementalexcalibur")) level++;
        List<Entity> nearbyPlayers = victim.getNearbyEntities(level, level, level);
        nearbyPlayers.add(victim);

        for (Entity nearbyEntity : nearbyPlayers) {
            if (nearbyEntity.equals(attacker)) continue;
            if (!(nearbyEntity instanceof Player)) continue;
            Player nearbyPlayer = ((Player) nearbyEntity);
            User user = this.essentials.getUser(nearbyPlayer);
            if (user.isGodModeEnabled() || user.isVanished()) continue;
            if (nearbyPlayer.getGameMode() != GameMode.SURVIVAL) continue;
            if (!PVPUtils.canPvPInRegion(nearbyPlayer)) continue;
            if (StarItemsAPI.playerHasStarItemInCache(nearbyPlayer) && StarItemsAPI.playerHasStarItem(nearbyPlayer, "frostbite"))
                continue;

            FPlayer fPlayerNearby = FPlayers.getInstance().getByPlayer(nearbyPlayer);

            if (fPlayer.getRelationTo(fPlayerNearby).isAtLeast(Relation.TRUCE)) continue;
            //nearbyPlayer.addPotionEffect(new PotionEffect(PotionEffectType.WITHER, 60, 1, true, false));
            nearbyPlayer.playSound(nearbyEntity.getLocation(), Sound.FIREWORK_BLAST, 1.0f, 0.3f);
            nearbyPlayer.playSound(nearbyEntity.getLocation(), Sound.ZOMBIE_PIG_ANGRY, 0.8f, 0.5f);
            CacheUtils.getDivineCache(nearbyPlayer).updateLastProcTime();

            if (StarItemsAPI.playerHasStarItemInCache(nearbyPlayer) && StarItemsAPI.playerHasStarItem(nearbyPlayer, "frostbite"))
                return;
            super.getDamageHandler().damage(nearbyPlayer, this.damageExpression.setVariable("level", level).evaluate(), "&c&lDivine Tick");
            super.sendMessage(nearbyPlayer, this.message);
        }
    }

/*    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onEntityDamage(EntityDamageEvent event) {
        if (!(event.getEntity() instanceof Player)) return;
        if (event.getCause() != EntityDamageEvent.DamageCause.WITHER) return;

        Player player = ((Player) event.getEntity());

        if (CacheUtils.getDivineCache(player).isDivineActive()) {
            if(StarItemsAPI.playerHasStarItemInCache(player) && StarItemsAPI.playerHasStarItem(player, "frostbite")) return;
            super.getDamageHandler().damage(player, this.damageExpression.setVariable("level", 4).evaluate(), "&c&lDivine Tick");
            player.playSound(player.getLocation(), Sound.ZOMBIE_PIG_ANGRY, 0.8f, 0.5f);
            super.sendMessage(player, this.message);
            this.particle.setLocation(player.getLocation()).display(PVPUtils.getNearbyPlayersExceptPlayer(player, 30));
        }
    }*/

    @Override
    public int getSoulCost() {
        return 5;
    }

    @Override
    public void reloadValues() {
        this.damageExpression = new ExpressionBuilder(this.damageFormula).variable("level").build();
    }
}
