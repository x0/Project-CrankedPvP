package net.crankedpvp.underworld.struct.mobs.bosses;

import net.crankedpvp.bosses.struct.BossAttributes;
import net.crankedpvp.bosses.struct.BossGear;
import net.crankedpvp.bosses.struct.BossPhaseInfo;
import net.crankedpvp.bosses.struct.BossRewardSystem;
import net.crankedpvp.bosses.struct.annotations.ConfigValue;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.SkullUtils;
import net.crankedpvp.loottable.struct.LootTableType;
import net.crankedpvp.underworld.struct.mobs.UnderworldBoss;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawnerTier;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.potion.PotionEffect;

import java.util.Collections;
import java.util.List;

public class Wraith extends UnderworldBoss {

    @ConfigValue
    private String reward = "MYTHIC_KEY";
    @ConfigValue
    private double minExp = 500.0;
    @ConfigValue
    private double maxExp = 750.0;
    @ConfigValue
    private int health = 300;
    @ConfigValue
    private double chanceToGetKey = 0.5;

    @Override
    public String getName() {
        return "Wraith";
    }

    @Override
    public String getBossDisplayName() {
        return "&fTier &bIII &8\u2758 &fWraith {health}";
    }

    @Override
    public String getSpawnEggName() {
        return "&8Wraith " + this.getWaveSpawnerTier().getFormatedName();
    }

    @Override
    public BossGear getBossGear() {
        return BossGear.builder()
                .helmet(new ItemBuilder(SkullUtils.getSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYWVhMDM0MDc2Y2ExMDk1OWRlOWQ1NDFjODE3Y2QyOGQyYThiMGFhZDdkOGE4YWZjMmI1NDI1M2Y2ZjBmZWQzIn19fQ==")))
                .chestplate(new ItemBuilder(Material.LEATHER_CHESTPLATE).setLeatherArmorColor(Color.WHITE))
                .leggings(new ItemBuilder(Material.LEATHER_LEGGINGS).setLeatherArmorColor(Color.WHITE))
                .boots(new ItemBuilder(Material.LEATHER_BOOTS).setLeatherArmorColor(Color.WHITE))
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
        return Collections.emptyList();
    }

    @Override
    public EntityType getEntityType() {
        return EntityType.SKELETON;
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
                .outgoingDamageIncrease(20)
                .build();
    }

    @Override
    protected BossPhaseInfo getPhaseTwo() {
        return BossPhaseInfo.builder()
                .outgoingDamageIncrease(20)
                .build();
    }

    @Override
    protected BossPhaseInfo getPhaseThree() {
        return BossPhaseInfo.builder()
                .outgoingDamageIncrease(20)
                .build();
    }

    @Override
    protected void afterSpawn(LivingEntity livingEntity) {

    }

    @Override
    public WaveSpawnerTier getWaveSpawnerTier() {
        return WaveSpawnerTier.TIER_III;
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
