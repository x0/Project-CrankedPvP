package net.crankedpvp.crankedenchants.enchantments.elite;

import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

public class Demonforged extends WeaponDamageEventEnchant {

    public Demonforged() {
        super("Demonforged", EnchantTier.ELITE, 4, EnchantType.SWORD, "Increases durability loss on your enemy's armor.");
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
