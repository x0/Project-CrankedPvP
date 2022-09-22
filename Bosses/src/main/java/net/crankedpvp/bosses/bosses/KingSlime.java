package net.crankedpvp.bosses.bosses;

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

public class KingSlime extends Boss {
    @Override
    public String getName() {
        return "King Slime";
    }

    @Override
    public String getBossDisplayName() {
        return "&e&lKing Slime &8| &7{health}";
    }

    @Override
    public String getSpawnEggName() {
        return "&e&lKing Slime";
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
                "&7&oAn enormous slime, rumored to be",
                "&7&othe king of all slimes in the",
                "&7&oCosmoverse. Apparently he has",
                "&7&oanger issues. Be warned...",
                "",
                "&e&lDIFFICULTY",
                "&eUltimate"
        );
    }

    @Override
    public BossAttributes getAttributes() {
        return null;
    }

    @Override
    public Short getSpawnEggId() {
        return 55;
    }

    @Override
    public Sound getSpawnSound() {
        return Sound.SLIME_WALK;
    }

    @Override
    public Sound getDeathSound() {
        return Sound.SLIME_ATTACK;
    }

    @Override
    public List<PotionEffect> getEffects() {
        return Collections.singletonList(new PotionEffect(PotionEffectType.FIRE_RESISTANCE, Integer.MAX_VALUE, 0, true, false));
    }

    @Override
    public EntityType getEntityType() {
        return EntityType.SLIME;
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
    protected BossPhaseInfo getPhaseOne() {
        return BossPhaseInfo.builder()
                .outgoingDamageIncrease(5)
                .incomingDamageDecrease(5)
                .build();
    }

    @Override
    protected BossPhaseInfo getPhaseTwo() {
        return BossPhaseInfo.builder()
                .outgoingDamageIncrease(15)
                .incomingDamageDecrease(10)
                .build();
    }

    @Override
    protected BossPhaseInfo getPhaseThree() {
        return BossPhaseInfo.builder()
                .outgoingDamageIncrease(35)
                .incomingDamageDecrease(15)
                .build();
    }

    @Override
    protected void afterSpawn(LivingEntity livingEntity) {
    }
}
