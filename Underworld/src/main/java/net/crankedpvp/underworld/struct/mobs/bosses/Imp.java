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
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Imp extends UnderworldBoss {

    @ConfigValue
    private String reward = "MYTHIC_KEY";
    @ConfigValue
    private double minExp = 100.0;
    @ConfigValue
    private double maxExp = 250.0;
    @ConfigValue
    private int health = 25;
    @ConfigValue
    private double chanceToGetKey = 0.5;

    private static final String[] headSkins = new String[] {
            "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzVhNWVjZjNkMGIwNjU5OWE1NmY2NDhiZjY0MzM1OWUwZTg0YTg1MjVhM2UwMzYwNTQ1OTgyOTc3Mjk1ODY4NyJ9fX0=",
            "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNWE3ZDU5NGUxODc4MjYyOWVjMTIwYWFlODBmZjg2OWJmMTg1ZTMwYzg5OWEyZmEzYzNiN2U1ZTk4NzAwNTE3In19fQ==",
            "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNWUwMGI3MzMzMmQ1ZDc2Yzc0NzY2ODAyOTZiNGMzNmNiZmQ3YWM1MDI0NjMyYjcyYjVmMDQ1NjQ4YTRlMDVkYiJ9fX0=",
            "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTMzMzBhZGMxNTZkOTlhOGYxZTQzM2RjMDMxODNjMzBmMDI3YmE2NWJkZjM5NWIwODI3ZWZjY2ZjZWRlNDJkMSJ9fX0=",
            "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMWVkODBiZjk5ZGZiMDc1MTkyYjAyYTVkZDZiZjkxZWRkZDRjYjFmNDgxODkyMzIxMjExZmUyMTQyZDlkZjIyYyJ9fX0=",
            "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNzhjNGE2NDFmMDE1N2ZlZTNmMzhkYmM5YmY2OWE0MmE0MjhlNzQ1MDMxM2IxZTRlMGJlMTJiZGFhMDYifX19",
            "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTFhOWZjNDY5ZmRhM2RmMjk3M2JlNjkzM2VhMTdlMWMxYTJhNDRmMTQ2OGU2NmNlYmI4N2FiOTM0OWEzYzA0In19fQ==",
            "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNmE5ZjAwNDZkYTQ1ZGYzNjM2YzE3OGJjZGViYjEyMWRiNGJkMTQ3M2Y2ZDQ5NWFjNDk3MmQyYzM3YTNhMTM0MyJ9fX0="
    };

    @Override
    public String getName() {
        return "Imp";
    }

    @Override
    public String getBossDisplayName() {
        return "&fTier &7I &8\u2758 &fImp {health}";
    }

    @Override
    public String getSpawnEggName() {
        return "&cImp " + this.getWaveSpawnerTier().getFormatedName();
    }

    @Override
    public BossGear getBossGear() {
        return BossGear.builder()
                .boots(new ItemBuilder(Material.GOLD_BOOTS))
                .leggings(new ItemBuilder(Material.GOLD_LEGGINGS))
                .chestplate(new ItemBuilder(Material.GOLD_CHESTPLATE))
                .weapon(new ItemBuilder(Material.GOLD_HOE))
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
                new PotionEffect(PotionEffectType.SPEED, Integer.MAX_VALUE, 1, true, false),
                new PotionEffect(PotionEffectType.INCREASE_DAMAGE, Integer.MAX_VALUE, 0, true, false)
        );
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
                .build();
    }

    @Override
    protected BossPhaseInfo getPhaseTwo() {
        return BossPhaseInfo.builder()
                .potionEffects(Collections.singletonList(new PotionEffect(PotionEffectType.SPEED, Integer.MAX_VALUE, 2, true, false)))
                .build();
    }

    @Override
    protected BossPhaseInfo getPhaseThree() {
        return BossPhaseInfo.builder()
                .potionEffects(Collections.singletonList(new PotionEffect(PotionEffectType.SPEED, Integer.MAX_VALUE, 3, true, false)))
                .build();
    }

    @Override
    protected void afterSpawn(LivingEntity livingEntity) {
        livingEntity.getEquipment().setHelmet(new ItemBuilder(SkullUtils.getSkull(this.getRandomHead())).build());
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

    public String getRandomHead() {
        Random random = new Random();
        return headSkins[random.nextInt(headSkins.length)];
    }
}
