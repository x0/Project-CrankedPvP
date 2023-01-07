package net.crankedpvp.underworld.struct.enchants;

import net.crankedpvp.bosses.events.BossDeathEvent;
import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponBossDeathEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedutils.utils.PlayerUtils;
import net.crankedpvp.loottable.LootTableAPI;
import net.crankedpvp.underworld.struct.mobs.UnderworldBoss;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawner;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

public class Collector extends WeaponBossDeathEventEnchant {

    @ConfigValue
    private double procChance = 0.01;

    public Collector() {
        super("Collector", EnchantTier.UNDERWORLD, 10, GearType.SWORD, "Get underworld chest loot from killing underworld mobs");
    }

    @Override
    public void runEntityDeathEvent(BossDeathEvent event, Player killer, Boss boss, LivingEntity victim, int level) {
        if (!(boss instanceof UnderworldBoss)) return;
        if(Math.random() < this.procChance * level) {
            UnderworldBoss underworldBoss = ((UnderworldBoss) boss);

            if (underworldBoss.getWaveSpawner(event.getEntity()) == null) return;

            WaveSpawner waveSpawner = underworldBoss.getWaveSpawner(event.getEntity());
            PlayerUtils.giveOrDropProtectedItem(killer, LootTableAPI.getRandomLootItem(waveSpawner.getLootTableType()), 10);
        }
    }
}
