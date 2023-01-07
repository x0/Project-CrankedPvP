package net.crankedpvp.underworld.struct.enchants;

import net.crankedpvp.bosses.events.BossDeathEvent;
import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponBossDeathEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.leaderboards.LeaderboardsAPI;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.struct.mobs.UnderworldBoss;
import net.crankedpvp.underworld.struct.player.UnderworldPlayer;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

public class Gatherer extends WeaponBossDeathEventEnchant {

    @ConfigValue
    private double procChance = 0.08;

    @ConfigValue
    private String message = "&3&l+{essence} Essence&7 (Gatherer)";

    public Gatherer() {
        super("Gatherer", EnchantTier.UNDERWORLD, 4, GearType.SWORD, "Small chance to gain Essence from killing underworld mobs");
    }

    @Override
    public void runEntityDeathEvent(BossDeathEvent event, Player killer, Boss boss, LivingEntity victim, int level) {
        if (!(boss instanceof UnderworldBoss)) return;

        if (Math.random() < this.procChance * level) {
            UnderworldPlayer underworldPlayer = UnderworldPlugin.getInstance().getUnderworldPlayerManager().getOrCreate(killer);
            Player player = underworldPlayer.getPlayer();

            int amountOfEssenceGiven = underworldPlayer.giveRandomAmountOfEssence();
            LeaderboardsAPI.getPlayerStats(player.getUniqueId()).addUnderworldEssenceGained(amountOfEssenceGiven);
            super.sendMessage(player, message.replace("{essence}", String.valueOf(amountOfEssenceGiven)));
        }
    }
}