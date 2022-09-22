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

public class TreasureGoblin extends Boss {
    @Override
    public String getName() {
        return "Treasure Goblin";
    }

    @Override
    public String getBossDisplayName() {
        return "&6&lTreasure Goblin";
    }

    @Override
    public String getSpawnEggName() {
        return "&6&lTreasure Goblin";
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
                "&7&oTreasure Goblin.. back from",
                "&7&othe dead, he's here scavenging",
                "&7&ofor treasures his family left",
                "&7&obehind in 2018.. take more from him",
                "",
                "&6&lDIFFICULTY",
                "&6Event"
        );
    }

    @Override
    public BossAttributes getAttributes() {
        return null;
    }

    @Override
    public Short getSpawnEggId() {
        return 54;
    }

    @Override
    public Sound getSpawnSound() {
        return Sound.ZOMBIE_PIG_ANGRY;
    }

    @Override
    public Sound getDeathSound() {
        return Sound.ZOMBIE_PIG_DEATH;
    }

    @Override
    public List<PotionEffect> getEffects() {
        return Collections.singletonList(new PotionEffect(PotionEffectType.FIRE_RESISTANCE, Integer.MAX_VALUE, 0, true, false));
    }

    @Override
    public EntityType getEntityType() {
        return EntityType.ZOMBIE;
    }

    @Override
    public boolean isBaby() {
        return true;
    }

    @Override
    public LootTableType getLootTableType() {
        return LootTableType.RARE_KEY;
    }

    @Override
    public double getMaxHealth() {
        return 25.0D;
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
                .abilities(Collections.singletonList(BossAbilities.TREASURE_GOBLIN_LOOT))
                .build();
    }

    @Override
    protected BossPhaseInfo getPhaseTwo() {
        return BossPhaseInfo.builder()
                .abilities(Collections.singletonList(BossAbilities.TREASURE_GOBLIN_LOOT))
                .build();
    }

    @Override
    protected BossPhaseInfo getPhaseThree() {
        return BossPhaseInfo.builder()
                .abilities(Collections.singletonList(BossAbilities.TREASURE_GOBLIN_LOOT))
                .build();
    }

    @Override
    protected void afterSpawn(LivingEntity livingEntity) {
    }
}
