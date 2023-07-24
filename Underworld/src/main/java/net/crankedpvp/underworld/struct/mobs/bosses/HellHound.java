package net.crankedpvp.underworld.struct.mobs.bosses;

import net.crankedpvp.bosses.struct.BossAttributes;
import net.crankedpvp.bosses.struct.BossGear;
import net.crankedpvp.bosses.struct.BossPhaseInfo;
import net.crankedpvp.bosses.struct.BossRewardSystem;
import net.crankedpvp.bosses.struct.annotations.ConfigValue;
import net.crankedpvp.loottable.struct.LootTableType;
import net.crankedpvp.underworld.struct.mobs.UnderworldBoss;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawnerTier;
import org.bukkit.Sound;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Wolf;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.Collections;
import java.util.List;

public class HellHound extends UnderworldBoss {

    @ConfigValue
    private String reward = "MYTHIC_KEY";
    @ConfigValue
    private double minExp = 250;
    @ConfigValue
    private double maxExp = 500;
    @ConfigValue
    private int health = 175;
    @ConfigValue
    private double chanceToGetKey = 0.5;

    @Override
    public String getName() {
        return "Hell Hound";
    }

    @Override
    public String getBossDisplayName() {
        return "&fTier &aII &8\u2758 &fHell Hound {health}";
    }

    @Override
    public String getSpawnEggName() {
        return "&cHell Hound " + this.getWaveSpawnerTier().getFormatedName();
    }

    @Override
    public BossGear getBossGear() {
        return BossGear.builder()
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
        return Collections.singletonList(new PotionEffect(PotionEffectType.SPEED, Integer.MAX_VALUE, 1, true, false));
    }

    @Override
    public EntityType getEntityType() {
        return EntityType.WOLF;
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
        return 1;
    }

    @Override
    public double getMaxHealth() {
        return this.health;
    }

    @Override
    public boolean showDeathMessage() {
        return false;
    }

    @Override
    public BossRewardSystem getBossRewardSystem() {
        return BossRewardSystem.GIVE_TO_TOP_PLAYER;
    }

    @Override
    protected BossPhaseInfo getPhaseOne() {
        return BossPhaseInfo.builder()
                .outgoingDamageIncrease(50)
                .incomingDamageDecrease(50)
                .build();
    }

    @Override
    protected BossPhaseInfo getPhaseTwo() {
        return BossPhaseInfo.builder()
                .outgoingDamageIncrease(50)
                .incomingDamageDecrease(50)
                .build();
    }

    @Override
    protected BossPhaseInfo getPhaseThree() {
        return BossPhaseInfo.builder()
                .outgoingDamageIncrease(50)
                .incomingDamageDecrease(50)
                .build();
    }

    @Override
    protected void afterSpawn(LivingEntity livingEntity) {
        ((Wolf) livingEntity).setAngry(true);
    }

    @Override
    public WaveSpawnerTier getWaveSpawnerTier() {
        return WaveSpawnerTier.TIER_II;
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
