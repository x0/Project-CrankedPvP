package net.crankedpvp.spawners;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import me.mattstudios.mf.base.components.TypeResult;
import net.crankedpvp.crankedutils.utils.PluginUtils;
import net.crankedpvp.spawners.commands.*;
import net.crankedpvp.spawners.guis.AntiAFKGrindingGUI;
import net.crankedpvp.spawners.language.LanguageHandler;
import net.crankedpvp.spawners.listeners.*;
import net.crankedpvp.spawners.struct.ftop.FactionsTopManager;
import net.crankedpvp.spawners.struct.ftop.RecalculationTask;
import net.crankedpvp.spawners.struct.grinding.GrindingManager;
import net.crankedpvp.spawners.struct.spawners.SpawnerManager;
import net.crankedpvp.spawners.utils.ConfigManager;
import net.crankedpvp.spawners.utils.MobStackerUtils;
import org.bukkit.Bukkit;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.*;

@Getter
public class SpawnerPlugin extends JavaPlugin {

    @Getter
    private static SpawnerPlugin instance;

    @Getter
    public static List<Player> coolDownSpawnerPlace = new ArrayList<>();
    @Getter
    private List<UUID> waitingForAfkGrindingVerification;
    @Getter
    private Map<UUID, Integer> afkGrinders;
    private LanguageHandler languagehandler;
    private ConfigManager configManager;
    private FactionsTopManager factionsTopManager;
    private MobStackerUtils mobStackerUtils;
    private CommandManager commandManager;
    private SpawnerManager spawnerManager;
    private GrindingManager grindingManager;

    @Override
    public void onEnable() {
        instance = this;

        this.mobStackerUtils = new MobStackerUtils();

        this.languagehandler = new LanguageHandler(this);
        this.languagehandler.load();
        this.configManager = new ConfigManager(this);
        this.configManager.setupFiles();

        this.factionsTopManager = new FactionsTopManager(this);

        this.commandManager = new CommandManager(this, true);
        registerCommandParameters();
        commandManager.register(new CommandAdminFactionsTop(this), new CommandFactionsTop(this),new CommandAdminSpawner(), new CommandGiveSpawner(), new CommandSplitSpawners(), new CommandStackSpawners(), new CommandStopSpawnersPlace());

       this.spawnerManager = new SpawnerManager(this);
       spawnerManager.loadAll();

       Bukkit.getScheduler().scheduleAsyncRepeatingTask(this, ()-> {
           spawnerManager.saveAll();
       }, 60L, 5*20*60);

        new RecalculationTask(this).runTaskTimerAsynchronously(this, 100L, 18000L);

        this.grindingManager = new GrindingManager();
        this.registerListeners();
        this.afkGrinders = new HashMap<>();
        this.waitingForAfkGrindingVerification = new ArrayList<>();

        Bukkit.getScheduler().runTaskLater(this, MobStackerUtils::onEnable, 20L);

    }

    @Override
    public void onDisable() {
        spawnerManager.saveAll();
        instance = null;
    }

    public void registerListeners() {
        PluginUtils.registerListeners(this,
                new SpawnerBreakListener(),
                new CombineSpawnersInventoryListener(),
                new EntityStackerListener(this),
                new MobSpawnerListener(this),
                new FtopCommandListener(this),
                new GrindingGuiClose(),
                new SpawnerSpawnListener(this)
        );
    }

    private void registerCommandParameters() {
        this.commandManager.getParameterHandler().register(EntityType.class, argument -> {
            EntityType type = EntityType.valueOf(String.valueOf(argument).toUpperCase());
            return new TypeResult(type, argument);
        });
    }

    public void addPlayerToAfkGrinding(Player p) {
        UUID uuid = p.getUniqueId();

        if (afkGrinders.containsKey(uuid)) {
            int amount = afkGrinders.get(uuid);
            afkGrinders.put(uuid, amount+1);
        } else {
            afkGrinders.put(uuid, 1);
        }

        int amount = afkGrinders.get(uuid);
        if (amount >= 5000) {
            p.closeInventory();
            //CaptchaAPI.forceCaptchaForPlayer(p);
            this.afkGrinders.put(uuid, 1);
            AntiAFKGrindingGUI antiAFKGrindingGUI = new AntiAFKGrindingGUI(p);
            antiAFKGrindingGUI.getAntiAfkGrindingGui().open(p);
        }


    }



}
