package net.crankedpvp.underworld.struct.enchants;

import net.crankedpvp.bosses.BossAPI;
import net.crankedpvp.bosses.BossPlugin;
import net.crankedpvp.bosses.struct.BossManager;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Shield extends ArmorIncomingPVPDamageEventEnchant {

    private final BossManager bossManager;

    public Shield() {
        super("Shield", EnchantTier.UNDERWORLD, true, 5, GearType.ARMOR, "Take less damage from underworld mobs");
        this.bossManager = BossPlugin.getInstance().getBossManager();
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (!this.bossManager.isBoss(attacker)) return;
    }
}
