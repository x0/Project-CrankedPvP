package net.crankedpvp.underworld.struct.mobs.bosses;

import net.crankedpvp.bosses.struct.BossAttributes;
import net.crankedpvp.bosses.struct.BossGear;
import net.crankedpvp.bosses.struct.BossPhaseInfo;
import net.crankedpvp.bosses.struct.BossRewardSystem;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.SkullUtils;
import net.crankedpvp.cratekeys.enums.CrateType;
import net.crankedpvp.underworld.struct.mobs.UnderworldBoss;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawnerTier;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Demon extends UnderworldBoss {
    @Override
    public String getName() {
        return "Demon";
    }

    @Override
    public String getBossDisplayName() {
        return "&fTier &7I &8\u2758 &fDemon {health}";
    }

    @Override
    public String getSpawnEggName() {
        return "&cDemon";
    }

    @Override
    public BossGear getBossGear() {
        return BossGear.builder()
                .helmet(new ItemBuilder(SkullUtils.getSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTVlNGZkZmI5NjE3MzFjYmI3MTMxMWE2NzQzNDRhZGUzOWQ5MTFkM2M4ZGI4MzhkYTFjMDk5ODFhYmMzMDc1OCJ9fX0=")))
                .chestplate(new ItemBuilder(Material.LEATHER_CHESTPLATE).setLeatherArmorColor(Color.RED))
                .leggings(new ItemBuilder(Material.LEATHER_LEGGINGS).setLeatherArmorColor(Color.RED))
                .boots(new ItemBuilder(Material.LEATHER_BOOTS).setLeatherArmorColor(Color.RED))
                .weapon(new ItemBuilder(Material.GOLD_AXE))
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
    public List<PotionEffect> getEffects() {
        return Collections.singletonList(new PotionEffect(PotionEffectType.SPEED, Integer.MAX_VALUE, 1, true, false));
    }

    @Override
    public EntityType getEntityType() {
        return EntityType.PIG_ZOMBIE;
    }

    @Override
    public boolean isBaby() {
        return false;
    }

    @Override
    public CrateType getCrateType() {
        return CrateType.BOSS_KEY;
    }

    @Override
    public int getRewardAmount() {
        return 1;
    }

    @Override
    public double getMaxHealth() {
        return 125;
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
                .incomingDamageDecrease(40)
                .outgoingDamageIncrease(20)
                .build();
    }

    @Override
    protected BossPhaseInfo getPhaseTwo() {
        return BossPhaseInfo.builder()
                .incomingDamageDecrease(40)
                .outgoingDamageIncrease(20)
                .build();
    }

    @Override
    protected BossPhaseInfo getPhaseThree() {
        return BossPhaseInfo.builder()
                .incomingDamageDecrease(40)
                .outgoingDamageIncrease(20)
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
        return 55.0;
    }

    @Override
    public double getMaxExp() {
        return 95.0;
    }
}
