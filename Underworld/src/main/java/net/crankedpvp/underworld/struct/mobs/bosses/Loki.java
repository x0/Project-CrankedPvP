package net.crankedpvp.underworld.struct.mobs.bosses;

import net.crankedpvp.bosses.struct.*;
import net.crankedpvp.bosses.struct.annotations.ConfigValue;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.SkullUtils;
import net.crankedpvp.loottable.struct.LootTableType;
import net.crankedpvp.underworld.struct.mobs.UnderworldBoss;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawnerTier;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Loki extends UnderworldBoss {

    @ConfigValue
    private String reward = "LEGENDARY_KEY";
    @ConfigValue
    private double minExp = 1000;
    @ConfigValue
    private double maxExp = 1300;
    @ConfigValue
    private int health = 800;
    @ConfigValue
    private double chanceToGetKey = 0.5;

    @Override
    public String getName() {
        return "Loki";
    }

    @Override
    public String getBossDisplayName() {
        return "&4&lBOSS &8\u2758 &fLoki {health}";
    }

    @Override
    public String getSpawnEggName() {
        return "&4Loki " + this.getWaveSpawnerTier().getFormatedName();
    }

    @Override
    public BossGear getBossGear() {
        return BossGear.builder()
                .weapon(new ItemBuilder(Material.GOLD_HOE))
                .boots(new ItemBuilder(Material.GOLD_BOOTS))
                .leggings(new ItemBuilder(Material.GOLD_LEGGINGS))
                .chestplate(new ItemBuilder(Material.GOLD_CHESTPLATE))
                .helmet(new ItemBuilder(SkullUtils.getSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMmM2NzNjODE5ODVlMTQ5MTU4ZjZiMDYzZTZiZTA5MGFlZjU0MTUxZjBmM2FmZDdhODMyMjMwM2FiOTkyODBlOSJ9fX0=")))
                .build();
    }

    @Override
    public List<String> getSpawnEggLore() {
        return Collections.emptyList();
    }

    @Override
    public BossAttributes getAttributes() {
        return BossAttributes.builder()
                .immuneToProjectileDamage(false)
                .immuneToFallDamage(true)
                .immuneToFireDamage(true)
                .immuneToMagicDamage(true)
                .build();
    }

    @Override
    public Short getSpawnEggId() {
        return 51;
    }

    @Override
    public Sound getSpawnSound() {
        return null;
    }

    @Override
    public Sound getDeathSound() {
        return Sound.BLAZE_DEATH;
    }

    @Override
    public boolean showsInGui() {
        return false;
    }

    @Override
    public List<PotionEffect> getEffects() {
        return Arrays.asList(
                new PotionEffect(PotionEffectType.SPEED, Integer.MAX_VALUE, 3, true, false),
                new PotionEffect(PotionEffectType.INCREASE_DAMAGE, Integer.MAX_VALUE, 3, true, false)
        );
    }

    @Override
    public EntityType getEntityType() {
        return EntityType.ZOMBIE;
    }

    @Override
    public boolean isBaby() {
        return false;
    }

    @Override
    public LootTableType getLootTableType() {
        return LootTableType.valueOf(this.reward);
    }

    @Override
    public int getRewardAmount() {
        return 6;
    }

    @Override
    public double getMaxHealth() {
        return this.health;
    }

    @Override
    public boolean showDeathMessage() {
        return true;
    }

    @Override
    public BossRewardSystem getBossRewardSystem() {
        return BossRewardSystem.GIVE_TO_TOP_3_PLAYERS;
    }

    @Override
    protected BossPhaseInfo getPhaseOne() {
        return BossPhaseInfo.builder()
                .outgoingDamageIncrease(50)
                .incomingDamageDecrease(50)
                .abilities(Arrays.asList(BossAbilities.KNOCKBACK, BossAbilities.DAMAGE_TICK))
                .build();
    }

    @Override
    protected BossPhaseInfo getPhaseTwo() {
        return BossPhaseInfo.builder()
                .outgoingDamageIncrease(50)
                .incomingDamageDecrease(50)
                .abilities(Arrays.asList(BossAbilities.KNOCKBACK, BossAbilities.DAMAGE_TICK))
                .build();
    }

    @Override
    protected BossPhaseInfo getPhaseThree() {
        return BossPhaseInfo.builder()
                .outgoingDamageIncrease(50)
                .incomingDamageDecrease(50)
                .abilities(Arrays.asList(BossAbilities.KNOCKBACK, BossAbilities.DAMAGE_TICK))
                .build();
    }

    @Override
    protected void afterSpawn(LivingEntity livingEntity) {

    }

    @Override
    public WaveSpawnerTier getWaveSpawnerTier() {
        return WaveSpawnerTier.TIER_I;
    }

    @Override
    public double getMinExp() {
        return this.minExp;
    }

    @Override
    public double getMaxExp() {
        return this.maxExp;
    }

    public double chanceToGetReward() {
        return this.chanceToGetKey;
    }
}
