package net.crankedpvp.crankedarmor.listeners;

import net.crankedpvp.crankedarmor.CrankedArmorAPI;
import net.crankedpvp.crankedarmor.language.Language;
import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.utils.DamageHandler;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.Arrays;

public class HeroicArmorDamageListener implements Listener {

    private static final DamageHandler damageHandler = CrankedUtils.instance.getDamageHandler();

    @EventHandler
    public void onPlayerReceiveDamage(EntityDamageByEntityEvent event) {
        if(event.getEntity() == null || event.getDamager() == null) return;
        if(!(event.getEntity() instanceof Player)) return;
        Player player = (Player) event.getEntity();
        int heroicPieces = (int) Arrays.stream(player.getInventory().getArmorContents()).filter(CrankedArmorAPI::isArmorHeroic).count();
        if(heroicPieces < 1) return;
        double reductionAmount = Double.parseDouble(Language.PER_PIECE_HEROIC_REDUCTION.getValue()) * heroicPieces;
        damageHandler.reduceDamage(reductionAmount, event, "Heroic Pieces: " + heroicPieces);
    }

}
