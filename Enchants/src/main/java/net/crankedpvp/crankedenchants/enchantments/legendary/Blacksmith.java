package net.crankedpvp.crankedenchants.enchantments.legendary;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

public class Blacksmith extends WeaponDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.06;

    public Blacksmith() {
        super("Blacksmith", EnchantTier.LEGENDARY, 5, EnchantType.AXE, "Chance to heal your most damaged piece of armor", "by 1-2 durability whenever you hit a player,", " but when it procs your attack will", "only deal 50% of the normal damage.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, EnchantedItemBuilder enchantedItemBuilder) {
        if (Math.random() < procChance * enchantedItemBuilder.getEnchantmentLevel(this)) {
            for (ItemStack itemStack : attacker.getInventory().getArmorContents()) {
                if (!ItemUtils.isArmor(itemStack)) continue;
                itemStack.setDurability((short) (itemStack.getDurability() - 2));
            }
            super.getDamageHandler().reduceDamage(50, event, this.getName());
        }
    }
}
