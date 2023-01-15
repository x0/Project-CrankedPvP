package net.crankedpvp.crankedenchants.enchantments.rare;

import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

public class Hellforged extends WeaponDamageEventEnchant {

    public Hellforged() {
        super("Hellforged", EnchantTier.RARE, 10, GearType.WEAPON, "Weapons repair them selves when in", "combat.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, int enchantLevel) {
        ItemStack itemStack = attacker.getItemInHand();
        itemStack.setDurability((short) (itemStack.getDurability() - enchantLevel));
    }
}
