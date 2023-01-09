package net.crankedpvp.events.commands;

import com.sun.org.glassfish.gmbal.Description;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.SubCommand;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.events.EventsPlugin;
import net.crankedpvp.events.game.MiniGameRegister;
import net.crankedpvp.events.game.MiniGameState;
import net.crankedpvp.events.game.MiniGameType;
import net.crankedpvp.events.game.games.ParkourMiniGame;
import net.crankedpvp.events.utils.Utils;
import net.crankedpvp.events.utils.configuration.ConfigManager;
import net.minecraft.server.v1_8_R3.CommandHelp;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;

import java.util.List;

@Command("parkour")
public class ParkourEventCommand extends CommandBase {

    private final MiniGameRegister miniGameRegister;
    private final FileConfiguration languageFile;

    public ParkourEventCommand(EventsPlugin plugin) {
        this.miniGameRegister = plugin.getMiniGameRegister();
        this.languageFile = plugin.getConfigManager()
                .getConfig(ConfigManager.ConfigFile.LANGUAGE);
    }


    @SubCommand("join")
    @Description("joins the parkour event")
    public void joinParkour(Player sender) {

        if (miniGameRegister.getMiniGame(MiniGameType.PARKOUR) == null) return;

        ParkourMiniGame parkourMiniGame = (ParkourMiniGame) miniGameRegister.getMiniGame(MiniGameType.PARKOUR);

        if (parkourMiniGame.getMiniGameState() == MiniGameState.IN_PROGRESS) {
            sender.sendMessage(Utils.color(languageFile.getString("messages.event.already-in-progress").replace("{game}", "Parkour")));
            return;
        }

        if (parkourMiniGame.getMiniGameState() == MiniGameState.NOT_STARTED) {
            sender.sendMessage(Utils.color(languageFile.getString("messages.event.not-started").replace("{game}", "Parkour")));
            return;
        }

        if (parkourMiniGame.isFull()) {
            sender.sendMessage(Utils.color(languageFile.getString("messages.event.full").replace("{game}", "Parkour")));
            return;
        }

        if (!Utils.isInventoryEmpty(sender)) {
            sender.sendMessage(Utils.color(languageFile.getString("messages.event.inventory-empty")));
            return;
        }

        parkourMiniGame.joinMiniGame(sender);
        parkourMiniGame.sendMessageToAllParticipants(languageFile.getString("messages.event.player-joined")
                .replace("{game}", "Parkour")
                .replace("{player}", sender.getName())
                .replace("{amount}", String.valueOf(parkourMiniGame.getParticipants().size()))
                .replace("{max}", String.valueOf(parkourMiniGame.getMaxPlayers()))
        );
    }

    @SubCommand("leave")
    @Description("leaves the parkour event")
    public void leaveParkour(Player sender) {
        if (miniGameRegister.getMiniGame(MiniGameType.PARKOUR) == null) return;

        ParkourMiniGame parkourMiniGame = (ParkourMiniGame) miniGameRegister.getMiniGame(MiniGameType.PARKOUR);

        if (!parkourMiniGame.isParticipant(sender)) {
            sender.sendMessage(Utils.color(languageFile.getString("messages.event.not-participant").replace("{game}", "Parkour")));
            return;
        }

        parkourMiniGame.leaveMiniGame(sender);
        parkourMiniGame.sendMessageToAllParticipants(languageFile.getString("messages.event.player-left")
                .replace("{game}", "Parkour")
                .replace("{player}", sender.getName())
                .replace("{amount}", String.valueOf(parkourMiniGame.getParticipants().size()))
                .replace("{max}", String.valueOf(parkourMiniGame.getMaxPlayers()))
        );
    }

    @SubCommand("checkpoint")
    public void checkpointParkour(Player sender) {
        if (miniGameRegister.getMiniGame(MiniGameType.PARKOUR) == null) return;

        ParkourMiniGame parkourMiniGame = (ParkourMiniGame) miniGameRegister.getMiniGame(MiniGameType.PARKOUR);

        if (!parkourMiniGame.isParticipant(sender)) {
            sender.sendMessage(Utils.color(languageFile.getString("messages.event.not-participant").replace("{game}", "Parkour")));
            return;
        }

        parkourMiniGame.teleportParticipantToCheckpoint(sender);
    }

    @Default
    public void doHelp(CommandSender sender, CommandHelp help) {
        List<String> helpMessageList =  languageFile.getStringList("messages.parkour-help-message");
        String[] helpMessage = new String[helpMessageList.size()];
        helpMessage = Utils.color(helpMessageList.toArray(helpMessage));
        sender.sendMessage(helpMessage);
    }
}
