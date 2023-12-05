package net.crankedpvp.bosses.bosses;

import net.crankedpvp.bosses.interfaces.Incrementable;
import net.crankedpvp.bosses.interfaces.TrapAttributes;
import net.crankedpvp.bosses.interfaces.WarzoneOnly;
import net.crankedpvp.bosses.struct.*;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.loottable.struct.LootTableType;
import org.bukkit.Color;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.Arrays;
import java.util.List;

public class Gauntlet extends Boss implements TrapAttributes, Incrementable, WarzoneOnly {
    @Override
    public String getName() {
        return "Gauntlet";
    }

    @Override
    public String getBossDisplayName() {
        return "&6&lThe Gauntlet &8| {health}";
    }

    @Override
    public String getSpawnEggName() {
        return "&6&lThe Gauntlet";
    }

    @Override
    public BossGear getBossGear() {
        return BossGear.builder()
                .weapon(new ItemBuilder(Material.GOLD_AXE).setGlowing())
                .helmet(new ItemBuilder(Material.STAINED_GLASS, 1, DyeColor.RED.getData()).setGlowing())
                .chestplate(new ItemBuilder(Material.LEATHER_CHESTPLATE).setLeatherArmorColor(Color.GRAY).setGlowing())
                .leggings(new ItemBuilder(Material.LEATHER_LEGGINGS).setLeatherArmorColor(Color.GRAY).setGlowing())
                .boots(new ItemBuilder(Material.LEATHER_BOOTS).setLeatherArmorColor(Color.GRAY).setGlowing())
                .build();
    }

    @Override
    public List<String> getSpawnEggLore() {
        return Arrays.asList(
                "&7This monster egg contains a",
                "&cdangerous &7warzone boss.",
                "",
                "&6&lLORE",
                "&7&oIt's no longer just a glove.",
                "&7&oThis is THE gauntlet. Good luck",
                "&7&ofighting him, you'll need it.",
                "&7&oThe gauntlet awakens...",
                "",
                "&6&lINFO",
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
                new PotionEffect(PotionEffectType.SPEED, Integer.MAX_VALUE, 3, true, false));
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
        return LootTableType.SEASON_KEY;
    }

    @Override
    public int getRewardAmount() {
        return 2;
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
    public boolean showsInGui() {
        return true;
    }

    @Override
    protected BossPhaseInfo getPhaseOne() {
        return BossPhaseInfo.builder()
                .outgoingDamageIncrease(650)
                .incomingDamageDecrease(20)
                .abilities(Arrays.asList(BossAbilities.LIGHTNING_STRIKE))

                .build();
    }

    @Override
    protected BossPhaseInfo getPhaseTwo() {
        return BossPhaseInfo.builder()
                .outgoingDamageIncrease(950)
                .incomingDamageDecrease(25)
                .abilities(Arrays.asList(BossAbilities.LIGHTNING_STRIKE, BossAbilities.TRAP, BossAbilities.DAMAGE_TICK))
                .build();
    }

    @Override
    protected BossPhaseInfo getPhaseThree() {
        return BossPhaseInfo.builder()
                .outgoingDamageIncrease(1400)
                .incomingDamageDecrease(50)
                .abilities(Arrays.asList(BossAbilities.LIGHTNING_STRIKE, BossAbilities.TRAP, BossAbilities.HEAL, BossAbilities.DAMAGE_TICK))
                .build();
    }

    @Override
    protected void afterSpawn(LivingEntity livingEntity) {

    }


    @Override
    public String getSubTitle() {
        return "The gauntlet boss has trapped you";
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
