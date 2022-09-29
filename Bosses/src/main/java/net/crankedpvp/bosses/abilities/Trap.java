package net.crankedpvp.bosses.abilities;

import net.crankedpvp.bosses.BossPlugin;
import net.crankedpvp.bosses.bosses.CrankedGuardian;
import net.crankedpvp.bosses.bosses.Cranker;
import net.crankedpvp.bosses.bosses.Gauntlet;
import net.crankedpvp.bosses.bosses.PlagueBloater;
import net.crankedpvp.bosses.interfaces.TrapAttributes;
import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.bosses.struct.BossAbility;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.crankedutils.utils.TitleUtils;
import org.bukkit.Sound;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class Trap extends BossAbility{

    private Boss boss;
    @Override
    public String getName() {
        return "Trap Ability";
    }

    @Override
    protected void abilityEffect(Boss boss, LivingEntity bossEntity, Player player) {
        this.boss = boss;

        String subTitle = getSubTitle();
        double tickDamage = getTickDamage();

        bossEntity.getNearbyEntities(6D, 6D, 6D).stream()
                .filter(entity -> entity instanceof Player)
                .map(entity -> (Player)entity)
                .forEach(loopPlayer -> {
                    loopPlayer.setWalkSpeed(0F);
                    loopPlayer.damage(tickDamage);

                    int amplifier = PotionEffectUtils.getPlayerEffectLevel(loopPlayer, PotionEffectType.JUMP);
                    loopPlayer.addPotionEffect(new PotionEffect(PotionEffectType.JUMP, Integer.MAX_VALUE, 200));

                    loopPlayer.playSound(loopPlayer.getLocation(), Sound.PISTON_RETRACT, 2.0F, 3.0F);

                    TitleUtils.sendTitle(loopPlayer, CC.translate("&c&lTRAPPED"), CC.translate("&7" + subTitle), 0, 4, 0);

                    BossPlugin.getInstance().getServer().getScheduler().runTaskLater(BossPlugin.getInstance(), () -> {
                        loopPlayer.setWalkSpeed(0.2F);
                        loopPlayer.damage(tickDamage);
                        loopPlayer.removePotionEffect(PotionEffectType.JUMP);
                        if(amplifier > -1) loopPlayer.addPotionEffect(new PotionEffect(PotionEffectType.JUMP, Integer.MAX_VALUE, amplifier));
                    }, 5 * 20L);
                });

    }

    private String getSubTitle() {
        if(!(boss instanceof TrapAttributes)) return "You have been trapped";
        TrapAttributes trapAttributes = ((TrapAttributes)boss);
        if(trapAttributes.getSubTitle() == null) return "You have been trapped";
        return trapAttributes.getSubTitle();
    }

    private double getTickDamage() {
        if(!(boss instanceof TrapAttributes)) return 1;
        return ((TrapAttributes)boss).getTickDamage();
    }

    @Override
    public int getCooldownLength() {
        if(!(boss instanceof TrapAttributes)) return 1;
        return ((TrapAttributes)boss).getCooldownLength();
    }

    @Override
    public double procChance() {
        return 10;
    }
}
