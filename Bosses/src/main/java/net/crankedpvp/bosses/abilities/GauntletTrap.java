package net.crankedpvp.bosses.abilities;

import net.crankedpvp.bosses.BossPlugin;
import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.bosses.struct.BossAbility;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.TitleUtils;
import org.bukkit.Sound;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

public class GauntletTrap extends BossAbility{
    @Override
    public String getName() {
        return "Gauntlet Trap Ability";
    }

    @Override
    protected void abilityEffect(Boss boss, LivingEntity bossEntity, Player player) {
        player.setWalkSpeed(0F);
        player.damage(4D);
        player.playSound(player.getLocation(), Sound.PISTON_RETRACT, 2.0F, 3.0F);
        TitleUtils.sendTitle(player, CC.translate("&c&lTRAPPED"), CC.translate("&7The gauntlet boss has trapped you"), 0, 4, 0);
        BossPlugin.getInstance().getServer().getScheduler().runTaskLater(BossPlugin.getInstance(), () -> {
            player.setWalkSpeed(0.2F);
            player.damage(4D);
        }, 5 * 20L);

    }

    @Override
    public int getCooldownLength() {
        return 15;
    }

    @Override
    public double procChance() {
        return 5;
    }
}
