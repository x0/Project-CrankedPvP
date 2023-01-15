package net.crankedpvp.crankedenchants.enchantments.rare;

import net.crankedpvp.crankedenchants.struct.enchantstruct.BowEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import org.bukkit.Material;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Longbow extends BowEventEnchant {

    public Longbow() {
        super("Longbow", EnchantTier.RARE, 4, GearType.BOW, "Greatly increases damage dealt to", "enemy players that have a bow in", "their hands.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, Player victim, Player attacker, Arrow arrow, EnchantedItemBuilder enchantedItemBuilder) {
        if (victim.getItemInHand() == null) return;
        if (victim.getItemInHand().getType() != Material.BOW) return;

        //TODO: do damage modifier
    }
}
