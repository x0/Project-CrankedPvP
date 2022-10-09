package net.crankedpvp.bosses.abilities;

import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.bosses.struct.BossAbility;
import net.crankedpvp.cratekeys.CrankedCrateKeysAPI;
import net.crankedpvp.cratekeys.CrankedCrateKeysPlugin;
import net.crankedpvp.cratekeys.enums.CrateType;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;


public class TreasureGoblinLootDrop extends BossAbility {
    @Override
    public final String getName() {
        return "Treasure Goblin Drop";
    }

    @Override
    protected void abilityEffect(final Boss boss, final LivingEntity bossEntity, final Player player) {
        final World world = bossEntity.getWorld();
        final Location bossLocation = bossEntity.getLocation();
        //TODO: fix this
        //final ItemStack itemStack = CrankedCrateKeysAPI.getRandomItem(CrankedCrateKeysPlugin.getInstance().getCrateLootManager().getCachedCrateLoot().get(CrateType.RARE_KEY));
        //world.dropItem(bossLocation, itemStack);
    }

    @Override
    public final int getCooldownLength() {
        return 0;
    }

    @Override
    public final double procChance() {
        return 100;
    }

}
