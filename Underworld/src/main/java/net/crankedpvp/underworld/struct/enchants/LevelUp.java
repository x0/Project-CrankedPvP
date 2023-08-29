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
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.struct.levels.UnderworldLevel;
import net.crankedpvp.underworld.struct.levels.UnderworldLevelManager;
import net.crankedpvp.underworld.struct.mobs.UnderworldBoss;
import net.crankedpvp.underworld.struct.player.UnderworldPlayer;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

public class LevelUp extends WeaponBossDeathEventEnchant {

    @ConfigValue
    private double procChance = 0.01;

    public LevelUp() {
        super("Level Up", EnchantTier.UNDERWORLD, 20, GearType.SWORD, "Chance to gain more EXP from killing underworld mobs");
    }

    @Override
    public void runEntityDeathEvent(BossDeathEvent event, Player killer, Boss boss, LivingEntity victim, int level) {
        if (!(boss instanceof UnderworldBoss)) return;

        if (Math.random() < this.procChance * level) {
            UnderworldPlayer underworldPlayer = UnderworldPlugin.getInstance().getUnderworldPlayerManager().getOrCreate(killer);
            Player player = underworldPlayer.getPlayer();
            UnderworldLevelManager underworldLevelManager = UnderworldPlugin.getInstance().getUnderworldLevelManager();
            UnderworldLevel underworldLevel = underworldLevelManager.getFromCache(underworldPlayer.getNextLevel());

            UnderworldBoss underworldBoss = (UnderworldBoss) boss;
            double randomUnderworldEXPAmount = underworldBoss.getRandomUnderworldEXPAmount(player) / 2;

            if (player.isOnline() && underworldPlayer.isInUnderworld()) {
                DamageIndicatorsUtil.showToPlayer(event.getEntity(), player, CC.translate("&3&l+" + NumberUtils.formatMoney(randomUnderworldEXPAmount) + " EXP &7(Bonus)"));
            }

            underworldPlayer.updatePlayerExpAndLevel(underworldLevel, randomUnderworldEXPAmount);
        }
    }
}
