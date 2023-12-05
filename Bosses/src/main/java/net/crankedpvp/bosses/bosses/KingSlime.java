package net.crankedpvp.bosses.bosses;

import net.crankedpvp.bosses.interfaces.Incrementable;
import net.crankedpvp.bosses.struct.*;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.loottable.struct.LootTableType;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Slime;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class KingSlime extends Boss implements Incrementable {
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
        return BossGear.builder()
                .boots(new ItemBuilder(Material.DIAMOND_BOOTS))
                .leggings(new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .chestplate(new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .helmet(new ItemBuilder(Material.DIAMOND_HELMET))
                .build();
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
                "&e&lINFO",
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
    public int getRewardAmount() {
        return 5;
    }

    @Override
    public double getMaxHealth() {
        return 2000.0D;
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
                .incomingDamageDecrease(15)
                .abilities(Collections.singletonList(BossAbilities.KNOCKBACK))
                .build();
    }

    @Override
    protected BossPhaseInfo getPhaseTwo() {
        return BossPhaseInfo.builder()
                .outgoingDamageIncrease(500)
                .incomingDamageDecrease(30)
                .abilities(Arrays.asList(BossAbilities.DAMAGE_TICK))
                .build();
    }

    @Override
    protected BossPhaseInfo getPhaseThree() {
        return BossPhaseInfo.builder()
                .outgoingDamageIncrease(1000)
                .incomingDamageDecrease(50)
                .abilities(Arrays.asList(BossAbilities.HEAL, BossAbilities.DAMAGE_TICK))
                .build();
    }

    @Override
    protected void afterSpawn(LivingEntity livingEntity) {
        ((Slime)livingEntity).setSize(8);
    }


}
