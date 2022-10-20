package net.crankedpvp.crankedenchants.enchantments.unique;

import com.massivecraft.factions.FPlayer;
import com.massivecraft.factions.FPlayers;
import com.massivecraft.factions.perms.Relation;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import net.crankedpvp.crankedutils.utils.PVPUtils;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import org.bukkit.GameMode;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffectType;

public class Commander extends ArmorIncomingPVPDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.04;
    @ConfigValue
    private int cooldown = 20;
    @ConfigValue
    private int range = 6;

    public Commander() {
        super("Commander", EnchantTier.UNIQUE, false, 5, EnchantType.ARMOR, "Nearby allies are given haste.");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (super.isOnCooldown(victim)) return;

        if (Math.random() < procChance * enchantInfo.getLevel()) {
            FPlayer fPlayer = FPlayers.getInstance().getByPlayer(victim);
            victim.getNearbyEntities(range, range, range).forEach(entity -> {
                if (!(entity instanceof Player)) return;
                Player nearbyPlayer = (Player) entity;
                if (nearbyPlayer.getGameMode() != GameMode.SURVIVAL) return;
                if (!PVPUtils.canPvPInRegion(nearbyPlayer)) return;
                FPlayer fPlayerNearby = FPlayers.getInstance().getByPlayer(nearbyPlayer);
                if (fPlayer.getRelationTo(fPlayerNearby).isAtMost(Relation.NEUTRAL)) return;
                PotionEffectUtils.addPotionEffect(nearbyPlayer, PotionEffectType.FAST_DIGGING, 1, "commander_haste", enchantInfo.getLevel() * 20);
                //nearbyPlayer.addPotionEffect(new PotionEffect(PotionEffectType.FAST_DIGGING, 80, 1, true));
            });
            super.registerCooldown(victim, cooldown);
        }
    }
}
