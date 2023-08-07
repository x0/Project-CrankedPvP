package net.crankedpvp.crankedenchants.enchantments.elite;

import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.cache.enchantscache.RageStacksCache;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.Silenceable;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.utils.CacheUtils;
import net.crankedpvp.crankedmasks.CrankedMasksAPI;
import org.bukkit.Effect;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Cactus extends ArmorIncomingPVPDamageEventEnchant implements Silenceable {

    public Cactus() {
        super("Cactus", EnchantTier.ELITE, false, 2, GearType.ARMOR, "Injures your attacker but does not", "affect your durability.");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (!(attacker instanceof Player)) return;
        Player attackerPlayer = ((Player) attacker);

        if (CrankedEnchantsAPI.hasEnchantment(attackerPlayer, "anticactus")) return;
        if (CrankedMasksAPI.hasMaskEquipped(attackerPlayer, "coyote")) return;

        Location particleSpawnLocation = victim.getLocation();
        particleSpawnLocation.setY(particleSpawnLocation.getY() + 1);
        attackerPlayer.playEffect(particleSpawnLocation, Effect.STEP_SOUND, Material.CACTUS);

        RageStacksCache attackerRageStack = CacheUtils.getRageStackCache(attackerPlayer);
        if (attackerRageStack.getRageStack() > 0) {
            attackerRageStack.resetRageStack();
        }
    }
}
