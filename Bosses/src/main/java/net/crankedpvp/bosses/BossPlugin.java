package net.crankedpvp.bosses;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import me.mattstudios.mf.base.components.TypeResult;
import net.crankedpvp.bosses.abilities.BroodMotherMinion;
import net.crankedpvp.bosses.abilities.NoPot;
import net.crankedpvp.bosses.commands.AdminCommand;
import net.crankedpvp.bosses.commands.BossesCommand;
import net.crankedpvp.bosses.language.LanguageHandler;
import net.crankedpvp.bosses.listeners.BossListeners;
import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.bosses.struct.BossManager;
import net.crankedpvp.bosses.struct.BossRegister;
import net.crankedpvp.bosses.struct.config.BossConfigManager;
import net.crankedpvp.crankedutils.utils.PluginUtils;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Locale;
import java.util.stream.Collectors;

@Getter
public class BossPlugin extends JavaPlugin {

    @Getter
    private static BossPlugin instance;

    private CommandManager commandManager;
    private BossRegister bossRegister;
    private BossManager bossManager;
    private LanguageHandler languageHandler;
    private BossConfigManager bossConfigManager;

    @Override
    public void onEnable() {
        instance = this;
        this.languageHandler = new LanguageHandler(this);
        this.languageHandler.load();

        this.bossRegister = new BossRegister(this);
        this.bossRegister.initialize();

        this.bossManager = new BossManager();
        this.commandManager = new CommandManager(this);

        PluginUtils.registerListeners(this,
                new BossListeners(this),
                new NoPot(),
                new BroodMotherMinion());

        Bukkit.getScheduler().runTask(this, () -> {
            this.bossConfigManager = new BossConfigManager(this);
            this.bossConfigManager.setupFiles();

            this.registerCommandParameters();
            this.registerCommandCompletion();

            this.commandManager.register(new AdminCommand(this), new BossesCommand());
        });


    }

    @Override
    public void onDisable() {
        this.getBossManager().killAllAliveBosses();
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
            return BossRegister.getInstance().getRegisteredBosses().values().stream().map(Boss::getID).collect(Collectors.toList());
        });
    }
}
