package net.crankedpvp.underworld.struct.enchants;

import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.loottable.LootTableAPI;
import net.crankedpvp.loottable.struct.LootTableType;
import net.crankedpvp.underworld.struct.events.UnderworldWaveSpawnerGetLootEvent;
import org.bukkit.Location;

public class Scavenger extends Enchantment {

    public Scavenger() {
        super("Scavenger", EnchantTier.UNDERWORLD, false, 3, GearType.CHESTPLATE, "Has a chance to get more loot from underworld chests");
    }

    public void onWaveSpawnerLootClaim(UnderworldWaveSpawnerGetLootEvent event) {
        if (!CrankedEnchantsAPI.hasEnchantment(event.getUnderworldPlayer().getPlayer(), "scavenger")) return;
        LootTableType lootTableType = event.getWaveSpawner().getLootTableType();
        int level = CrankedEnchantsAPI.getEnchantmentLevel(event.getUnderworldPlayer().getPlayer(), "scavenger");

        Location location = event.getWaveSpawner().getLocation().clone().add(0, 2, 0);
        for (int i = 0; i < level; i++) {
            location.getWorld().dropItem(location, LootTableAPI.getRandomLootItem(lootTableType));
        }
    }
}
