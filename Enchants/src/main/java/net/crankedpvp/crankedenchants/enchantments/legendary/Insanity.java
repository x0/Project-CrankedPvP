package net.crankedpvp.crankedenchants.enchantments.legendary;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

public class Insanity extends WeaponDamageEventEnchant {

    @ConfigValue
    private double hookBuff = 1;

    @ConfigValue
    private double axeBuff = 4.5;

    public Insanity() {
        super("Insanity", EnchantTier.LEGENDARY, 8, GearType.AXE, "Multiplies damage against players who", "are wielding a sword at the time", "they are hit");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, int level) {
        if (!(victim instanceof Player)) return;
        Player playerVictim = (Player) victim;
        if (playerVictim.getItemInHand() == null) return;
        if (attacker.getItemInHand() == null) return;
        if (!GearType.SWORD.getItems().contains(playerVictim.getItemInHand().getType())) return;

        double damageBuff = isActuallyAnAxe(attacker.getItemInHand()) ? this.axeBuff : this.hookBuff;
        super.getDamageHandler().increaseDamage(damageBuff * level, event, this.getName());
    }

    private boolean isActuallyAnAxe(ItemStack itemStack) {
        return (!ItemUtils.isAirOrNull(itemStack) && itemStack
                .getType().name().contains("_AXE"));
    }
}
