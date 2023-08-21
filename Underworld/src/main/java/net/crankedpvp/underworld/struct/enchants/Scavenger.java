package net.crankedpvp.underworld.struct.enchants;

import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.Reloadable;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.lootfilter.LootFilterAPI;
import net.crankedpvp.loottable.LootTableAPI;
import net.crankedpvp.loottable.struct.LootTableType;
import net.crankedpvp.underworld.struct.events.UnderworldWaveSpawnerGetLootEvent;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.inventory.ItemStack;
import xyz.xenondevs.particle.ParticleBuilder;
import xyz.xenondevs.particle.ParticleEffect;

import java.util.concurrent.ThreadLocalRandom;

public class Scavenger extends Enchantment implements Reloadable {

    private ParticleBuilder particle;

    @ConfigValue
    private int particleAmount = 10;
    @ConfigValue
    private double particleYoffset = 0.7;
    @ConfigValue
    private double particleSpeed = 0.1;

    public Scavenger() {
        super("Scavenger", EnchantTier.UNDERWORLD, false, 3, GearType.CHESTPLATE, "Has a chance to get more loot from underworld chests");
    }

    @EventHandler
    public void onWaveSpawnerLootClaim(UnderworldWaveSpawnerGetLootEvent event) {
        if (!CrankedEnchantsAPI.hasEnchantment(event.getUnderworldPlayer().getPlayer(), "scavenger")) return;

        LootTableType lootTableType = event.getWaveSpawner().getLootTableType();
        Player player = event.getUnderworldPlayer().getPlayer();
        int level = CrankedEnchantsAPI.getEnchantmentLevel(player, "scavenger");

        Location location = event.getWaveSpawner().getLocation().clone().add(0.5, 1, 0.5);

        for (int i = 0; i < ThreadLocalRandom.current().nextInt(1, level + 1); i++) {
            //location.getWorld().dropItem(location, LootTableAPI.getRandomLootItem(lootTableType));
            ItemStack randomLootItem = LootTableAPI.getRandomLootItem(lootTableType);
            if (randomLootItem == null) continue;
            LootFilterAPI.giveLootTableItem(player, lootTableType, randomLootItem);
            this.particle.setLocation(location).display(player);
        }
    }

    @Override
    public void reloadValues() {
        this.particle = new ParticleBuilder(ParticleEffect.SPELL_WITCH)
                .setAmount(particleAmount)
                .setOffsetY((float) particleYoffset)
                .setSpeed((float) particleSpeed);
    }
}
