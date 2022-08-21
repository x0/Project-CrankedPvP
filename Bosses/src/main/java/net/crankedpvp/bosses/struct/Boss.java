package net.crankedpvp.bosses.struct;

import de.tr7zw.nbtapi.NBTItem;
import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.loottable.LootTablePlugin;
import net.crankedpvp.loottable.struct.LootRarity;
import net.crankedpvp.loottable.struct.LootTableType;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.Listener;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;

import java.util.List;
import java.util.Locale;
import java.util.logging.Level;

@Getter
public abstract class Boss implements Listener {

    @Setter
    private BossPhase bossPhase = BossPhase.PHASE_ONE;

    public abstract String getName();

    public abstract String getBossDisplayName();

    public abstract String getSpawnEggName();

    public abstract BossGear getBossGear();

    public abstract List<String> getSpawnEggLore();

    public abstract Short getSpawnEggId();

    public abstract Sound getSpawnSound();

    public abstract List<PotionEffect> getEffects();

    public abstract EntityType getEntityType();

    public abstract LootTableType getLootTableType();

    public abstract float getSpeed();

    public abstract double getMaxHealth();

    protected abstract void afterSpawn(LivingEntity livingEntity);

    protected List<ItemStack> getLootForRarity(LootRarity lootRarity) {
        return LootTablePlugin.getInstance().getLootTableManager().getLootTable(this.getLootTableType()).getLootRarityMap().get(lootRarity);
    }

    public String getID() {
        return this.getName().replace(" ", "").toLowerCase(Locale.ROOT);
    }


    public ItemStack getSpawnEgg() {
        ItemStack itemStack = new ItemBuilder(Material.MONSTER_EGG)
                .setDurability(this.getSpawnEggId())
                .setLore(this.getSpawnEggLore())
                .setName(this.getSpawnEggName())
                .colorize()
                .build();

        NBTItem nbtItem = new NBTItem(itemStack);
        nbtItem.setString("cosmicData", "boss-egg");
        nbtItem.setString("boss-type", this.getID());
        return nbtItem.getItem();
    }

    public void spawnBoss(Location spawnLocation) {
        if (!this.getEntityType().isAlive()) {
            Bukkit.getLogger().warning("Invalid entity type for boss, entity must be a living entity");
            return;
        }

        LivingEntity boss = (LivingEntity) spawnLocation.getWorld().spawnEntity(spawnLocation, this.getEntityType());
        boss.setRemoveWhenFarAway(false);
        boss.setMaxHealth(this.getMaxHealth());
        boss.setHealth(this.getMaxHealth());
        boss.setCanPickupItems(false);
        boss.setCustomNameVisible(true);
        boss.setCustomName(CC.translate(this.getBossDisplayName()));
        this.getBossGear().applyArmorToBoss(boss);

        if (this.getEffects() != null)
            this.getEffects().forEach(boss::addPotionEffect);

        Bukkit.getLogger().log(Level.INFO, "spawning boss " + this.getID() + " at location: " + spawnLocation);
        spawnLocation.getWorld().playSound(spawnLocation, this.getSpawnSound(), 1, 1);
        this.afterSpawn(boss);
    }
}
