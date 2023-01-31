package net.crankedpvp.crankedenchants.enchantments.mythic;

import net.crankedpvp.crankedenchants.struct.enchantstruct.BowEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;

import java.util.Arrays;
import java.util.Objects;

public class SoulShot extends BowEventEnchant {

    public SoulShot() {
        super("Soul Shot", EnchantTier.MYTHIC, 5, GearType.BOW, "Increased damage against armored", "opponents.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, Player victim, Player attacker, Arrow arrow, EnchantedItemBuilder enchantedItemBuilder) {
        double increasePercent = 10 * this.hasArmor(victim);
        if (increasePercent > 0) {
            super.getDamageHandler().increaseDamage(increasePercent, event, this.getName());
        }
    }

    private double hasArmor(Player player) {
        return (double) Arrays.stream(player.getInventory().getArmorContents()).filter(Objects::isNull).count();
    }
}
