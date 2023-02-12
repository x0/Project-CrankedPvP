package net.crankedpvp.crankedenchants.enchantments.cursed;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.cache.enchantscache.CursedMarkCache;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorOutgoingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.utils.CacheUtils;
import net.crankedpvp.crankedutils.utils.PVPUtils;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class CursedMark extends ArmorOutgoingPVPDamageEventEnchant {

    //TODO: still needs a message & sound
    @ConfigValue
    public double damageIncreasePercent = 50;
    @ConfigValue
    public double procChance = 0.01;
    @ConfigValue
    public String attackerMessage = "&4&lCURSED MARK &8-> &c{victim}";
    @ConfigValue
    public String victimMessage = "&4&lCURSED MARK &8-> &c{attacker}";

    public CursedMark() {
        super("Cursed Mark", EnchantTier.CURSED, false, 6, GearType.HELMET, "Once an enemy is inflicted with this", "mark, all incoming damage is increased", "by 2x for up to 4 seconds.");
    }

    @Override
    public void runOutgoingDamageEvent(EntityDamageByEntityEvent event, Player attacker, LivingEntity victim, EnchantInfo enchantInfo) {
        if (!(victim instanceof Player)) return;

        if (Math.random() < this.procChance * enchantInfo.getLevel()) {
            CursedMarkCache cursedMarkCache = CacheUtils.getCursedMarkCache(((Player) victim));

            if (cursedMarkCache.isActive()) return;

            cursedMarkCache.updateLastProcTime();
            attacker.sendMessage(this.attackerMessage.replace("{victim}", victim.getName()));
            victim.sendMessage(this.victimMessage.replace("{attacker}", attacker.getName()));
        }
    }

    @EventHandler
    public void onDamageWhileCurseMarkIsActive(EntityDamageByEntityEvent event) {
        if (event.isCancelled()) return;
        if (event.getDamage() <= 0) return;

        if (!(event.getDamager() instanceof Player)) return;
        if (!(event.getEntity() instanceof Player)) return;

        Player victim = (Player) event.getEntity();
        Player attacker = (Player) event.getDamager();

        if (!PVPUtils.canPVP(attacker, victim)) return;

        CursedMarkCache cursedMarkCache = CacheUtils.getCursedMarkCache(victim);

        if (!cursedMarkCache.isActive()) return;

        super.getDamageHandler().increaseDamage(damageIncreasePercent, event, this.getName());
    }
}
