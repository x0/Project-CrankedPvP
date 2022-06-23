package net.crankedpvp.crankedarmor;

import net.crankedpvp.crankedarmor.commands.AdminArmorSetCommand;
import net.crankedpvp.crankedarmor.language.LanguageHandler;
import net.crankedpvp.crankedarmor.listeners.PlayerListener;
import net.crankedpvp.crankedarmor.listeners.WinePlayerListeners;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.ArmorSetRegister;
import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import me.mattstudios.mf.base.components.TypeResult;
import net.crankedpvp.crankedarmor.struct.config.ArmorConfigManager;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.logging.Level;
import java.util.stream.Collectors;

@Getter
public class CrankedArmor extends JavaPlugin {

    @Getter
    private static CrankedArmor instance;

    private CommandManager commandManager;
    private ArmorSetRegister armorSetRegister;
    private LanguageHandler languageHandler;
    private ArmorConfigManager armorConfigManager;

    @Override
    public void onEnable() {
        instance = this;

        this.languageHandler = new LanguageHandler(this);
        this.languageHandler.load();

        this.armorSetRegister = new ArmorSetRegister();
        this.armorSetRegister.initialize();

        this.armorConfigManager = new ArmorConfigManager(this);
        this.armorConfigManager.setupFiles();

        this.commandManager = new CommandManager(this);
        this.registerCommandParameters();
        this.registerCommandCompletion();
        this.commandManager.register(new AdminArmorSetCommand(this));

        this.registerListeners();

        try {
            isWineServer();
            this.registerWineListeners();
        } catch (ClassNotFoundException e) {
            Bukkit.getLogger().log(Level.WARNING, "This server is not running wine spigot: KOTH set ability disabled");
        }
    }

    @Override
    public void onDisable() {
        instance = null;
    }

    private void registerListeners() {
        this.getServer().getPluginManager().registerEvents(new PlayerListener(), this);
    }

    private void registerWineListeners() {
        this.getServer().getPluginManager().registerEvents(new WinePlayerListeners(), this);
    }

    private void registerCommandParameters() {
        this.commandManager.getParameterHandler().register(ArmorSet.class, argument -> {
            ArmorSet armorSet = this.armorSetRegister.getArmorSetFromID(this.armorSetRegister.getEnchantIDFromName(String.valueOf(argument)));
            return new TypeResult(armorSet, argument);
        });
    }

    private void registerCommandCompletion() {
        this.commandManager.getCompletionHandler().register("#sets", input -> {
            return this.armorSetRegister.getArmorSets().stream().map(ArmorSet::getID).collect(Collectors.toList());
        });
    }

    public static void isWineServer() throws ClassNotFoundException {
        Class.forName("org.bukkit.event.entity.PotionEffectAddEvent");
    }
}
