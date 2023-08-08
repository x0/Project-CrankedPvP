package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.guis.NetherPvPGUI;
import org.bukkit.entity.Player;

@Command("netherpvp")
public class NetherPvPCommand extends CommandBase {

    private final CrankedCore plugin;

    public NetherPvPCommand(CrankedCore plugin) {
        this.plugin = plugin;
    }

    @Default
    public void netherPvP(Player sender) {
        NetherPvPGUI netherPvPGUI = new NetherPvPGUI();
        netherPvPGUI.getGui().open(sender);
    }
}
