package net.crankedpvp.discordsync;


import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.discordsync.commands.SyncCommand;
import net.crankedpvp.discordsync.commands.UnSyncCommand;
import net.crankedpvp.discordsync.listeners.ChatListener;
import net.crankedpvp.discordsync.listeners.DiscordListener;
import net.crankedpvp.discordsync.managers.DatabaseManager;
import net.crankedpvp.discordsync.managers.SyncManager;
import net.crankedpvp.discordsync.utils.DiscordSettings;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.OnlineStatus;
import net.dv8tion.jda.api.entities.Activity;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;

import javax.security.auth.login.LoginException;
import java.sql.SQLException;

public class DiscordSyncPlugin extends JavaPlugin {
    private static final String TOKEN = DiscordSettings.discordBotToken;
    private JDA jda;
    private SyncManager syncManager;
    private CommandManager commandManager;
    private DatabaseManager databaseManager;
    private DiscordListener discordListener;
    private ChatListener chatListener;

    public SyncManager getSyncManager() {
        return this.syncManager;
    }

    public ChatListener getChatListener() {
        return this.chatListener;
    }

    public JDA getJda() {
        return this.jda;
    }

    public DatabaseManager getDatabaseManager() {
        return this.databaseManager;
    }

    public void onEnable() {
        Bukkit.getScheduler().runTaskAsynchronously(this, (Runnable)(() -> {
            try {
                this.jda = (new JDABuilder()).setToken(TOKEN).setActivity(Activity.playing("play.crankedpvp.org")).setStatus(OnlineStatus.ONLINE).build();
            } catch (LoginException var2) {
                Bukkit.getScheduler().runTask(this, (Runnable)(() -> {
                    Bukkit.getPluginManager().disablePlugin(this);
                    throw new RuntimeException("Shutting Discord Link plugin down, failed to initiate bot!", var2);
                }));
            }

            Bukkit.getScheduler().runTask(this, (Runnable)(() -> {
                this.commandManager = new CommandManager(this, true);
                this.syncManager = new SyncManager(this);
                this.chatListener = new ChatListener(this);
                this.getServer().getPluginManager().registerEvents(this.chatListener, this);
                this.commandManager.register(new SyncCommand(this));
                this.commandManager.register(new UnSyncCommand(this));
                this.discordListener = new DiscordListener(this);
                this.jda.addEventListener(this.discordListener);
            }));
        }));
        this.databaseManager = new DatabaseManager(this);
        Bukkit.getScheduler().runTaskAsynchronously(this, ()-> {
            try {
                DiscordSyncPlugin.this.databaseManager.connect();
                DiscordSyncPlugin.this.databaseManager.createTable();
                Bukkit.getScheduler().runTaskLater(DiscordSyncPlugin.this, (Runnable)(() -> {
                    DiscordSyncPlugin.this.databaseManager.fetchMap();
                }), 5L);
                DiscordSyncPlugin.this.databaseManager.autoReconnect(850);
            } catch (Exception var2) {
                var2.printStackTrace();
            }
        });
    }

    public void onDisable() {
        this.jda.removeEventListener(this.discordListener);

        try {
            this.databaseManager.getConnection().close();
        } catch (SQLException var2) {
            var2.printStackTrace();
        }

    }

    public CommandManager getCommandManager() {
        return this.commandManager;
    }

    public DiscordListener getDiscordListener() {
        return this.discordListener;
    }
}
