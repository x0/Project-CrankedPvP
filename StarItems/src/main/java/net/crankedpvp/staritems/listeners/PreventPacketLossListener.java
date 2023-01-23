package net.crankedpvp.staritems.listeners;

import net.crankedpvp.staritems.tasks.BonanzaPacketTask;
import net.crankedpvp.staritems.tasks.ChromaPacketTask;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PotionSplashEvent;
import org.bukkit.projectiles.ProjectileSource;

public class PreventPacketLossListener implements Listener {

    @EventHandler(priority = EventPriority.LOWEST)
    public void onPotionSplash(PotionSplashEvent event) {
        if(event.getPotion() == null) return;
        ProjectileSource projectileSource = event.getPotion().getShooter();
        if(!(projectileSource instanceof Player)) return;
        Player shooter = (Player)event.getPotion().getShooter();
        if(BonanzaPacketTask.playersWithCplateEquipped.containsKey(shooter)) {
            BonanzaPacketTask.playPacket(shooter);
        }
        if(ChromaPacketTask.playersWithChromaEquipped.containsKey(shooter)) {
            ChromaPacketTask.playPacket(shooter);
        }
        System.out.println("packets played");
    }
}
