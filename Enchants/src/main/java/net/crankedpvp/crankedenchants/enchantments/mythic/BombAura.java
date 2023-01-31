package net.crankedpvp.crankedenchants.enchantments.mythic;

import com.massivecraft.factions.FPlayer;
import com.massivecraft.factions.FPlayers;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class BombAura extends ArmorIncomingPVPDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.004;
    @ConfigValue
    private int cooldown = 100;
    @ConfigValue
    private int range = 5;

    public BombAura() {
        super("Bomb Aura", EnchantTier.MYTHIC, false, 5, GearType.CHESTPLATE, "Chance of explosive knockback", "surrounding players when you are hit.");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (super.isOnCooldown(victim)) return;

        if (Math.random() < this.procChance * enchantInfo.getLevel()) {
            FPlayer fPlayer = FPlayers.getInstance().getByPlayer(victim);
            victim.getNearbyEntities(range, range, range).forEach(entity -> {
                if (!(entity instanceof Player)) return;
                Player player = (Player) entity;
                FPlayer fPlayerNearby = FPlayers.getInstance().getByPlayer(player);
                if (fPlayer.getRelationTo(fPlayerNearby).isAlly() || fPlayer.getRelationTo(fPlayerNearby).isTruce() || fPlayer.getRelationTo(fPlayerNearby).isMember()) return;
                player.setVelocity(victim.getLocation().toVector().subtract(player.getLocation().toVector()).normalize().multiply(3));
            });
            super.registerCooldown(victim, cooldown);
        }
    }
}
