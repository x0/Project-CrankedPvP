package net.crankedpvp.staritems.listeners;

import net.crankedpvp.crankedutils.utils.Arrow;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.staritems.StarItemsAPI;
import net.crankedpvp.staritems.StarItemsPlugin;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class DeathNoteListener implements Listener {

    public static List<Player> deathNoted = new ArrayList<>();

    private final StarItemsPlugin plugin;
    public DeathNoteListener(StarItemsPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onChat(AsyncPlayerChatEvent event) {
        if(event.getPlayer() == null || event.getMessage() == null) return;
        if(!deathNoted.contains(event.getPlayer())) return;
        Player chosen = Bukkit.getPlayer(event.getMessage());
        if(chosen == null) {
            this.sendMessage(event.getPlayer());
            return;
        }
        if(!chosen.isOnline()) {
            this.sendMessage(event.getPlayer());
            return;
        }
        if(chosen.getUniqueId().equals(event.getPlayer().getUniqueId())) {
            this.sendMessage(event.getPlayer());
            return;
        }
        deathNoted.remove(event.getPlayer());
        chosen.setHealth(0);

        for(Player onlinePlayer : Bukkit.getOnlinePlayers()) {
            onlinePlayer.sendMessage("");
            event.getPlayer().sendMessage(CC.translate("&8&lDeath Note &8" + Arrow.arrow() + " &7The player &c" + chosen.getName() + " &7has been vanquished by the &8Death Note"));
        }

    }

    private void sendMessage(Player player) {
        player.sendMessage(CC.translate("&8&lDeath Note &8" + Arrow.arrow() + " &7Choose a player's name and vanquish their soul..."));
        player.sendMessage(CC.translate("&8&lDeath Note &8" + Arrow.arrow() + " &7Enter the name of any online player to instantly kill them: "));
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        if(event.getPlayer() == null || ItemUtils.isAirOrNull(event.getItem())) return;
        if(event.getAction() != Action.RIGHT_CLICK_AIR || event.getAction() != Action.RIGHT_CLICK_BLOCK) return;

        ItemStack itemStack = event.getPlayer().getItemInHand();
        if(!StarItemsAPI.isDeathNote(itemStack)) return;
        event.getPlayer().setItemInHand(null);
        deathNoted.add(event.getPlayer());
        event.getPlayer().sendMessage("");
        event.getPlayer().sendMessage(CC.translate("&8&lDeath Note &8" + Arrow.arrow() + " &7Choose a player's name and vanquish their soul..."));
        event.getPlayer().sendMessage(CC.translate("&8&lDeath Note &8" + Arrow.arrow() + " &7Enter the name of any online player to instantly kill them: "));
        event.getPlayer().sendMessage("");
    }
}
