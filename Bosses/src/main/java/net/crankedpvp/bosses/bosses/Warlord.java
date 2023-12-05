package net.crankedpvp.bosses.bosses;

import net.crankedpvp.bosses.interfaces.Incrementable;
import net.crankedpvp.bosses.struct.*;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.loottable.struct.LootTableType;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Warlord extends Boss implements Incrementable {
    @Override
    public String getName() {
        return "Warlord";
    }

    @Override
    public String getBossDisplayName() {
        return "&c&lWarlord &8| {health}";
    }

    @Override
    public String getSpawnEggName() {
        return "&c&lWarlord Spawn Egg";
    }

    @Override
    public BossGear getBossGear() {
        return BossGear.builder()
                .weapon(new ItemBuilder(Material.GOLD_AXE))
                .helmet(new ItemBuilder(Material.GOLD_HELMET).setGlowing())
                .build();
    }

    @Override
    public List<String> getSpawnEggLore() {
        return Arrays.asList(
                "&7This monster egg contains a",
                "&cdangerous &7warzone boss.",
                "",
                "&c&lLORE",
                "&7&oAlthough it seems easy at first,",
                "&7&othe Warlord can be challenging",
                "&7&oat times, don't underestimate it",
                "",
                "&c&lINFO",
                " &f• Difficulty: &a&lEASY",
                " &f• Warzone Only: &c&lFALSE"
        );
    }

    @Override
    public BossAttributes getAttributes() {
        return BossAttributes.builder().build();
    }

    @Override
    public Short getSpawnEggId() {
        return 54;
    }

    @Override
    public Sound getSpawnSound() {
        return Sound.ZOMBIE_WOODBREAK;
    }

    @Override
    public Sound getDeathSound() {
        return Sound.ZOMBIE_DEATH;
    }

    @Override
    public List<PotionEffect> getEffects() {
        return Arrays.asList(new PotionEffect(PotionEffectType.FIRE_RESISTANCE, Integer.MAX_VALUE, 0, true, false),
                new PotionEffect(PotionEffectType.SPEED, Integer.MAX_VALUE, 1, true, false));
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
        return LootTableType.MYTHIC_KEY;
    }

    @Override
    public int getRewardAmount() {
        return 3;
    }

    @Override
    public double getMaxHealth() {
        return 250.0D;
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
    public boolean showsInGui() {
        return true;
    }

    @Override
    protected BossPhaseInfo getPhaseOne() {
        return BossPhaseInfo.builder()
                .outgoingDamageIncrease(30)
                .incomingDamageDecrease(5)
                .abilities(Collections.singletonList(BossAbilities.DAMAGE_TICK))
                .build();
    }

    @Override
    protected BossPhaseInfo getPhaseTwo() {
        return BossPhaseInfo.builder()
                .outgoingDamageIncrease(60)
                .incomingDamageDecrease(10)
                .abilities(Collections.singletonList(BossAbilities.DAMAGE_TICK))
                .build();
    }

    @Override
    protected BossPhaseInfo getPhaseThree() {
        return BossPhaseInfo.builder()
                .outgoingDamageIncrease(90)
                .incomingDamageDecrease(15)
                .abilities(Collections.singletonList(BossAbilities.DAMAGE_TICK))
                .build();
    }

    @Override
    protected void afterSpawn(LivingEntity livingEntity) {

    }


}
