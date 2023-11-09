package net.crankedpvp.crankedutils;

import lombok.Getter;
import lombok.SneakyThrows;
import me.mattstudios.mf.base.CommandManager;
import me.mattstudios.mf.base.components.TypeResult;
import net.crankedpvp.crankedutils.commands.DebugModifierCommand;
import net.crankedpvp.crankedutils.commands.DebugPotionsCommand;
import net.crankedpvp.crankedutils.commands.ReloadConfigCommand;
import net.crankedpvp.crankedutils.listeners.ArmorListener;
import net.crankedpvp.crankedutils.listeners.DamageDebugHelpListener;
import net.crankedpvp.crankedutils.listeners.DupePatch;
import net.crankedpvp.crankedutils.modifiers.ModifierType;
import net.crankedpvp.crankedutils.potion.PotionManager;
import net.crankedpvp.crankedutils.utils.DamageHandler;
import net.crankedpvp.crankedutils.utils.FactionUtils;
import net.crankedpvp.crankedutils.utils.cache.CacheManager;
import net.crankedpvp.crankedutils.utils.config.ConfigManager;
import net.crankedpvp.crankedutils.utils.cosmicgui.GUIListener;
import org.bukkit.Bukkit;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

@Getter
public class CrankedUtils extends JavaPlugin {

    @Getter
    public static CrankedUtils instance;

    private CacheManager cacheManager;
    private ConfigManager configManager;
    private DamageHandler damageHandler;
    private CommandManager commandManager;
    private PotionManager potionManager;


    @SneakyThrows
    @Override
    public void onEnable() {
        instance = this;

        this.configManager = new ConfigManager(this);
        this.configManager.setupFiles();

        this.cacheManager = new CacheManager();

        this.damageHandler = new DamageHandler(this);

        PluginManager pm = Bukkit.getPluginManager();
        pm.registerEvents(new ArmorListener(), this);
        pm.registerEvents(new GUIListener(), this);
        pm.registerEvents(new DupePatch(), this);
        pm.registerEvents(new DamageDebugHelpListener(), this);

        //pm.registerEvents(new PotionEffectListener(), this);

        this.commandManager = new CommandManager(this);
        this.registerCommandParameters();
        this.commandManager.register(new ReloadConfigCommand(this));
        this.commandManager.register(new DebugPotionsCommand());
        this.commandManager.register(new DebugModifierCommand());

        this.potionManager = new PotionManager();

        FactionUtils.init();

    }

    private void registerCommandParameters() {
        this.commandManager.getParameterHandler().register(ModifierType.class, argument -> {
            ModifierType modifierType = ModifierType.valueOf(String.valueOf(argument).toUpperCase());
            return new TypeResult(modifierType, argument);
        });
    }

    @Override
    public void onDisable() {
        FactionUtils.destroy();
        instance = null;
    }
}
