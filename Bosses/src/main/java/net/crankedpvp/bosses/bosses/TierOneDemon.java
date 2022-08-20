package net.crankedpvp.bosses.bosses;

import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.loottable.struct.LootTableType;
import org.bukkit.Sound;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.potion.PotionEffect;

import java.util.Arrays;
import java.util.List;

public class TierOneDemon extends Boss {

    @Override
    public String getName() {
        return "Tier One Demon";
    }

    @Override
    public String getBossDisplayName() {
        return "&7Tier &4I &8| &7Demon";
    }

    @Override
    public String getSpawnEggName() {
        return "&7Tier &4I &8| &7Demon";
    }

    @Override
    public List<String> getSpawnEggLore() {
        return Arrays.asList("", "");
    }

    @Override
    public Short getSpawnEggId() {
        return 55;
    }

    @Override
    public Sound getSpawnSound() {
        return Sound.ANVIL_BREAK;
    }

    @Override
    public List<PotionEffect> getEffects() {
        return null;
    }

    @Override
    public EntityType getEntityType() {
        return EntityType.SKELETON;
    }

    @Override
    public LootTableType getLootTableType() {
        return LootTableType.BOSS_TIER_ONE_DEMON;
    }

    @Override
    public float getSpeed() {
        return 1.1f;
    }

    @Override
    public double getMaxHealth() {
        return 150.0;
    }

    @Override
    protected void afterSpawn(LivingEntity livingEntity) {

    }
}
