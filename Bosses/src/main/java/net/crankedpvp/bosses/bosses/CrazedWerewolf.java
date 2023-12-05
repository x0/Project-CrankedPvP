package net.crankedpvp.bosses.bosses;

import net.crankedpvp.bosses.interfaces.Incrementable;
import net.crankedpvp.bosses.struct.*;
import net.crankedpvp.loottable.struct.LootTableType;
import org.bukkit.Sound;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Wolf;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class CrazedWerewolf extends Boss implements Incrementable {
    @Override
    public String getName() {
        return "Crazed Werewolf";
    }

    @Override
    public String getBossDisplayName() {
        return "&b&lCrazed Werewolf &8| {health}";
    }

    @Override
    public String getSpawnEggName() {
        return "&b&lCrazed Werewolf Spawn Egg";
    }

    @Override
    public BossGear getBossGear() {
        return null;
    }

    @Override
    public List<String> getSpawnEggLore() {
        return Arrays.asList(
                "&7This monster egg contains a",
                "&cdangerous &7warzone boss.",
                "",
                "&b&lLORE",
                "&7&oA werewolf would usually stay with",
                "&7&oit's pack, with it's family..",
                "&7&oUnless it was crazy, and had unusual",
                "&7&oideas and intentions...",
                "",
                "&b&lINFO",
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
        return 95;
    }

    @Override
    public Sound getSpawnSound() {
        return Sound.WOLF_BARK;
    }

    @Override
    public Sound getDeathSound() {
        return Sound.WOLF_DEATH;
    }

    @Override
    public List<PotionEffect> getEffects() {
        return Arrays.asList(new PotionEffect(PotionEffectType.FIRE_RESISTANCE, Integer.MAX_VALUE, 0, true, false),
                new PotionEffect(PotionEffectType.SPEED, Integer.MAX_VALUE, 2, true, false));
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
        return LootTableType.MYTHIC_KEY;
    }

    @Override
    public int getRewardAmount() {
        return 3;
    }

    @Override
    public double getMaxHealth() {
        return 300.0D;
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
        ((Wolf) livingEntity).setAngry(true);
    }


}
