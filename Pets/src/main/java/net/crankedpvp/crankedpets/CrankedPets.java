package net.crankedpvp.crankedpets;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import me.mattstudios.mf.base.components.TypeResult;
import net.crankedpvp.crankedpets.commands.AdminPetCommand;
import net.crankedpvp.crankedpets.commands.PetsCommand;
import net.crankedpvp.crankedpets.language.LanguageHandler;
import net.crankedpvp.crankedpets.listeners.ApplyPetCollarListener;
import net.crankedpvp.crankedpets.listeners.PetListeners;
import net.crankedpvp.crankedpets.listeners.PlayerDeathListener;
import net.crankedpvp.crankedpets.managers.PassivePetManager;
import net.crankedpvp.crankedpets.struct.Pet;
import net.crankedpvp.crankedpets.struct.PetsRegister;
import net.crankedpvp.crankedpets.struct.config.PetConfigManager;
import net.crankedpvp.crankedpets.tasks.PassivePetTask;
import net.crankedpvp.crankedutils.utils.PluginUtils;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.stream.Collectors;

@Getter
public class CrankedPets extends JavaPlugin {

    @Getter
    public static CrankedPets instance;
    public LanguageHandler languageHandler;
    private PetsRegister petRegister;
    private CommandManager commandManager;
    private PetConfigManager petConfigManager;
    private PassivePetManager passivePetManager;

    @Override
    public void onEnable() {
        instance = this;

        this.languageHandler = new LanguageHandler(this);
        this.languageHandler.load();

        this.petRegister = new PetsRegister();
        this.petRegister.initialize();

        this.petConfigManager = new PetConfigManager(this);
        this.petConfigManager.setupFiles();

        this.commandManager = new CommandManager(this);
        this.registerCommandParameters();
        this.registerCommandCompletion();
        this.commandManager.register(new AdminPetCommand(this));
        this.commandManager.register(new PetsCommand());

        this.passivePetManager = new PassivePetManager();
        PluginUtils.registerListeners(this, new PetListeners(), new ApplyPetCollarListener(this), new PlayerDeathListener(this));
        Bukkit.getScheduler().scheduleSyncRepeatingTask(this, new PassivePetTask(), 60L, 20L);
    }

    private void registerCommandParameters() {
        this.commandManager.getParameterHandler().register(Pet.class, argument -> {
            Pet pet = this.petRegister.getPetFromID(this.petRegister.getPetIDFromName(String.valueOf(argument)));
            return new TypeResult(pet, argument);
        });
    }

    private void registerCommandCompletion() {
        this.commandManager.getCompletionHandler().register("#pets", input -> this.petRegister.getPets().stream().map(Pet::getID).collect(Collectors.toList()));
    }

    @Override
    public void onDisable() {
        instance = null;
    }
}
