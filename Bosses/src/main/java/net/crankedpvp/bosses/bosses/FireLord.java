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
import java.util.Collections;
import java.util.List;

public class FireLord extends Boss implements Incrementable {
    @Override
    public String getName() {
        return "Fire Lord";
    }

    @Override
    public String getBossDisplayName() {
        return "&6&lFire Lord &8| {health}";
    }

    @Override
    public String getSpawnEggName() {
        return "&6&lFire Lord Spawn Egg";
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
                "&6&lLORE",
                "&7&oHow did the fire lord escape",
                "&7&othe nether? Who knows, but it",
                "&7&odoesn't matter.. it's here now.",
                "",
                "&6&lINFO",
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
        return 61;
    }

    @Override
    public Sound getSpawnSound() {
        return Sound.BLAZE_BREATH;
    }

    @Override
    public Sound getDeathSound() {
        return Sound.BLAZE_DEATH;
    }

    @Override
    public List<PotionEffect> getEffects() {
        return Arrays.asList(new PotionEffect(PotionEffectType.FIRE_RESISTANCE, Integer.MAX_VALUE, 0, true, false),
                new PotionEffect(PotionEffectType.SPEED, Integer.MAX_VALUE, 1, true, false));
    }

    @Override
    public EntityType getEntityType() {
        return EntityType.BLAZE;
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
        return 350.0D;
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
