package net.crankedpvp.crankedenchants.enchantments.cursed;

import net.crankedpvp.crankedenchants.struct.enchantstruct.BowEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.ProjectileHitEvent;

public class Ricochet extends BowEventEnchant {

    public Ricochet() {
        super("Ricochet", EnchantTier.CURSED, 5, GearType.BOW, "Your arrows will rebound off of", "surfaces you hit.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, Player victim, Player attacker, Arrow arrow, EnchantedItemBuilder enchantedItemBuilder) {

    }

/*    @EventHandler
    public void RicochetListener(ProjectileHitEvent event) {
        if (!(event.getEntity() instanceof Arrow)) return;

        Arrow arrow = ((Arrow) event.getEntity());

    }*/
}
