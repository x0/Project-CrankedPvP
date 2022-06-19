package net.crankedpvp.crankedutils.commands;

import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.utils.config.ConfigManager;
import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import org.bukkit.entity.Player;

@Command("nreload")
@Alias("nightmarereload")
public class ReloadConfigCommand extends CommandBase {

    private final ConfigManager configManager;

    public ReloadConfigCommand(CrankedUtils plugin) {
        this.configManager = plugin.getConfigManager();
    }

    @Default
    public void mainCommand(Player sender)  {
        this.configManager.reloadFiles();
    }
}
