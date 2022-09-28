package net.crankedpvp.bosses.abilities;

import lombok.Getter;
import net.crankedpvp.bosses.BossPlugin;
import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.bosses.struct.BossAbility;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.TitleUtils;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PotionSplashEvent;

import java.util.ArrayList;
import java.util.List;

public class NoPot extends BossAbility implements Listener {

    private final List<Player> blockedFromUsingPotions = new ArrayList<>();

    @Override
    public String getName() {
        return "No Pot";
    }

    @Override
    protected void abilityEffect(Boss boss, LivingEntity BossEntity, Player player) {
        blockedFromUsingPotions.add(player);
        TitleUtils.sendTitle(player, CC.translate("&c&lPOTIONS BLOCKED"), CC.translate("&7You cannot use potions for 5s"), 0, 2, 0);
        BossPlugin.getInstance().getServer().getScheduler().runTaskLater(BossPlugin.getInstance(), () -> {
            blockedFromUsingPotions.remove(player);
        }, 5 * 20L);
    }

    @Override
    public int getCooldownLength() {
        return 20;
    }

    @Override
    public double procChance() {
        return 5;
    }

    @EventHandler
    public void onPotionSplashEvent(PotionSplashEvent event) {
        if(!(event.getEntity().getShooter() instanceof Player)) return;
        Player player = (Player) event.getEntity().getShooter();
        if(event.getPotion().getType() == EntityType.SPLASH_POTION) {
            System.out.println("gets to here");
            if(!blockedFromUsingPotions.contains(player)) return;
            System.out.println("doesn't get to here");
            event.getEntity().remove();
            player.sendMessage(CC.translate("&c&l(!) &cYou cannot throw potions while blocked"));
        }

    }
}
