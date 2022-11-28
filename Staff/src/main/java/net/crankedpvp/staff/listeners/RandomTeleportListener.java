package net.crankedpvp.staff.listeners;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.WorldGuardUtils;
import net.crankedpvp.staff.StaffPlugin;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.inventory.ItemStack;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

public class RandomTeleportListener implements Listener {


    private final StaffPlugin plugin;
    public RandomTeleportListener(StaffPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void randomTeleport(PlayerInteractEvent event) {
        if(event.getItem() == null || event.getItem().getType() == Material.AIR) return;

        ItemStack itemStack = event.getItem();
        NBTItem nbtItem = new NBTItem(itemStack);
        Player player = event.getPlayer();
        if(!nbtItem.getString("staffModeItem").equals("randomPlayerSelector")) return;
        if(!this.plugin.getStaffManager().isPlayerInStaffMode(player)) return;
        event.setCancelled(true);

        List<Player> possibleSelectedPlayers = Bukkit.getOnlinePlayers()
                .stream()
                .filter(Objects::nonNull)
                .filter(OfflinePlayer::isOnline)
                .filter(loopPlayer -> WorldGuardUtils.canPvPInRegion(player))
                .collect(Collectors.toList());
        Player selectedPlayer = possibleSelectedPlayers.get(ThreadLocalRandom.current().nextInt(possibleSelectedPlayers.size()));
        player.teleport(selectedPlayer, PlayerTeleportEvent.TeleportCause.UNKNOWN);
        player.sendMessage(CC.translate(StaffPlugin.prefix + "&eYou have been teleported to &6" + selectedPlayer.getName()));
        player.playSound(player.getLocation(), Sound.ORB_PICKUP, 1.0f, 1.0f);
    }
}
