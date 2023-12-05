package net.crankedpvp.bosses.bosses;

import net.crankedpvp.bosses.interfaces.Incrementable;
import net.crankedpvp.bosses.struct.*;
import net.crankedpvp.loottable.struct.LootTableType;
import org.bukkit.Sound;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Slime;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Slimicle extends Boss implements Incrementable {
    @Override
    public String getName() {
        return "Slimicle";
    }

    @Override
    public String getBossDisplayName() {
        return "&a&lSlimicle &8| {health}";
    }

    @Override
    public String getSpawnEggName() {
        return "&a&lSlimicle Spawn Egg";
    }

    @Override
    public BossGear getBossGear() {
        return BossGear.builder()
                .build();
    }

    @Override
    public List<String> getSpawnEggLore() {
        return Arrays.asList(
                "&7This monster egg contains a",
                "&cdangerous &7warzone boss.",
                "",
                "&a&lLORE",
                "&7&oA child of the King Slime",
                "&7&oWill it hold the same power",
                "&7&oas it's ancestors? Let's hope",
                "&7&oit doesn't...",
                "",
                "&a&lINFO",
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
        return Arrays.asList(new PotionEffect(PotionEffectType.FIRE_RESISTANCE, Integer.MAX_VALUE, 0, true, false),
                new PotionEffect(PotionEffectType.SPEED, Integer.MAX_VALUE, 1, true, false));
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
        return 2;
    }

    @Override
    public double getMaxHealth() {
        return 400.0D;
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
                .incomingDamageDecrease(15)
                .abilities(Collections.singletonList(BossAbilities.DAMAGE_TICK))
                .build();
    }

    @Override
    protected BossPhaseInfo getPhaseThree() {
        return BossPhaseInfo.builder()
                .outgoingDamageIncrease(90)
                .incomingDamageDecrease(30)
                .abilities(Collections.singletonList(BossAbilities.DAMAGE_TICK))
                .build();
    }

    @Override
    protected void afterSpawn(LivingEntity livingEntity) {
        ((Slime)livingEntity).setSize(4);

    }



}
