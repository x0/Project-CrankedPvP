package net.crankedpvp.underworld.struct.enchants;

import net.crankedpvp.bosses.BossPlugin;
import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDeathEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.underworld.struct.mobs.UnderworldBoss;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDeathEvent;

public class Collector extends WeaponDeathEventEnchant {

    public Collector() {
        super("Collector", EnchantTier.UNDERWORLD, 10, GearType.WEAPON, "Increases chances to get better loot");
    }

    @Override
    public void runEntityDeathEvent(EntityDeathEvent event, Player killer, LivingEntity victim, int level) {
        if (!BossPlugin.getInstance().getBossManager().isBoss(victim)) return;
        Boss boss = BossPlugin.getInstance().getBossManager().getBoss(victim);
        if (!(boss instanceof UnderworldBoss)) return;


    }
}
