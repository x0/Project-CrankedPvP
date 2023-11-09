package net.crankedpvp.crankedutils.listeners;

import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.DamageHandler;
import net.crankedpvp.crankedutils.utils.config.ConfigManager;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DamageDebugHelpListener implements Listener {

    private static final SimpleDateFormat formatter = new SimpleDateFormat("HH:mm:ss.SSS");

    @EventHandler(priority = EventPriority.LOWEST)
    public void onDamage(EntityDamageByEntityEvent event) {
        if (!(event.getEntity() instanceof Player)) return;
        if (!(event.getDamager() instanceof Player)) return;
        if (!CrankedUtils.getInstance().getConfigManager().getAbstractConfig(ConfigManager.ConfigFile.PRIMARY).getConfig().getBoolean("debug-enabled")) return;
        if (event.getEntity().hasPermission(DamageHandler.DAMAGE_DEBUG_PERMISSION))
            event.getEntity().sendMessage(CC.translate("&e&lHIT&7 " + event.getDamager().getName() + " &8-> &7" + event.getEntity().getName() + " &8(&eTime: &7" + formatter.format(new Date()) + "&8)" ));
        if (event.getDamager().hasPermission(DamageHandler.DAMAGE_DEBUG_PERMISSION))
            event.getDamager().sendMessage(CC.translate("&d&lHIT&7 " + event.getDamager().getName() + " &8-> &7" + event.getEntity().getName()  + " &8(&dTime: &7" + formatter.format(new Date()) + "&8)" ));

        Bukkit.getConsoleSender().sendMessage(CC.translate("&e&lHIT&7 " + event.getDamager().getName() + " &8-> &7" + event.getEntity().getName() + " &8(&eDamage " + DamageHandler.formatDamageAmount(event.getDamage()) + "&8)" + " &8(&eTime: &7" + formatter.format(new Date()) + "&8)" ));
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onDamageEnd(EntityDamageByEntityEvent event) {
        if (!(event.getEntity() instanceof Player)) return;
        if (!(event.getDamager() instanceof Player)) return;
        if (!CrankedUtils.getInstance().getConfigManager().getAbstractConfig(ConfigManager.ConfigFile.PRIMARY).getConfig().getBoolean("debug-enabled")) return;
        if (event.getEntity().hasPermission(DamageHandler.DAMAGE_DEBUG_PERMISSION))
            event.getEntity().sendMessage(CC.translate("&e&lHIT&7 &8(&eFinal Damage: &7" + DamageHandler.formatDamageAmount(event.getFinalDamage()) + "&8) &8(&eDamage: &7" + DamageHandler.formatDamageAmount(event.getDamage()) + "&8)"+ " &8(&eTime: &7" + formatter.format(new Date()) + "&8)" ));
        if (event.getDamager().hasPermission(DamageHandler.DAMAGE_DEBUG_PERMISSION))
            event.getDamager().sendMessage(CC.translate("&d&lHIT&7 &8(&dFinal Damage: &7" + DamageHandler.formatDamageAmount(event.getFinalDamage()) + "&8) &8(&dDamage: &7" + DamageHandler.formatDamageAmount(event.getDamage()) + "&8)"+ " &8(&dTime: &7" + formatter.format(new Date()) + "&8)" ));

        Bukkit.getConsoleSender().sendMessage(CC.translate("&e&lHIT&7 &8(&eFinal Damage: &7" + DamageHandler.formatDamageAmount(event.getFinalDamage()) + "&8) &8(&eDamage: &7" + DamageHandler.formatDamageAmount(event.getDamage()) + "&8)"+ " &8(&eTime: &7" + formatter.format(new Date()) + "&8)" ));

        if (!CrankedUtils.getInstance().getConfigManager().getAbstractConfig(ConfigManager.ConfigFile.PRIMARY).getConfig().getBoolean("extra-debug-enabled")) return;

        Bukkit.getConsoleSender().sendMessage(CC.translate("&c&lORIGINAL DAMAGE"));
        Bukkit.getConsoleSender().sendMessage(CC.translate("&c* &7Base Damage: " + event.getOriginalDamage(EntityDamageEvent.DamageModifier.BASE)));
        Bukkit.getConsoleSender().sendMessage(CC.translate("&c* &7Absorption Damage: " + event.getOriginalDamage(EntityDamageEvent.DamageModifier.ABSORPTION)));
        Bukkit.getConsoleSender().sendMessage(CC.translate("&c* &7Armor Damage: " + event.getOriginalDamage(EntityDamageEvent.DamageModifier.ARMOR)));
        Bukkit.getConsoleSender().sendMessage(CC.translate("&c* &7Magic Damage: " + event.getOriginalDamage(EntityDamageEvent.DamageModifier.MAGIC)));
        Bukkit.getConsoleSender().sendMessage(CC.translate("&c* &7Resistance Damage: " + event.getOriginalDamage(EntityDamageEvent.DamageModifier.RESISTANCE)));
        Bukkit.getConsoleSender().sendMessage(CC.translate("&c* &7Blocking Damage: " + event.getOriginalDamage(EntityDamageEvent.DamageModifier.BLOCKING)));
        Bukkit.getConsoleSender().sendMessage(CC.translate("&c* &7Hard Hit Damage: " + event.getOriginalDamage(EntityDamageEvent.DamageModifier.HARD_HAT)));

        Bukkit.getConsoleSender().sendMessage(CC.translate("&c&lUPDATED DAMAGE"));
        Bukkit.getConsoleSender().sendMessage(CC.translate("&c* &7Base Damage: " + event.getDamage(EntityDamageEvent.DamageModifier.BASE)));
        Bukkit.getConsoleSender().sendMessage(CC.translate("&c* &7Absorption Damage: " + event.getDamage(EntityDamageEvent.DamageModifier.ABSORPTION)));
        Bukkit.getConsoleSender().sendMessage(CC.translate("&c* &7Armor Damage: " + event.getDamage(EntityDamageEvent.DamageModifier.ARMOR)));
        Bukkit.getConsoleSender().sendMessage(CC.translate("&c* &7Magic Damage: " + event.getDamage(EntityDamageEvent.DamageModifier.MAGIC)));
        Bukkit.getConsoleSender().sendMessage(CC.translate("&c* &7Resistance Damage: " + event.getDamage(EntityDamageEvent.DamageModifier.RESISTANCE)));
        Bukkit.getConsoleSender().sendMessage(CC.translate("&c* &7Blocking Damage: " + event.getDamage(EntityDamageEvent.DamageModifier.BLOCKING)));
        Bukkit.getConsoleSender().sendMessage(CC.translate("&c* &7Hard Hit Damage: " + event.getDamage(EntityDamageEvent.DamageModifier.HARD_HAT)));
    }
}
