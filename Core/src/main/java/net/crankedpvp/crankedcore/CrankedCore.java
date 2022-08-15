package net.crankedpvp.crankedcore;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.crankedcore.commands.*;
import net.crankedpvp.crankedcore.data.CrankedUserManager;
import net.crankedpvp.crankedcore.language.LanguageHandler;
import net.crankedpvp.crankedcore.listeners.*;
import net.crankedpvp.crankedcore.managers.StaffChatManager;
import net.crankedpvp.crankedcore.tasks.AutoBroadcastTask;
import net.crankedpvp.crankedutils.utils.PluginUtils;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;

@Getter
public class CrankedCore extends JavaPlugin {

    private LanguageHandler languageHandler;
    private Economy economy;
    private StaffChatManager staffChatManager;
    private CommandManager commandManager;
    private CrankedUserManager crankedUserManager;


    @Getter
    private static CrankedCore instance;

    public void onEnable() {
        instance = this;
        this.commandManager = new CommandManager(this);
        this.languageHandler = new LanguageHandler(this);
        this.languageHandler.load();
        this.staffChatManager = new StaffChatManager();
        this.crankedUserManager = new CrankedUserManager(this);
        setupEconomy();
        registerCommands();
        registerListeners();
        crankedUserManager.loadAll();

        AutoBroadcastTask autoBroadcastTask = new AutoBroadcastTask(this);
        autoBroadcastTask.setupMessages();
        this.getServer().getScheduler().scheduleAsyncRepeatingTask(this, () -> autoBroadcastTask.runTaskAsynchronously(this), 20L, 7 * 20L);

    }

    public void onDisable() {
        crankedUserManager.saveAll();
        instance = null;
    }

    private void registerListeners() {
        PluginUtils.registerListeners(this
                , new ChatListener(this)
                , new AntiBoatListener()
                , new AntiMinecartListener()
                , new AntiBookEnchantListener()
                , new AlwaysSunnyListener()
                , new AntiBedListener()
                , new AntiBlockGlitchListener()
                , new AntiDroppedItemRemoveListener()
                , new AntiDrownListener()
                , new AntiFallDamageListener()
                , new AntiHopperListener()
                , new AntiMinecartListener()
                , new AntiSlimeSplitListener()
                , new NoHungerListener()
                , new AutoFlyListener()

        );

    }

    private void registerCommands() {
        this.commandManager.register(new BlessCommand(this));
        this.commandManager.register(new InvseeCommand(this));
        this.commandManager.register(new StaffChatCommand(this));
        this.commandManager.register(new GodsetCommand(this));
        this.commandManager.register(new ChatColorCommand(this));
        this.commandManager.register(new AdminCoreCommand());


    }

    private void setupEconomy() {
        RegisteredServiceProvider<Economy> provider = Bukkit.getServicesManager().getRegistration(Economy.class);
        if (provider != null) {
            this.economy = provider.getProvider();
        }
    }
}
