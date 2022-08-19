package net.crankedpvp.bosses.struct;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.crankedpvp.loottable.LootTablePlugin;
import net.crankedpvp.loottable.struct.LootRarity;
import net.crankedpvp.loottable.struct.LootTableType;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.inventory.ItemStack;

import java.util.List;

@Getter
@AllArgsConstructor
public abstract class Boss {

    private final Location spawnLocation;

    public abstract String getBossDisplayName();

    public abstract String getSpawnEggName();

    public abstract List<String> getSpawnEggLore();

    public abstract Short getSpawnEggId();

    public abstract Sound getSpawnSound();

    public abstract EntityType getEntityType();

    public abstract LootTableType getLootTableType();

    public abstract float getSpeed();

    public abstract double getMaxHealth();

    protected abstract void afterSpawn(LivingEntity livingEntity);

    protected List<ItemStack> getLootForRarity(LootRarity lootRarity) {
        return LootTablePlugin.getInstance().getLootTableManager().getLootTable(this.getLootTableType()).getLootRarityMap().get(lootRarity);
    }

    public void spawnBoss() {
        if (!this.getEntityType().isAlive()) {
            Bukkit.getLogger().warning("Invalid entity type for boss, entity must be a living entity");
            return;
        }

        LivingEntity boss = (LivingEntity) this.spawnLocation.getWorld().spawnEntity(this.spawnLocation, this.getEntityType());
        boss.setRemoveWhenFarAway(false);
        boss.setMaxHealth(this.getMaxHealth());
        boss.setHealth(this.getMaxHealth());
        boss.setCanPickupItems(false);
        boss.setCustomNameVisible(true);
        boss.setCustomName(this.getBossDisplayName());

        this.afterSpawn(boss);
    }

}
