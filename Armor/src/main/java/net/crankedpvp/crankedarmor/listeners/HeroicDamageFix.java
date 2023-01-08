package net.crankedpvp.crankedarmor.listeners;

import net.crankedpvp.crankedarmor.CrankedArmorAPI;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.inventory.ItemStack;

public class HeroicDamageFix implements Listener {

    @EventHandler(priority = EventPriority.LOWEST)
    public void fixHeroicDamage(EntityDamageByEntityEvent event) {
        if(event.getEntity() == null) return;
        if(!(event.getEntity() instanceof Player)) return;
        Player player = (Player) event.getEntity();

        int pieces = 0;
        for(ItemStack itemStack : player.getInventory().getArmorContents()) {
            if(ItemUtils.isAirOrNull(itemStack)) continue;
            if(CrankedArmorAPI.isHeroicPiece(itemStack)) {
                pieces++;
            }
        }

        if(pieces == 0) {
            System.out.println(event.getDamage(EntityDamageEvent.DamageModifier.ARMOR));
            return;
        }
        System.out.println(event.getDamage(EntityDamageEvent.DamageModifier.ARMOR));
        double initialArmorDamage = event.getDamage(EntityDamageEvent.DamageModifier.ARMOR);
        double onePieceReductionAddedToInitial = event.getDamage(EntityDamageEvent.DamageModifier.ARMOR) * (0.71428573135 + 1);
        double perPieceReductionAmount = onePieceReductionAddedToInitial - initialArmorDamage;
        double finalReductionAmount = perPieceReductionAmount * pieces;
        event.setDamage(EntityDamageEvent.DamageModifier.ARMOR, finalReductionAmount);
        System.out.println(finalReductionAmount);
    }
}
