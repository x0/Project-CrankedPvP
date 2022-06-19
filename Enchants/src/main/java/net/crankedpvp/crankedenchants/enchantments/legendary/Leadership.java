package net.crankedpvp.crankedenchants.enchantments.legendary;

import com.massivecraft.factions.FPlayer;
import com.massivecraft.factions.FPlayers;
import com.massivecraft.factions.perms.Relation;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorOutgoingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import net.crankedpvp.crankedenchants.utils.PVPUtils;
import org.bukkit.GameMode;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Leadership extends ArmorOutgoingPVPDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.06;
    @ConfigValue
    private int range = 12;

    public Leadership() {
        super("Leadership", EnchantTier.LEGENDARY, false, 5, EnchantType.ARMOR, "The more allies near you, the more damage you deal.");
    }

    @Override
    public void runOutgoingDamageEvent(EntityDamageByEntityEvent event, Player attacker, LivingEntity victim, EnchantInfo enchantInfo) {
        if (Math.random() < this.procChance * enchantInfo.getLevel()) {

            int counter = 0;
            FPlayer fPlayer = FPlayers.getInstance().getByPlayer(attacker);
            for (Entity nearbyEntity : attacker.getNearbyEntities(this.range, this.range, this.range)) {
                if (!(nearbyEntity instanceof Player)) return;
                Player nearbyPlayer = (Player) nearbyEntity;
                if (nearbyPlayer.getGameMode() != GameMode.SURVIVAL) return;
                if (!PVPUtils.canPvPInRegion(nearbyPlayer)) return;
                FPlayer fPlayerNearby = FPlayers.getInstance().getByPlayer(nearbyPlayer);
                if (fPlayer.getRelationTo(fPlayerNearby).isAtMost(Relation.NEUTRAL)) return;
                counter++;
            }

            super.getDamageHandler().increaseDamage(Math.max(counter, 5) * 4, event, this.getName());
        }
    }
}
