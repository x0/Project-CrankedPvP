package net.crankedpvp.crankedcore.listeners;

import net.crankedpvp.crankedcore.cooldowns.EnderPearlCooldown;
import net.crankedpvp.crankedutils.events.EnderPearlThrowEvent;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;

public class EnderPearlCooldownListener implements Listener {

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onEnderpearlThrow(PlayerInteractEvent event) {
        if (event.isCancelled()) return;
        if (event.getAction() != Action.RIGHT_CLICK_AIR && event.getAction() != Action.RIGHT_CLICK_BLOCK) return;
        if (ItemUtils.isAirOrNull(event.getItem())) return;
        if (event.getItem().getType() != Material.ENDER_PEARL) return;
        if (event.getPlayer() == null) return;
        Player player = event.getPlayer();
        EnderPearlThrowEvent enderPearlThrowEvent = new EnderPearlThrowEvent(player, 15);
        Bukkit.getPluginManager().callEvent(enderPearlThrowEvent);

        if (event.isCancelled()) {
            event.setCancelled(true);
            player.setItemInHand(player.getItemInHand());
            return;
        }

        if (CooldownUtils.isCooldownActive(player, EnderPearlCooldown.ENDERPEARL_COOLDOWN_KEY)) {
            event.setCancelled(true);
            player.setItemInHand(player.getItemInHand());
            player.sendMessage(CC.translate("&b&lPearls &8➥ &7You can''t use an enderpearl for another &f" + CooldownUtils.getFormattedCooldown(player, EnderPearlCooldown.ENDERPEARL_COOLDOWN_KEY) + "&7!"));
            return;
        }

        CooldownUtils.registerCooldown(player, new EnderPearlCooldown(enderPearlThrowEvent.getCooldownInSeconds()));
    }
}