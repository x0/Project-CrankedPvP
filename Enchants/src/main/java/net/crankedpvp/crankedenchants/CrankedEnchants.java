package net.crankedpvp.crankedenchants;

import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.crankedpvp.crankedenchants.commands.*;
import net.crankedpvp.crankedenchants.gkits.Gkit;
import net.crankedpvp.crankedenchants.gkits.GkitManager;
import net.crankedpvp.crankedenchants.gkits.users.User;
import net.crankedpvp.crankedenchants.gkits.users.UserAdapter;
import net.crankedpvp.crankedenchants.gkits.users.UserManager;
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
import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import me.mattstudios.mf.base.components.TypeResult;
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
    private GkitManager gkitManager;
    private UserManager userManager;
    private final Gson gson = new GsonBuilder()
            .setPrettyPrinting()
            .serializeNulls()
            .registerTypeAdapter(User.class, new UserAdapter())
            .excludeFieldsWithoutExposeAnnotation()
            .setFieldNamingPolicy(FieldNamingPolicy.IDENTITY)
            .create();

    @Override
    public void onEnable() {
        instance = this;

        this.languageHandler = new LanguageHandler(this);
        this.languageHandler.load();

        this.soulManager = new SoulManager();

        this.enchantRegister = new EnchantRegister(this);
        this.enchantRegister.initialize();

        this.configManager = new ConfigManager(this);
        this.configManager.setupFiles();

        this.gkitManager = new GkitManager(this);
        this.gkitManager.initialize();

        this.userManager = new UserManager(this);
        this.userManager.loadAll();

        this.commandManager = new CommandManager(this);

        this.registerListeners();

        new SoulDrainTask(this).runTaskTimer(this, 0L, 10L);

        //So it runs after all plugins are loaded cause I register enchants in other plugins too
        Bukkit.getScheduler().runTask(this, () -> {
            this.enchantConfigManager = new EnchantConfigManager(this);
            this.enchantConfigManager.setupFiles();

            this.registerCommandParameters();
            this.registerCommandCompletion();

            this.commandManager.register(new DupeCommand(this), new AdminEnchantsCommand(this), new EnchantsCommand(), new EnchanterCommand(), new ApplyCommand(), new Tinkerer(), new SplitSoulsCommand(), new WithdrawSoulsCommand());
        });
    }

    @Override
    public void onDisable() {
        this.userManager.saveAll();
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

        this.commandManager.getParameterHandler().register(Gkit.class, argument -> {
            Gkit gkit = this.gkitManager.getGkitFromID(String.valueOf(argument).toLowerCase(Locale.ROOT));
            return new TypeResult(gkit, argument);
        });
    }

    private void registerCommandCompletion() {
        this.commandManager.getCompletionHandler().register("#enchants", input -> this.enchantRegister.getEnchantments().stream().map(Enchantment::getID).collect(Collectors.toList()));

        this.commandManager.getCompletionHandler().register("#gkits", input -> this.gkitManager.getGkits().stream().map(Gkit::getID).collect(Collectors.toList()));
    }

    private void registerListeners() {
        PluginManager pm = Bukkit.getPluginManager();
        pm.registerEvents(new BookListeners(this), this);
        pm.registerEvents(new EnchantmentListener(), this);
        pm.registerEvents(new ItemListener(this), this);
        pm.registerEvents(new SoulListener(this), this);
        pm.registerEvents(new ArmorSwapListener(this), this);
        pm.registerEvents(new TinkererListeners(), this);
        pm.registerEvents(new GkitGemApplyListener(this), this);
    }
}
