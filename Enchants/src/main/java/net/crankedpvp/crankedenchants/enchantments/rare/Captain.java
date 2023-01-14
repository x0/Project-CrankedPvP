package net.crankedpvp.crankedenchants.enchantments.rare;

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
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class Captain extends ArmorIncomingPVPDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.08;
    @ConfigValue
    private double range = 7.0;
    @ConfigValue
    private int regenerationLevel = 1;
    @ConfigValue
    private int absorptionLevel = 2;
    @ConfigValue
    private int cooldown = 30;

    public Captain() {
        super("Captain", EnchantTier.RARE, false, 5, GearType.ARMOR, "Nearby allies receive buffs during", "combat.");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (super.isOnCooldown(victim)) return;
        if (Math.random() < procChance) {
            FPlayer fPlayer = FPlayers.getInstance().getByPlayer(victim);
            victim.getNearbyEntities(range, range, range).forEach(entity -> {
                if (!(entity instanceof Player)) return;
                Player player = (Player) entity;
                FPlayer fPlayerNearby = FPlayers.getInstance().getByPlayer(victim);
                if (!fPlayer.getRelationTo(fPlayerNearby).isAlly() && !fPlayer.getRelationTo(fPlayerNearby).isTruce() &&!fPlayer.getRelationTo(fPlayerNearby).isMember()) return;
                player.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, enchantInfo.getLevel() * 20, regenerationLevel, true));
                if (enchantInfo.getLevel() > 3) {
                    player.addPotionEffect(new PotionEffect(PotionEffectType.ABSORPTION, enchantInfo.getLevel() * 20, absorptionLevel, true));
                }
            });
            super.registerCooldown(victim, cooldown);
        }
    }
}
