package net.crankedpvp.crankedarmor.listeners;

import net.crankedpvp.crankedarmor.CrankedArmorAPI;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.inventory.PlayerInventory;

public class HeroicDamageFix implements Listener {

    @EventHandler(priority = EventPriority.LOWEST)
    public void fixHeroicDamage(EntityDamageByEntityEvent event) {
        if(event.getEntity() == null) return;
        if(!(event.getEntity() instanceof Player)) return;
        Player player = (Player) event.getEntity();

        PlayerInventory playerInventory = player.getInventory();
        double helmetReduction = (!ItemUtils.isAirOrNull(playerInventory.getHelmet()) && CrankedArmorAPI.isHeroicPiece(playerInventory.getHelmet())) ? 1.14000034332 : 0;
        double chestplateReduction = (!ItemUtils.isAirOrNull(playerInventory.getChestplate()) && CrankedArmorAPI.isHeroicPiece(playerInventory.getChestplate())) ? (2.85000038147) : 0;
        double leggingsReduction = (!ItemUtils.isAirOrNull(playerInventory.getLeggings()) && CrankedArmorAPI.isHeroicPiece(playerInventory.getLeggings())) ? (2.27999973297) : 0;
        double bootsReduction = (!ItemUtils.isAirOrNull(playerInventory.getBoots()) && CrankedArmorAPI.isHeroicPiece(playerInventory.getBoots())) ? (1.14000034332) : 0;

        double armorTotal = helmetReduction+chestplateReduction+leggingsReduction+bootsReduction;
        System.out.println("Armor Total: " + armorTotal);
        System.out.println("Base Damage: " + event.getDamage(EntityDamageEvent.DamageModifier.ARMOR));
        double total = (event.getDamage(EntityDamageEvent.DamageModifier.ARMOR) - armorTotal);
        System.out.println("Final Damage: " + total);
        event.setDamage(EntityDamageEvent.DamageModifier.ARMOR, total);

        /*
        System.out.println(event.getDamage(EntityDamageEvent.DamageModifier.ARMOR));
        double initialArmorDamage = event.getDamage(EntityDamageEvent.DamageModifier.ARMOR);
        double onePieceReductionAddedToInitial = event.getDamage(EntityDamageEvent.DamageModifier.ARMOR) * (0.71428573135 + 1);
        double perPieceReductionAmount = onePieceReductionAddedToInitial - initialArmorDamage;
        double finalReductionAmount = perPieceReductionAmount * pieces;
        event.setDamage(EntityDamageEvent.DamageModifier.ARMOR, finalReductionAmount);
        System.out.println(finalReductionAmount);

         */
    }
}
