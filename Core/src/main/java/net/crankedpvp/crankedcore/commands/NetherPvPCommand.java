package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.SubCommand;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.guis.NetherPvPGUI;
import net.crankedpvp.crankedcore.struct.netherpvp.NetherPvPQueueManager;
import net.crankedpvp.crankedutils.utils.Arrow;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.entity.Player;

@Command("netherpvp")
public class NetherPvPCommand extends CommandBase {

    private final CrankedCore plugin;
    private final NetherPvPQueueManager netherPvPQueueManager;

    public NetherPvPCommand(CrankedCore plugin) {
        this.plugin = plugin;
        this.netherPvPQueueManager = plugin.getNetherPvPQueueManager();
    }

    @Default
    public void netherPvP(Player sender) {
        NetherPvPGUI netherPvPGUI = new NetherPvPGUI();
        netherPvPGUI.getGui().open(sender);
    }

    @SubCommand("leave")
    public void leaveNetherPvP(Player sender) {
        if (this.netherPvPQueueManager.isPlayerInPvPQueue(sender)) {
            this.netherPvPQueueManager.removePlayerFromPvpQueue(sender);
            sender.sendMessage(CC.translate("&c&lNetherPvP &8" + Arrow.arrow() + "&7 You have &cremoved&7 your NetherPvP match"));
        }

        if (this.netherPvPQueueManager.isPlayerInArena(sender)) {
            Player oposingPlayer = this.netherPvPQueueManager.getOposingPlayer(sender);
            if (oposingPlayer == null) {
                System.out.println("something went wrong in netherpvp");
                return;
            }
            this.netherPvPQueueManager.endMatch(oposingPlayer, sender);
        }
    }
}
