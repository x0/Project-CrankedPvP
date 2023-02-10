package net.crankedpvp.crankedenchants;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import me.mattstudios.mf.base.components.TypeResult;
import net.crankedpvp.crankedenchants.commands.*;
import net.crankedpvp.crankedenchants.language.LanguageHandler;
import net.crankedpvp.crankedenchants.listeners.*;
import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedenchants.struct.config.ConfigManager;
import net.crankedpvp.crankedenchants.struct.config.EnchantConfigManager;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.items.OrbBuilder;
import net.crankedpvp.crankedenchants.struct.souls.SoulManager;
import net.crankedpvp.crankedenchants.tasks.SoulDrainTask;
import org.bukkit.Bukkit;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Locale;
import java.util.stream.Collectors;

@Getter
public class CrankedEnchants extends JavaPlugin {

    @Getter
    private static CrankedEnchants instance;
    private EnchantRegister enchantRegister;
    private CommandManager commandManager;
    private EnchantConfigManager enchantConfigManager;
    private SoulManager soulManager;
    private LanguageHandler languageHandler;
    private ConfigManager configManager;
    private HeadlessAbilityManager headlessAbilityManager;

    @Override
    public void onEnable() {
        instance = this;

        this.languageHandler = new LanguageHandler(this);
        this.languageHandler.load();

        this.soulManager = new SoulManager();

        Bukkit.getPluginManager().registerEvents(this.headlessAbilityManager = new HeadlessAbilityManager(), this);

        this.enchantRegister = new EnchantRegister(this);
        this.enchantRegister.initialize();

        this.configManager = new ConfigManager(this);
        this.configManager.setupFiles();

        this.commandManager = new CommandManager(this);

        this.registerListeners();

        new SoulDrainTask(this).runTaskTimer(this, 0L, 10L);

        //So it runs after all plugins are loaded because I register enchants in other plugins too
        Bukkit.getScheduler().runTask(this, () -> {
            this.enchantConfigManager = new EnchantConfigManager(this);
            this.enchantConfigManager.setupFiles();

            this.registerCommandParameters();
            this.registerCommandCompletion();

            this.commandManager.register(new DupeCommand(this), new AdminEnchantsCommand(this), new EnchantsCommand(), new EnchanterCommand(), new ApplyCommand(), new SplitSoulsCommand(), new WithdrawSoulsCommand());
        });
    }

    @Override
    public void onDisable() {
        instance = null;
    }

    private void registerCommandParameters() {
        this.commandManager.getParameterHandler().register(Enchantment.class, argument -> {
            Enchantment enchantment = this.enchantRegister.getEnchantmentFromID(String.valueOf(argument).toLowerCase(Locale.ROOT));
            return new TypeResult(enchantment, argument);
        });

        this.commandManager.getParameterHandler().register(EnchantTier.class, argument -> {
            EnchantTier enchantTier = EnchantTier.valueOf(String.valueOf(argument).toUpperCase());
            return new TypeResult(enchantTier, argument);
        });

        this.commandManager.getParameterHandler().register(OrbBuilder.OrbType.class, argument -> {
            OrbBuilder.OrbType orbType = OrbBuilder.OrbType.valueOf(String.valueOf(argument).toUpperCase());
            return new TypeResult(orbType, argument);
        });
    }

    private void registerCommandCompletion() {
        this.commandManager.getCompletionHandler().register("#enchants", input -> this.enchantRegister.getEnchantments().stream().map(Enchantment::getID).collect(Collectors.toList()));
    }

    private void registerListeners() {
        PluginManager pm = Bukkit.getPluginManager();
        pm.registerEvents(new BookListeners(this), this);
        pm.registerEvents(new EnchantmentListener(), this);
        pm.registerEvents(new ItemListener(this), this);
        pm.registerEvents(new SoulListener(this), this);
        pm.registerEvents(new ArmorSwapListener(this), this);
        pm.registerEvents(new TinkererListeners(), this);
    }
}
