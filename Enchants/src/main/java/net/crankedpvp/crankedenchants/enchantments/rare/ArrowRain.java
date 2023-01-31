package net.crankedpvp.crankedenchants.enchantments.rare;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.BowEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import org.bukkit.Location;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.util.Vector;

public class ArrowRain extends BowEventEnchant {

    //TODO: create the explosion effect & dmg

    @ConfigValue
    private double procChance = 0.1;

    public ArrowRain() {
        super("Arrow Rain", EnchantTier.RARE, 5, GearType.BOW, "Spawn a barrage of explosive arrows", "when they are hit.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, Player victim, Player attacker, Arrow arrow, EnchantedItemBuilder enchantedItemBuilder) {
        if (Math.random() < this.procChance) {
            spawnArrows(victim.getLocation());
        }
    }

    private void spawnArrows(Location location) {
        location.add(0.5, 4.0, 0.5);
        double x = location.getX();
        double y = location.getY();
        double z = location.getZ();

        for (int i = -1; i < 2; i++) {
            for (int j = -1; j < 2; j++) {
                Location arrowLocation = new Location(location.getWorld(), x + i, y, z + j);
                arrowLocation.getWorld().spawnArrow(arrowLocation, new Vector(0, -1, 0), (float) 0.5, (float) 0.0);
            }
        }
    }
}
