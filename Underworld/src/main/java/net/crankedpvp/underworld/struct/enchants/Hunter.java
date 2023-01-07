package net.crankedpvp.underworld.struct.enchants;

import net.crankedpvp.bosses.events.BossDeathEvent;
import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponBossDeathEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.DamageIndicatorsUtil;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.crankedpvp.shards.ShardsAPI;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.struct.levels.UnderworldLevel;
import net.crankedpvp.underworld.struct.levels.UnderworldLevelManager;
import net.crankedpvp.underworld.struct.mobs.UnderworldBoss;
import net.crankedpvp.underworld.struct.player.UnderworldPlayer;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

import java.util.concurrent.ThreadLocalRandom;

public class Hunter extends WeaponBossDeathEventEnchant {

    @ConfigValue
    private double procChance = 0.03;

    public Hunter() {
        super("Hunter", EnchantTier.UNDERWORLD, 12, GearType.SWORD, "Chance to gain more Shards from killing underworld mobs");
    }

    @Override
    public void runEntityDeathEvent(BossDeathEvent event, Player killer, Boss boss, LivingEntity victim, int level) {
        if (!(boss instanceof UnderworldBoss)) return;

        if (Math.random() < this.procChance * level) {
            UnderworldPlayer underworldPlayer = UnderworldPlugin.getInstance().getUnderworldPlayerManager().getOrCreate(killer);
            Player player = underworldPlayer.getPlayer();
            int shardAmount = ThreadLocalRandom.current().nextInt(15, 20) + 6 * (((UnderworldBoss) event.getBoss()).getWaveSpawnerTier().ordinal() + 1);

            UnderworldBoss underworldBoss = (UnderworldBoss) boss;
            double randomUnderworldEXPAmount = underworldBoss.getRandomUnderworldEXPAmount() / 2;

            if (player.isOnline() && underworldPlayer.isInUnderworld()) {
                DamageIndicatorsUtil.showToPlayer(event.getEntity(), player, CC.translate("&3&l+" + NumberUtils.formatMoney(randomUnderworldEXPAmount) + " ♦&7 (Bonus)"));
            }

            ShardsAPI.addShards(player, shardAmount);
        }
    }
}