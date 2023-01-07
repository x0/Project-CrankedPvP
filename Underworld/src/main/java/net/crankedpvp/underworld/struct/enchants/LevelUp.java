package net.crankedpvp.underworld.struct.enchants;

import net.crankedpvp.bosses.BossPlugin;
import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDeathEventEnchant;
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
import org.bukkit.event.entity.EntityDeathEvent;

public class LevelUp extends WeaponDeathEventEnchant {

    @ConfigValue
    private double procChance = 0.01;

    public LevelUp() {
        super("Level Up", EnchantTier.UNDERWORLD, 20, GearType.SWORD, "Chance to gain more EXP from killing underworld mobs");
    }

    @Override
    public void runEntityDeathEvent(EntityDeathEvent event, Player killer, LivingEntity victim, int level) {
        System.out.println(0);
        if (!BossPlugin.getInstance().getBossManager().isBoss(victim)) return;
        System.out.println(1);
        Boss boss = BossPlugin.getInstance().getBossManager().getBoss(victim);
        if (!(boss instanceof UnderworldBoss)) return;
        System.out.println(2);

        if (Math.random() < this.procChance * level) {
            System.out.println(3);
            UnderworldPlayer underworldPlayer = UnderworldPlugin.getInstance().getUnderworldPlayerManager().getOrCreate(killer);
            Player player = underworldPlayer.getPlayer();
            UnderworldLevelManager underworldLevelManager = UnderworldPlugin.getInstance().getUnderworldLevelManager();
            UnderworldLevel underworldLevel = underworldLevelManager.getFromCache(underworldPlayer.getNextLevel());

            UnderworldBoss underworldBoss = (UnderworldBoss) boss;
            double randomUnderworldEXPAmount = underworldBoss.getRandomUnderworldEXPAmount() / 2;

            if (player.isOnline() && underworldPlayer.isInUnderworld()) {
                DamageIndicatorsUtil.showToPlayer(event.getEntity(), player, CC.translate("&3&l+" + NumberUtils.formatMoney(randomUnderworldEXPAmount) + " EXP &7(Bonus)"));
                System.out.println(4);
            }

            underworldPlayer.updatePlayerExpAndLevel(underworldLevel, randomUnderworldEXPAmount);
        }
    }
}
