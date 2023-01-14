package net.crankedpvp.crankedenchants.enchantments.rare;

import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.FoodLevelChangeEvent;

public class Implants extends Enchantment {

    public Implants() {
        super("Implants", EnchantTier.RARE, false, 3, GearType.HELMET, "Restores the wearer's health and", "hunger while moving.");
    }

    @EventHandler
    public void onFoodLoss(FoodLevelChangeEvent event) {
        if (!(event.getEntity() instanceof Player)) return;
        Player player = (Player) event.getEntity();
        if (!CrankedEnchantsAPI.hasEnchantment(player, this)) return;
        player.setFoodLevel(20);
        player.setSaturation((float) 5.0);
    }
}
