package net.crankedpvp.bosses.bosses;

import net.crankedpvp.bosses.interfaces.Incrementable;
import net.crankedpvp.bosses.interfaces.TrapAttributes;
import net.crankedpvp.bosses.struct.*;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.SkullUtils;
import net.crankedpvp.loottable.struct.LootTableType;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Skeleton;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.Arrays;
import java.util.List;

public class Cranker extends Boss implements TrapAttributes, Incrementable {
    @Override
    public String getName() {
        return "Cranker";
    }

    @Override
    public String getBossDisplayName() {
        return "&4&lCranker &8| {health}";
    }

    @Override
    public String getSpawnEggName() {
        return "&c&ki&4✧&c&ki&r &4&lCranker &c&ki&4✧&c&ki&r";
    }

    @Override
    public BossGear getBossGear() {
        return BossGear.builder()
                .helmet(new ItemBuilder(SkullUtils.getSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNDdjYTc4ODNiMWI5YjJiYjU4OGUxYTcxZDMzYjI5MjNiN2M3OTI2ZGZiYTZkYjEzNDE0MzM5OTYxMTM2ZmRkOCJ9fX0=")))
                .weapon(new ItemBuilder(Material.DIAMOND_SWORD).addEnchantment(Enchantment.DAMAGE_ALL, 5))
                .chestplate(new ItemBuilder(Material.LEATHER_CHESTPLATE).setLeatherArmorColor(Color.RED).setGlowing())
                .leggings(new ItemBuilder(Material.LEATHER_LEGGINGS).setLeatherArmorColor(Color.RED).setGlowing())
                .boots(new ItemBuilder(Material.LEATHER_BOOTS).setLeatherArmorColor(Color.RED).setGlowing())
                .build();
    }

    @Override
    public List<String> getSpawnEggLore() {
        return Arrays.asList(
                "&7This monster egg contains a",
                "&cdangerous &7warzone boss.",
                "",
                "&4&lLORE",
                "&7&oAn allegedly impossible boss",
                "&7&ofrom early 2018... are you able",
                "&7&oto defeat it now? Or will it",
                "&7&ostill rule the world...?",
                "",
                "&4&lINFO",
                " &f• Difficulty: &4&lEXTREME",
                " &f• Warzone Only: &a&lTRUE"
        );
    }

    @Override
    public BossAttributes getAttributes() {
        return BossAttributes.builder().build();
    }

    @Override
    public Short getSpawnEggId() {
        return 67;
    }

    @Override
    public Sound getSpawnSound() {
        return Sound.WITHER_SPAWN;
    }

    @Override
    public Sound getDeathSound() {
        return Sound.WITHER_DEATH;
    }

    @Override
    public List<PotionEffect> getEffects() {
        return Arrays.asList(new PotionEffect(PotionEffectType.FIRE_RESISTANCE, Integer.MAX_VALUE, 0, true, false),
                new PotionEffect(PotionEffectType.SPEED, Integer.MAX_VALUE, 4, true, false),
                new PotionEffect(PotionEffectType.FAST_DIGGING, Integer.MAX_VALUE, 4, true, false)
        );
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
        return LootTableType.SEASON_KEY;
    }

    @Override
    public int getRewardAmount() {
        return 5;
    }

    @Override
    public double getMaxHealth() {
        return 1000.0D;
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
    public boolean showsInGui() {
        return true;
    }

    @Override
    protected BossPhaseInfo getPhaseOne() {
        return BossPhaseInfo.builder()
                .outgoingDamageIncrease(650)
                .abilities(Arrays.asList(
                        BossAbilities.LIGHTNING_STRIKE,
                        BossAbilities.PULL,
                        BossAbilities.KNOCKBACK,
                        BossAbilities.DAMAGE_TICK,
                        BossAbilities.SHOOT_ARROW,
                        BossAbilities.LAUNCH
                ))
                .build();
    }

    @Override
    protected BossPhaseInfo getPhaseTwo() {
        return BossPhaseInfo.builder()
                .outgoingDamageIncrease(1000)
                .abilities(Arrays.asList(
                        BossAbilities.LIGHTNING_STRIKE,
                        BossAbilities.TRAP,
                        BossAbilities.PULL,
                        BossAbilities.KNOCKBACK,
                        BossAbilities.DAMAGE_TICK,
                        BossAbilities.SHOOT_ARROW,
                        BossAbilities.LAUNCH
                ))
                .build();
    }

    @Override
    protected BossPhaseInfo getPhaseThree() {
        return BossPhaseInfo.builder()
                .outgoingDamageIncrease(1500)
                .incomingDamageDecrease(5)
                .abilities(Arrays.asList(
                        BossAbilities.LIGHTNING_STRIKE,
                        BossAbilities.TRAP,
                        BossAbilities.PULL,
                        BossAbilities.KNOCKBACK,
                        BossAbilities.DAMAGE_TICK,
                        BossAbilities.SHOOT_ARROW,
                        BossAbilities.LAUNCH
                ))
                .build();
    }

    @Override
    protected void afterSpawn(LivingEntity livingEntity) {
        ((Skeleton) livingEntity).setSkeletonType(Skeleton.SkeletonType.WITHER);
    }



    @Override
    public String getSubTitle() {
        return "Your &csoul &7is mine... love, &4Cranker";
    }

    @Override
    public double getTickDamage() {
        return 4;
    }

    @Override
    public int getCooldownLength() {
        return 18;
    }

}
