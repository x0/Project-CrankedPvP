package net.crankedpvp.duels.listeners;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.duels.DuelsAPI;
import net.crankedpvp.duels.struct.DuelManager;
import net.crankedpvp.duels.struct.DuelStatus;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.player.*;
import org.bukkit.inventory.ItemStack;

import java.util.Arrays;
import java.util.Locale;

public class PlayerListener implements Listener {

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        if(event.getPlayer() == null) return;
        if(!event.getPlayer().getWorld().getName().contains("tournament")) return;
        event.getPlayer().teleport(Bukkit.getWorld("world").getSpawnLocation(), PlayerTeleportEvent.TeleportCause.UNKNOWN);
        event.getPlayer().getInventory().setArmorContents(new ItemStack[4]);
        event.getPlayer().getInventory().clear();
    }


    @EventHandler
    public void onPickUpWhileInGame(PlayerPickupItemEvent event) {
        if (!DuelsAPI.isPlayerInDuel(event.getPlayer())) return;
        if(!DuelsAPI.getDuelMatchByPlayer(event.getPlayer()).getDuelStatus().isActive()) return;
        event.setCancelled(true);
    }

    @EventHandler
    public void onBlockPlaceWhileInGame(BlockPlaceEvent event) {
        if (!DuelsAPI.isParticipant(event.getPlayer())) return;
        if(!DuelsAPI.getDuelMatchByPlayer(event.getPlayer()).getDuelStatus().isActive()) return;
        event.setCancelled(true);
    }

    @EventHandler
    public void onBlockBreakWhileInGame(BlockBreakEvent event) {
        if (!DuelsAPI.isParticipant(event.getPlayer())) return;
        if(!DuelsAPI.getDuelMatchByPlayer(event.getPlayer()).getDuelStatus().isActive()) return;
        event.setCancelled(true);
    }

    @EventHandler
    public void onDropWhileInGame(PlayerDropItemEvent event) {
        if (!DuelsAPI.isParticipant(event.getPlayer())) return;
        if(!DuelsAPI.getDuelMatchByPlayer(event.getPlayer()).getDuelStatus().isActive()) return;
        event.setCancelled(true);
    }


    @EventHandler(priority = EventPriority.LOWEST)
    public void onCommandWhileInGame(PlayerCommandPreprocessEvent event) {
        if (!DuelsAPI.isParticipant(event.getPlayer())) return;
        if(DuelsAPI.getDuelMatchByPlayer(event.getPlayer()).getDuelStatus() != DuelStatus.ACTIVE) return;
        String command = event.getMessage().replace("/", "").toLowerCase(Locale.ROOT);

        if (Arrays.stream(this.excludedBlockedCommands).noneMatch(command::startsWith)) {
            event.setCancelled(true);
            Player player = event.getPlayer();
            player.sendMessage(CC.translate(DuelManager.prefix + "&cYou cannot run /" + event.getMessage() + " while in a duel"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0f, 2.0f);
        }
    }

    @EventHandler
    public void onOpenInventory(InventoryOpenEvent event) {
        if(event.getPlayer() == null) return;
        if(event.getInventory() == null) return;
        if(event.getInventory() == event.getPlayer().getInventory()) return;
        if(!(event.getPlayer() instanceof Player)) return;
        if(!DuelsAPI.isParticipant((Player) event.getPlayer())) return;
        if(!DuelsAPI.getDuelMatchByPlayer((Player) event.getPlayer()).getDuelStatus().isActive()) return;
        event.setCancelled(true);
        event.getPlayer().sendMessage(CC.translate("&cYou cannot open external inventories while in a duel match"));
    }

    private final String[] excludedBlockedCommands = {"f c", "bless", "feed", "msg", "r "};
    /*
    @EventHandler
    public void teleport(PlayerTeleportEvent event) {
        if(DuelsAPI.isParticipant(event.getPlayer())) {
            if(event.getCause() != PlayerTeleportEvent.TeleportCause.ENDER_PEARL && event.getCause() != PlayerTeleportEvent.TeleportCause.UNKNOWN) {
                event.setCancelled(true);
                event.getPlayer().sendMessage(CC.translate(DuelManager.prefix + "&cYou cannot teleport during a duel match"));
            }
        }
    }

     */
}
