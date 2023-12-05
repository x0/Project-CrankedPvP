package net.crankedpvp.bosses.bosses;

import net.crankedpvp.bosses.interfaces.Incrementable;
import net.crankedpvp.bosses.struct.*;
import net.crankedpvp.loottable.struct.LootTableType;
import org.bukkit.Sound;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.Arrays;
import java.util.List;

public class BroodMother extends Boss implements Incrementable {
    @Override
    public String getName() {
        return "Brood Mother";
    }

    @Override
    public String getBossDisplayName() {
        return "&5&lBrood Mother &8| {health}";
    }

    @Override
    public String getSpawnEggName() {
        return "&5&lBrood Mother";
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
                "&5&lLORE",
                "&7&oA profound spider lost from",
                "&7&oits counterparts in the cavern",
                "&7&olayer of the Cosmoverse.",
                "&7&oAlthough, it's still a fighter..",
                "",
                "&5&lINFO",
                " &f• Difficulty: &e&lMEDIUM",
                " &f• Warzone Only: &c&lFALSE"
        );
    }

    @Override
    public BossAttributes getAttributes() {
        return BossAttributes.builder().build();
    }

    @Override
    public Short getSpawnEggId() {
        return 52;
    }

    @Override
    public Sound getSpawnSound() {
        return Sound.SPIDER_WALK;
    }

    @Override
    public Sound getDeathSound() {
        return Sound.SPIDER_DEATH;
    }

    @Override
    public List<PotionEffect> getEffects() {
        return Arrays.asList(new PotionEffect(PotionEffectType.FIRE_RESISTANCE, Integer.MAX_VALUE, 0, true, false),
                new PotionEffect(PotionEffectType.SPEED, Integer.MAX_VALUE, 2, true, false));
    }

    @Override
    public EntityType getEntityType() {
        return EntityType.SPIDER;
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
        return 5;
    }

    @Override
    public double getMaxHealth() {
        return 500.0D;
    }

    @Override
    public boolean showDeathMessage() {
        return false;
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
                .abilities(Arrays.asList(BossAbilities.BROOD_MOTHER_BLIND, BossAbilities.BROOD_MOTHER_MINION, BossAbilities.DAMAGE_TICK))
                .build();
    }

    @Override
    protected BossPhaseInfo getPhaseTwo() {
        return BossPhaseInfo.builder()
                .outgoingDamageIncrease(500)
                .incomingDamageDecrease(10)
                .abilities(Arrays.asList(BossAbilities.BROOD_MOTHER_BLIND, BossAbilities.PULL, BossAbilities.DAMAGE_TICK, BossAbilities.BROOD_MOTHER_MINION))
                .build();
    }

    @Override
    protected BossPhaseInfo getPhaseThree() {
        return BossPhaseInfo.builder()
                .outgoingDamageIncrease(1000)
                .incomingDamageDecrease(15)
                .abilities(Arrays.asList(BossAbilities.BROOD_MOTHER_BLIND, BossAbilities.BROOD_MOTHER_WEB, BossAbilities.BROOD_MOTHER_MINION, BossAbilities.DAMAGE_TICK))
                .build();
    }

    @Override
    protected void afterSpawn(LivingEntity livingEntity) {

    }

}
