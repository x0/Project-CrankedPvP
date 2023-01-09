package net.crankedpvp.events.commands;


import com.sun.org.glassfish.gmbal.Description;
import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.events.EventsPlugin;
import net.crankedpvp.events.game.MiniGame;
import net.crankedpvp.events.game.MiniGameRegister;
import net.crankedpvp.events.game.MiniGameType;
import net.crankedpvp.events.utils.Utils;
import net.crankedpvp.events.utils.configuration.ConfigManager;
import net.minecraft.server.v1_8_R3.CommandHelp;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;

@Command("aevent")
@Alias({"aevents", "adminevent", "adminevents"})
public class AdminEventsCommand extends CommandBase {

    private final MiniGameRegister miniGameRegister;
    private final ConfigManager languageFile;
    private final EventsPlugin plugin;

    public AdminEventsCommand(EventsPlugin plugin) {
        this.plugin = plugin;
        this.miniGameRegister = plugin.getMiniGameRegister();
        this.languageFile = plugin.getConfigManager();
    }

    @SubCommand("start")
    @Description("starts an event")
    @Permission("cranked.admin")
    public void startEvent(CommandSender sender, String eventName) {
        if (Arrays.stream(MiniGameType.values()).noneMatch(miniGameType -> miniGameType.name().equals(eventName.toUpperCase(Locale.ROOT)))) {
            sender.sendMessage(Utils.color(languageFile.getConfig(ConfigManager.ConfigFile.LANGUAGE).getString("messages.invalid-event-name")));
            return;
        }

        MiniGameType miniGameType = MiniGameType.valueOf(eventName.toUpperCase(Locale.ROOT));
        this.miniGameRegister.getMiniGame(miniGameType).startMiniGameCountDown();
    }

    @SubCommand("stop")
    @Description("stops an event")
    @Permission("cranked.admin")
    public void stopEvent(CommandSender sender, String eventName) {
        if (Arrays.stream(MiniGameType.values()).noneMatch(miniGameType -> miniGameType.name().equals(eventName.toUpperCase(Locale.ROOT)))) {
            sender.sendMessage(Utils.color(languageFile.getConfig(ConfigManager.ConfigFile.LANGUAGE).getString("messages.invalid-event-name")));
            return;
        }

        MiniGameType miniGameType = MiniGameType.valueOf(eventName.toUpperCase(Locale.ROOT));
        miniGameRegister.getMiniGame(miniGameType).stopMiniGame();
    }

    @SubCommand("list")
    @Description("list of event")
    @Permission("cranked.admin")
    public void listEvent(CommandSender sender) {
        sender.sendMessage(Utils.color(languageFile.getConfig(ConfigManager.ConfigFile.LANGUAGE).getString("messages.event.list-header")));

        Arrays.stream(MiniGameType.values()).forEach(game -> {
            sender.sendMessage(Utils.color(languageFile.getConfig(ConfigManager.ConfigFile.LANGUAGE).getString("messages.event.list-format").replace("{event}", Utils.toNiceString(game.name()))));
        });
    }

    @SubCommand("info")
    @Permission("cranked.admin")
    public void eventInformation(CommandSender sender, String eventName) {
        if (Arrays.stream(MiniGameType.values()).noneMatch(miniGameType -> miniGameType.name().equals(eventName.toUpperCase(Locale.ROOT)))) {
            sender.sendMessage(Utils.color(languageFile.getConfig(ConfigManager.ConfigFile.LANGUAGE).getString("messages.invalid-event-name")));
            return;
        }

        MiniGameType miniGameType = MiniGameType.valueOf(eventName.toUpperCase(Locale.ROOT));
        MiniGame<?> miniGame = miniGameRegister.getMiniGame(miniGameType);
        Location spawnLocation = miniGame.getSpawnLocation();
        sender.sendMessage(Utils.color(
                "\n" +
                      "&a* &7Minigame &8- &a" + Utils.toNiceString(miniGameType.name()) + "\n" +
                      "&a* &7World name: &a" + miniGame.getGameWorld().getName() + "\n" +
                      "&a* &7Spawn location: &7X: &a" + spawnLocation.getX() + " &7Y: &a" + spawnLocation.getY() + " &7Z: &a" + spawnLocation.getZ() + "\n" +
                      "&a* &7Event state: &a" + Utils.toNiceString(miniGame.getMiniGameState().name()) + "\n" +
                      "&a* &7Min/Max players: &a" + miniGame.getMinPlayers()  + "&8/&a" + miniGame.getMaxPlayers() + "\n" +
                      "&a* &7Amount of participants: &a" + miniGame.getParticipants().size() + "\n"
        ));
    }

    @SubCommand("reload")
    @Description("reload events")
    @Permission("cranked.admin")
    public void reloadEvent(CommandSender sender) {
        this.plugin.getConfigManager().reloadFiles();
        this.miniGameRegister.reloadMiniGames();
        /*this.plugin.getCommands().forEach(baseCommand -> this.plugin.getCommandManager().(baseCommand));
        this.plugin.initNewCommands();
        this.plugin.getCommands().forEach(baseCommand -> this.plugin.getCommandManager().registerCommand(baseCommand));*/
        sender.sendMessage(Utils.color("&aReload Successful"));
        sender.sendMessage(Utils.color("&cWarning: &7Reloading the events will interrupt any ongoing events"));
    }

    @Default
    @Permission("cranked.admin")
    public void doHelp(CommandSender sender, CommandHelp help) {
        List<String> helpMessageList =  languageFile.getConfig(ConfigManager.ConfigFile.LANGUAGE).getStringList("messages.events-help-message");
        String[] helpMessage = new String[helpMessageList.size()];
        helpMessage = Utils.color(helpMessageList.toArray(helpMessage));
        sender.sendMessage(helpMessage);
    }
}
