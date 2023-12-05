package net.crankedpvp.bosses.bosses;

import net.crankedpvp.bosses.interfaces.Incrementable;
import net.crankedpvp.bosses.interfaces.TrapAttributes;
import net.crankedpvp.bosses.interfaces.WarzoneOnly;
import net.crankedpvp.bosses.struct.*;
import net.crankedpvp.loottable.struct.LootTableType;
import org.bukkit.Sound;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.Arrays;
import java.util.List;

public class CrankedGuardian extends Boss implements TrapAttributes, Incrementable, WarzoneOnly {
    @Override
    public String getName() {
        return "Cranked Guardian";
    }

    @Override
    public String getBossDisplayName() {
        return "&e&lCranked Guardian &8| {health}";
    }

    @Override
    public String getSpawnEggName() {
        return "&e&lCranked Guardian";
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
                "&e&lLORE",
                "&7&oA lost golem from the village",
                "&7&oof estupia, wandered into the",
                "&7&olands of cranked and guards it",
                "&7&owith his life to this very day..",
                "",
                "&e&lINFO",
                " &f• Difficulty: &c&lHARD",
                " &f• Warzone Only: &a&lTRUE"
        );
    }

    @Override
    public BossAttributes getAttributes() {
        return BossAttributes.builder().build();
    }

    @Override
    public Short getSpawnEggId() {
        return 56;
    }

    @Override
    public Sound getSpawnSound() {
        return Sound.IRONGOLEM_WALK;
    }

    @Override
    public Sound getDeathSound() {
        return Sound.IRONGOLEM_DEATH;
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
        return EntityType.IRON_GOLEM;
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
        return 2;
    }

    @Override
    public double getMaxHealth() {
        return 350.0D;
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
                .outgoingDamageIncrease(250)
                .incomingDamageDecrease(5)
                .abilities(Arrays.asList(BossAbilities.DAMAGE_TICK, BossAbilities.LIGHTNING_STRIKE, BossAbilities.LAUNCH))
                .build();
    }

    @Override
    protected BossPhaseInfo getPhaseTwo() {
        return BossPhaseInfo.builder()
                .outgoingDamageIncrease(500)
                .incomingDamageDecrease(5)
                .abilities(Arrays.asList(BossAbilities.KNOCKBACK, BossAbilities.DAMAGE_TICK, BossAbilities.LIGHTNING_STRIKE, BossAbilities.SHOOT_ARROW))
                .build();
    }

    @Override
    protected BossPhaseInfo getPhaseThree() {
        return BossPhaseInfo.builder()
                .outgoingDamageIncrease(1000)
                .incomingDamageDecrease(5)
                .abilities(Arrays.asList(BossAbilities.TRAP, BossAbilities.PULL, BossAbilities.KNOCKBACK, BossAbilities.DAMAGE_TICK, BossAbilities.LIGHTNING_STRIKE, BossAbilities.SHOOT_ARROW, BossAbilities.LAUNCH))
                .build();
    }

    @Override
    protected void afterSpawn(LivingEntity livingEntity) {

    }



    @Override
    public String getSubTitle() {
        return "The cranked guardian has trapped you";
    }

    @Override
    public double getTickDamage() {
        return 3;
    }

    @Override
    public int getCooldownLength() {
        return 15;
    }


}
