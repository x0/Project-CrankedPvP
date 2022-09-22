package net.crankedpvp.bosses.abilities;

import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.bosses.struct.BossAbility;
import net.crankedpvp.loottable.LootTableAPI;
import net.crankedpvp.loottable.struct.LootTableType;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class TreasureGoblinLootDrop extends BossAbility {
    @Override
    public String getName() {
        return "Treasure Goblin Drop";
    }

    @Override
    protected void abilityEffect(final Boss boss, final LivingEntity bossEntity, final Player player) {
        final World world = bossEntity.getWorld();
        final Location bossLocation = bossEntity.getLocation();
        final ItemStack itemStack = LootTableAPI.getRandomLootItem(LootTableType.RARE_KEY);
        world.dropItemNaturally(bossLocation, itemStack);
    }

    @Override
    public int getCooldownLength() {
        return 0;
    }

    @Override
    public double procChance() {
        return 50;
    }
}
