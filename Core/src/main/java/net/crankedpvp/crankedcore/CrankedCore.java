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

@Getter
public class CrankedCore extends JavaPlugin {

    private LanguageHandler languageHandler;
    private Economy economy;
    private StaffChatManager staffChatManager;
    private CommandManager commandManager;
    private CrankedUserManager crankedUserManager;
    private AutoBroadcastTask autoBroadcastTask;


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
        
        autoBroadcastTask = new AutoBroadcastTask(this);
        autoBroadcastTask.setupMessages();
        autoBroadcastTask.runTaskTimerAsynchronously(this, 20, 90*20);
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
                , new ExpBottleListener()
                , new MoneyNoteListener()
                , new EnderpearlStackListener()
                , new MOTDListener()
                , new WarzoneClaimListener()
                , new KillTitleMessageListener()

        );

    }

    private void registerCommands() {
        this.commandManager.register(new BlessCommand(this));
        this.commandManager.register(new InvseeCommand(this));
        this.commandManager.register(new StaffChatCommand(this));
        this.commandManager.register(new GodsetCommand(this));
        this.commandManager.register(new ChatColorCommand(this));
        this.commandManager.register(new AdminCoreCommand());
        this.commandManager.register(new ExpBottleCommand());
        this.commandManager.register(new WithdrawCommand());
        this.commandManager.register(new NearCommand(this));
        this.commandManager.register(new TogglesCommand());
        this.commandManager.register(new RenameCommand());
        this.commandManager.register(new LoreCommand());
        this.commandManager.register(new ClearInventoryCommand(this));
        this.commandManager.register(new ToggleKillTitleCommand());
        this.commandManager.register(new ToggleFactionLandCommand());
        this.commandManager.register(new GiveallCommand());



    }

    private void setupEconomy() {
        RegisteredServiceProvider<Economy> provider = Bukkit.getServicesManager().getRegistration(Economy.class);
        if (provider != null) {
            this.economy = provider.getProvider();
        }
    }
}
