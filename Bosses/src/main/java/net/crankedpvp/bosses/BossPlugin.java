package net.crankedpvp.bosses;

import me.mattstudios.mf.base.CommandManager;
import me.mattstudios.mf.base.components.TypeResult;
import net.crankedpvp.bosses.commands.AdminCommand;
import net.crankedpvp.bosses.listeners.BossListeners;
import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.bosses.struct.BossRegister;
import net.crankedpvp.crankedutils.utils.PluginUtils;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Locale;
import java.util.stream.Collectors;

public class BossPlugin extends JavaPlugin {

    private CommandManager commandManager;
    private BossRegister bossRegister;

    @Override
    public void onEnable() {
        this.bossRegister = new BossRegister(this);
        this.bossRegister.initialize();

        PluginUtils.registerListeners(this, new BossListeners());

        this.commandManager = new CommandManager(this);
        this.registerCommandParameters();
        this.registerCommandCompletion();
        this.commandManager.register(new AdminCommand());
    }

    @Override
    public void onDisable() {
        this.bossRegister.unregisterAll();
    }

    private void registerCommandParameters() {
        this.commandManager.getParameterHandler().register(Boss.class, argument -> {
            Boss boss = BossRegister.getInstance().getBossFromID(String.valueOf(argument).toLowerCase(Locale.ROOT));
            return new TypeResult(boss, argument);
        });
    }

    private void registerCommandCompletion() {
        this.commandManager.getCompletionHandler().register("#bosses", input -> {
            return BossRegister.getInstance().getBosses().values().stream().map(Boss::getID).collect(Collectors.toList());
        });
    }
}
