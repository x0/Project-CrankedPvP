package net.crankedpvp.crankedenchants.enchantments.ultimate;

import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

public class Disintegrate extends WeaponDamageEventEnchant {

    public Disintegrate() {
        super("Disintegrate", EnchantTier.ULTIMATE, 4, EnchantType.SWORD, "Chance to deal double durability damage to all enemy armor", "with every attack.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, EnchantedItemBuilder enchantedItemBuilder) {
        if (!(victim instanceof Player)) return;
        Player playerVictim = ((Player) victim);

        for (ItemStack itemStack : playerVictim.getInventory().getArmorContents()) {
            if (!ItemUtils.isArmor(itemStack)) continue;
            itemStack.setDurability((short) (itemStack.getDurability() + 1));
        }

    }
}
