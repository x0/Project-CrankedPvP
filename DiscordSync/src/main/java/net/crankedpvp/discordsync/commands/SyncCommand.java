package net.crankedpvp.discordsync.commands;


import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.discordsync.DiscordSyncPlugin;
import net.crankedpvp.discordsync.managers.SyncManager;
import net.dv8tion.jda.api.entities.User;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.ArrayList;
import java.util.List;

@Command("sync")
@Alias({"syncaccount", "syncdiscord"})
public class SyncCommand  extends CommandBase {
    private DiscordSyncPlugin plugin;
    private SyncManager syncManager;

    public SyncCommand(DiscordSyncPlugin plugin) {
        this.plugin = plugin;
        this.syncManager = plugin.getSyncManager();
    }

    @Default
    public void onCommand(Player player) {
        if (!this.plugin.getDatabaseManager().isConnected()) {
            player.sendMessage(CC.translate("&c&l(!)&c Account Sync is currently unavailable right now, please try again in a few."));
        } else if (this.syncManager.isAccountLinked(player.getUniqueId())) {
            player.sendMessage(CC.translate("&c&l(!) &cYour account is already linked to &f&n" + this.syncManager.getLinkedUser(player.getUniqueId()).getAsTag() + "&c. Type &f/unsync&c to unsync your account."));
        } else {
            int newCode;
            if (this.syncManager.isCurrentlySyncing(player)) {
                newCode = this.syncManager.getActiveSyncCode(player);
                player.sendMessage(CC.translate("&a&l(!)&f Please send the &bCranked Sync Bot&f this message \"!verify " + newCode + "\"."));
            } else {
                newCode = this.syncManager.getRandomCode();
                this.syncManager.getActiveSyncMap().put(newCode, player.getUniqueId());
                List<String> messages = new ArrayList<>();

                messages.add("");
                messages.add("&b&lDISCORD ACCOUNT SYNC &8(Tutorial)");
                messages.add("");
                messages.add("&f* &7Join the Cranked /discord and find the &bCranked Sync Bot&7.");
                messages.add("&f* &7Send the bot this message: &b'!verify " + newCode + "'&7.");
                messages.add("");
                messages.add("&7Once you have followed these steps, your account should be linked!");
                messages.add("");

                for (String message : messages) {
                    player.sendMessage(CC.translate(message));
                }
            }
        }
    }
}
