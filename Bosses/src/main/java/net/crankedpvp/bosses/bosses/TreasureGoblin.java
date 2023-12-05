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
import java.util.List;

public class TreasureGoblin extends Boss implements Incrementable {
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
        return BossGear.builder()
                .boots(new ItemBuilder(Material.GOLD_BOOTS)).build();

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
                "&6&lINFO",
                " &f• Difficulty: &6&lEVENT",
                " &f• Warzone Only: &c&lFALSE"
        );
    }

    @Override
    public BossAttributes getAttributes() {
        return BossAttributes.builder().build();
    }

    @Override
    public Short getSpawnEggId() {
        return 62;
    }

    @Override
    public Sound getSpawnSound() {
        return Sound.ZOMBIE_PIG_IDLE;
    }

    @Override
    public Sound getDeathSound() {
        return Sound.ZOMBIE_PIG_DEATH;
    }

    @Override
    public List<PotionEffect> getEffects() {
        return Arrays.asList(new PotionEffect(PotionEffectType.FIRE_RESISTANCE, Integer.MAX_VALUE, 0, true, false),
                new PotionEffect(PotionEffectType.SPEED, Integer.MAX_VALUE, 2, true, false));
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
        return LootTableType.ABYSS_KEY;
    }

    @Override
    public int getRewardAmount() {
        return 1;
    }

    @Override
    public double getMaxHealth() {
        return 15.0D;
    }

    @Override
    public boolean showDeathMessage() {
        return true;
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
                .abilities(Arrays.asList(BossAbilities.TREASURE_GOBLIN_LOOT))
                .build();
    }

    @Override
    protected BossPhaseInfo getPhaseTwo() {
        return BossPhaseInfo.builder()
                .abilities(Arrays.asList(BossAbilities.TREASURE_GOBLIN_LOOT))
                .build();
    }

    @Override
    protected BossPhaseInfo getPhaseThree() {
        return BossPhaseInfo.builder()
                .abilities(Arrays.asList(BossAbilities.TREASURE_GOBLIN_LOOT))
                .build();
    }

    @Override
    protected void afterSpawn(LivingEntity livingEntity) {
    }


}
