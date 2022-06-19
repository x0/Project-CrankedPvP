package net.crankedpvp.crankedenchants.enchantments.elite;

import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.util.Vector;

public class Shackle extends WeaponDamageEventEnchant {

    public Shackle() {
        super("Shackle", EnchantTier.ELITE, 3, EnchantType.WEAPON, "Prevents mobs spawned from mob spawners ", "from suffering from knockback from your attacks.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, EnchantedItemBuilder enchantedItemBuilder) {
        if (victim instanceof Player) return;
        Bukkit.getScheduler().runTaskLater(CrankedEnchants.getInstance(), () -> victim.setVelocity(new Vector()), 1L);
    }
}
