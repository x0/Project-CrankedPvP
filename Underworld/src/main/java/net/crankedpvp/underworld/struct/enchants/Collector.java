package net.crankedpvp.underworld.struct.enchants;

import net.crankedpvp.bosses.BossPlugin;
import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDeathEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedutils.utils.PlayerUtils;
import net.crankedpvp.loottable.LootTableAPI;
import net.crankedpvp.underworld.struct.mobs.UnderworldBoss;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawner;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDeathEvent;

public class Collector extends WeaponDeathEventEnchant {

    @ConfigValue
    private double procChance = 0.01;

    public Collector() {
        super("Collector", EnchantTier.UNDERWORLD, 10, GearType.SWORD, "Get underworld chest loot from killing underworld mobs");
    }

    @Override
    public void runEntityDeathEvent(EntityDeathEvent event, Player killer, LivingEntity victim, int level) {
        if (!BossPlugin.getInstance().getBossManager().isBoss(victim)) return;
        Boss boss = BossPlugin.getInstance().getBossManager().getBoss(victim);
        if (!(boss instanceof UnderworldBoss)) return;
        if(Math.random() < this.procChance * level) {
            UnderworldBoss underworldBoss = ((UnderworldBoss) boss);
            WaveSpawner waveSpawner = underworldBoss.getWaveSpawner(victim);
            PlayerUtils.giveOrDropProtectedItem(killer, LootTableAPI.getRandomLootItem(waveSpawner.getLootTableType()), 10);
        }
    }
}
