package net.crankedpvp.bosses.bosses;

import net.crankedpvp.bosses.interfaces.Incrementable;
import net.crankedpvp.bosses.interfaces.TrapAttributes;
import net.crankedpvp.bosses.struct.*;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.loottable.struct.LootTableType;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.Arrays;
import java.util.List;

public class PlagueBloater extends Boss implements TrapAttributes, Incrementable {
    @Override
    public String getName() {
        return "Plague Bloater";
    }

    @Override
    public String getBossDisplayName() {
        return "&2&lPlague Bloater &8| {health}";
    }

    @Override
    public String getSpawnEggName() {
        return "&2&lPlague Bloater";
    }

    @Override
    public BossGear getBossGear() {
        return BossGear.builder()
                .weapon(new ItemBuilder(Material.DIAMOND_AXE).addEnchantment(Enchantment.DAMAGE_ALL, 5).setGlowing())
                .helmet(new ItemBuilder(Material.DIAMOND_HELMET).setGlowing())
                .chestplate(new ItemBuilder(Material.DIAMOND_CHESTPLATE).setGlowing())
                .leggings(new ItemBuilder(Material.DIAMOND_LEGGINGS).setGlowing())
                .boots(new ItemBuilder(Material.DIAMOND_BOOTS).setGlowing())
                .build();
    }

    @Override
    public List<String> getSpawnEggLore() {
        return Arrays.asList(
                "&7This monster egg contains a",
                "&cdangerous &7warzone boss.",
                "",
                "&2&lLORE",
                "&7&oThe host vessel of the most deadly",
                "&7&oplague virus strain ever",
                "&7&odiscovered. Wherever this",
                "&7&oabomination goes, death soon",
                "&7&ofollows. stay weary..",
                "",
                "&2&lDIFFICULTY",
                "&2Ultimate"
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
        return Arrays.asList(
                new PotionEffect(PotionEffectType.FIRE_RESISTANCE, Integer.MAX_VALUE, 0, true, false),
                new PotionEffect(PotionEffectType.SPEED, Integer.MAX_VALUE, 2, true, false)
        );
    }

    @Override
    public EntityType getEntityType() {
        return EntityType.GIANT;
    }

    @Override
    public boolean isBaby() {
        return false;
    }

    @Override
    public LootTableType getLootTableType() {
        return LootTableType.LEGENDARY_KEY;
    }

    @Override
    public int getRewardAmount() {
        return 2;
    }

    @Override
    public double getMaxHealth() {
        return 2500.0D;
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
                .incomingDamageDecrease(10)
                .build();
    }

    @Override
    protected BossPhaseInfo getPhaseTwo() {
        return BossPhaseInfo.builder()
                .outgoingDamageIncrease(500)
                .incomingDamageDecrease(20)
                .build();
    }

    @Override
    protected BossPhaseInfo getPhaseThree() {
        return BossPhaseInfo.builder()
                .outgoingDamageIncrease(1000)
                .incomingDamageDecrease(30)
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
        return 5;
    }

    @Override
    public int getCooldownLength() {
        return 12;
    }
}
