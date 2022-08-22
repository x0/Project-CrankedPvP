package net.crankedpvp.bosses.bosses;

import net.crankedpvp.bosses.abilities.LightningStrike;
import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.bosses.struct.BossAttributes;
import net.crankedpvp.bosses.struct.BossGear;
import net.crankedpvp.bosses.struct.BossPhaseInfo;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.loottable.struct.LootTableType;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class TierOneDemon extends Boss {

    @Override
    public String getName() {
        return "Tier One Demon";
    }

    @Override
    public String getBossDisplayName() {
        return "&7Tier &4I &8| &7Demon {health}";
    }

    @Override
    public String getSpawnEggName() {
        return "&7Tier &4I &8| &7Demon";
    }

    @Override
    public BossGear getBossGear() {
        return BossGear.builder()
                .weapon(new ItemBuilder(Material.STONE_SWORD))
                .helmet(new ItemBuilder(Material.PUMPKIN))
                .chestplate(new ItemBuilder(Material.LEATHER_CHESTPLATE).setLeatherArmorColor(Color.BLACK))
                .leggings(new ItemBuilder(Material.LEATHER_LEGGINGS).setLeatherArmorColor(Color.BLACK))
                .boots(new ItemBuilder(Material.LEATHER_BOOTS).setLeatherArmorColor(Color.BLACK))
                .build();
    }

    @Override
    public List<String> getSpawnEggLore() {
        return Arrays.asList("", "");
    }

    @Override
    public BossAttributes getAttributes() {
        return BossAttributes.builder()
                .immuneToMagicDamage(true)
                .immuneToFireDamage(true)
                .immuneToFallDamage(true)
                .immuneToProjectileDamage(true)
                .build();
    }

    @Override
    public Short getSpawnEggId() {
        return 60;
    }

    @Override
    public Sound getSpawnSound() {
        return Sound.ANVIL_BREAK;
    }

    @Override
    public Sound getDeathSound() {
        return Sound.ITEM_PICKUP;
    }

    @Override
    public List<PotionEffect> getEffects() {
        return Collections.singletonList(new PotionEffect(PotionEffectType.FIRE_RESISTANCE, Integer.MAX_VALUE, 0, true, false));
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
    public double getMaxHealth() {
        return 100.0;
    }

    @Override
    protected BossPhaseInfo getPhaseOne() {
        return BossPhaseInfo.builder()
                .incomingDamageDecrease(5)
                .outgoingDamageIncrease(5)
                .abilities(Arrays.asList(new LightningStrike()))
                .build();
    }

    @Override
    protected BossPhaseInfo getPhaseTwo() {
        return BossPhaseInfo.builder()
                .incomingDamageDecrease(6)
                .outgoingDamageIncrease(6)
                .abilities(Arrays.asList(new LightningStrike()))
                .build();
    }

    @Override
    protected BossPhaseInfo getPhaseThree() {
        return BossPhaseInfo.builder()
                .incomingDamageDecrease(8)
                .outgoingDamageIncrease(8)
                .abilities(Arrays.asList(new LightningStrike()))
                .build();
    }

    @Override
    protected void afterSpawn(LivingEntity livingEntity) {

    }
}
