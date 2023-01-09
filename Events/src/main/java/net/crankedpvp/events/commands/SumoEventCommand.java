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
import net.crankedpvp.events.game.games.SumoMiniGame;
import net.crankedpvp.events.utils.Utils;
import net.crankedpvp.events.utils.configuration.ConfigManager;
import net.minecraft.server.v1_8_R3.CommandHelp;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;

import java.util.List;

@Command("sumo")
public class SumoEventCommand extends CommandBase {

    private final MiniGameRegister miniGameRegister;
    private final FileConfiguration languageFile;

    public SumoEventCommand(EventsPlugin plugin) {
        this.miniGameRegister = plugin.getMiniGameRegister();
        this.languageFile = plugin.getConfigManager()
                .getConfig(ConfigManager.ConfigFile.LANGUAGE);
    }


    @SubCommand("join")
    @Description("joins the sumo event")
    public void joinSumo(Player sender) {

        if (miniGameRegister.getMiniGame(MiniGameType.SUMO) == null) return;

        SumoMiniGame sumoMiniGame = (SumoMiniGame) miniGameRegister.getMiniGame(MiniGameType.SUMO);

        if (sumoMiniGame.getMiniGameState() == MiniGameState.IN_PROGRESS) {
            sender.sendMessage(Utils.color(languageFile.getString("messages.event.already-in-progress").replace("{game}", "Sumo")));
            return;
        }

        if (sumoMiniGame.getMiniGameState() == MiniGameState.NOT_STARTED) {
            sender.sendMessage(Utils.color(languageFile.getString("messages.event.not-started").replace("{game}", "Sumo")));
            return;
        }

        if (sumoMiniGame.isFull()) {
            sender.sendMessage(Utils.color(languageFile.getString("messages.event.full").replace("{game}", "Sumo")));
            return;
        }

        if (!Utils.isInventoryEmpty(sender)) {
            sender.sendMessage(Utils.color(languageFile.getString("messages.event.inventory-empty")));
            return;
        }

        sumoMiniGame.joinMiniGame(sender);
        sumoMiniGame.sendMessageToAllParticipants(languageFile.getString("messages.event.player-joined")
                .replace("{game}", "Sumo")
                .replace("{player}", sender.getName())
                .replace("{amount}", String.valueOf(sumoMiniGame.getParticipants().size()))
                .replace("{max}", String.valueOf(sumoMiniGame.getMaxPlayers()))
        );
    }

    @SubCommand("leave")
    @Description("leaves the sumo event")
    public void leaveSumo(Player sender) {
        if (miniGameRegister.getMiniGame(MiniGameType.SUMO) == null) return;

        SumoMiniGame sumoMiniGame = (SumoMiniGame) miniGameRegister.getMiniGame(MiniGameType.SUMO);

        if (!sumoMiniGame.isParticipant(sender) && !sumoMiniGame.isSpectator(sender)) {
            sender.sendMessage(Utils.color(languageFile.getString("messages.event.not-participant").replace("{game}", "Sumo")));
            return;
        }

        sumoMiniGame.leaveMiniGame(sender);
        sumoMiniGame.sendMessageToAllParticipants(languageFile.getString("messages.event.player-left")
                .replace("{game}", "Sumo")
                .replace("{player}", sender.getName())
                .replace("{amount}", String.valueOf(sumoMiniGame.getParticipants().size()))
                .replace("{max}", String.valueOf(sumoMiniGame.getMaxPlayers()))
        );
    }

    @Default
    public void doHelp(CommandSender sender, CommandHelp help) {
        List<String> helpMessageList =  languageFile.getStringList("messages.sumo-help-message");
        String[] helpMessage = new String[helpMessageList.size()];
        helpMessage = Utils.color(helpMessageList.toArray(helpMessage));
        sender.sendMessage(helpMessage);
    }
}
