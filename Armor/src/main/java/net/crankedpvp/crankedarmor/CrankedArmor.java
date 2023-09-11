package net.crankedpvp.crankedarmor;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import me.mattstudios.mf.base.components.TypeResult;
import net.crankedpvp.crankedarmor.bard.BardEffectRegister;
import net.crankedpvp.crankedarmor.bard.cache.BardResistanceCache;
import net.crankedpvp.crankedarmor.bard.cache.BardStrengthCache;
import net.crankedpvp.crankedarmor.bard.tasks.CheckCachesTask;
import net.crankedpvp.crankedarmor.commands.AdminArmorSetCommand;
import net.crankedpvp.crankedarmor.commands.BardEffectsCommand;
import net.crankedpvp.crankedarmor.commands.DebugArmorSetCommand;
import net.crankedpvp.crankedarmor.commands.HeroicArmorSetCommand;
import net.crankedpvp.crankedarmor.language.LanguageHandler;
import net.crankedpvp.crankedarmor.listeners.*;
import net.crankedpvp.crankedarmor.listeners.bard.BardChangeHeldSlotListener;
import net.crankedpvp.crankedarmor.listeners.bard.BardClickSlotListener;
import net.crankedpvp.crankedarmor.managers.HeadlessAbilityManager;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.ArmorSetRegister;
import net.crankedpvp.crankedarmor.struct.config.ArmorConfigManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Arrays;
import java.util.stream.Collectors;

@Getter
public class CrankedArmor extends JavaPlugin {

    @Getter
    private static CrankedArmor instance;

    private BardEffectRegister bardEffectRegister;
    //private MageEffectRegister mageEffectRegister;
    private CommandManager commandManager;
    private ArmorSetRegister armorSetRegister;
    private LanguageHandler languageHandler;
    private ArmorConfigManager armorConfigManager;
    //private PirateFireEffectTask pirateFireEffectTask;
    //private InfernoBleedTask infernoBleedTask;
    //private RoverLanternTask roverLanternTask;
    private HeadlessAbilityManager headlessAbilityManager;

    private BardStrengthCache bardStrengthCache;
    private BardResistanceCache bardResistanceCache;

    @Override
    public void onEnable() {
        instance = this;
        this.languageHandler = new LanguageHandler(this);
        this.languageHandler.load();
        this.headlessAbilityManager = new HeadlessAbilityManager();
        this.armorSetRegister = new ArmorSetRegister();
        this.armorSetRegister.initialize();

        this.bardEffectRegister = new BardEffectRegister();
        this.bardEffectRegister.initialize();

        //this.mageEffectRegister = new MageEffectRegister();
        //this.mageEffectRegister.initialize();

        this.armorConfigManager = new ArmorConfigManager(this);
        this.armorConfigManager.setupFiles();

        this.commandManager = new CommandManager(this);
        this.registerCommandParameters();
        this.registerCommandCompletion();
        this.commandManager.register(new AdminArmorSetCommand(this));
        this.commandManager.register(new DebugArmorSetCommand());
        this.commandManager.register(new HeroicArmorSetCommand(this));
        this.commandManager.register(new BardEffectsCommand());

        this.bardStrengthCache = new BardStrengthCache();
        this.bardResistanceCache = new BardResistanceCache();
        //this.commandManager.register(new MageEffectsCommand());
        //this.pirateFireEffectTask = new PirateFireEffectTask();
        //this.infernoBleedTask = new InfernoBleedTask();
        //this.roverLanternTask = new RoverLanternTask();

        //this.registerTasks();

        CheckCachesTask checkCachesTask = new CheckCachesTask(this);
        checkCachesTask.runTaskTimer(this, 5 * 20L, 20L);
        this.registerListeners();
    }

    @Override
    public void onDisable() {
        instance = null;
    }

    private void registerListeners() {
        this.getServer().getPluginManager().registerEvents(new PlayerListener(), this);
        this.getServer().getPluginManager().registerEvents(new LootboxListener(), this);
        this.getServer().getPluginManager().registerEvents(new HeroicUpgradeListener(this), this);
        this.getServer().getPluginManager().registerEvents(new HeroicArmorDamageListener(), this);
        this.getServer().getPluginManager().registerEvents(new HeroicWeaponDamageListener(), this);
        this.getServer().getPluginManager().registerEvents(new AntiHarvesterListener(), this);
        this.getServer().getPluginManager().registerEvents(new BardChangeHeldSlotListener(), this);
        this.getServer().getPluginManager().registerEvents(new BardClickSlotListener(), this);
        this.getServer().getPluginManager().registerEvents(new net.crankedpvp.crankedarmor.bard.listeners.PlayerListener(this), this);
        //this.getServer().getPluginManager().registerEvents(new MageClickSlotListener(), this);
        this.getServer().getPluginManager().registerEvents(this.headlessAbilityManager, this);
        this.getServer().getPluginManager().registerEvents(new WeightedPvPListener(), this);
        this.getServer().getPluginManager().registerEvents(new LowerDamageForNoSet(), this);


    }

    /*
    public void registerTasks() {
        Bukkit.getScheduler().scheduleSyncRepeatingTask(this, pirateFireEffectTask, 20L, 40L);
        Bukkit.getScheduler().scheduleSyncRepeatingTask(this, infernoBleedTask, 20L, 20L);
        Bukkit.getScheduler().scheduleSyncRepeatingTask(this, roverLanternTask, 20L, 1L);

    }

     */



    private void registerCommandParameters() {
        this.commandManager.getParameterHandler().register(ArmorSet.class, argument -> {
            ArmorSet armorSet = this.armorSetRegister.getArmorSetFromID(this.armorSetRegister.getArmorIDFromName(String.valueOf(argument)));
            return new TypeResult(armorSet, argument);
        });
    }

    private void registerCommandCompletion() {
        this.commandManager.getCompletionHandler().register("#sets", input -> this.armorSetRegister.getArmorSets().stream().map(ArmorSet::getID).collect(Collectors.toList()));
        this.commandManager.getCompletionHandler().register("#boolean", input -> Arrays.asList("true", "false"));
    }

}
