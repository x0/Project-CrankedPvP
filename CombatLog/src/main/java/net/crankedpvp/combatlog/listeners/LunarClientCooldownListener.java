package net.crankedpvp.combatlog.listeners;

import com.lunarclient.bukkitapi.cooldown.LCCooldown;
import com.lunarclient.bukkitapi.cooldown.LunarClientAPICooldown;
import net.crankedpvp.combatlog.CombatlogPlugin;
import net.crankedpvp.combatlog.language.Language;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.PlayerDeathEvent;

public class LunarClientCooldownListener implements Listener {

    private final CombatlogPlugin plugin;
    public LunarClientCooldownListener(CombatlogPlugin plugin) {
        this.plugin = plugin;
        this.register();
    }

    private void register() {
        LunarClientAPICooldown.registerCooldown(new LCCooldown("CombatTag", Long.parseLong(Language.COMBAT_DURATION.getValue()), Material.DIAMOND_SWORD));
    }

    @EventHandler
    public void entityDamageByEntity(EntityDamageByEntityEvent event) {
        if(event.getEntity() == null || !(event.getEntity() instanceof Player) || event.getDamager() == null || !(event.getDamager() instanceof Player)) return;
        LunarClientAPICooldown.sendCooldown((Player) event.getDamager(), "CombatTag");
        LunarClientAPICooldown.sendCooldown((Player) event.getEntity(), "CombatTag");
    }

    @EventHandler
    public void playerDeath(PlayerDeathEvent event) {
        if(event.getEntity() == null) return;
        LunarClientAPICooldown.clearCooldown(event.getEntity(), "CombatTag");
    }

}
