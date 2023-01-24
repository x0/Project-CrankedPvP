package net.crankedpvp.crankedarmor.listeners;

import net.crankedpvp.crankedarmor.CrankedArmorAPI;
import net.crankedpvp.crankedarmor.language.Language;
import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.utils.DamageHandler;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class HeroicWeaponDamageListener implements Listener {
    private static final DamageHandler damageHandler = CrankedUtils.instance.getDamageHandler();

    @EventHandler
    public void onPlayerReceiveDamage(EntityDamageByEntityEvent event) {
        if(event.getEntity() == null || event.getDamager() == null) return;
        if(!(event.getDamager() instanceof Player)) return;
        Player player = (Player) event.getDamager();
        if(!CrankedArmorAPI.isWeaponHeroic(player.getItemInHand())) return;
        double increaseAmount = Double.parseDouble(Language.HEROIC_WEAPON_DAMAGE_INCREASE.getValue());
        damageHandler.increaseDamage(increaseAmount, event, "Heroic Weapon");
    }
}
