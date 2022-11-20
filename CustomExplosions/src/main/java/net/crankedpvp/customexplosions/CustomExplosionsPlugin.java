package net.crankedpvp.customexplosions;

import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.ProtocolManager;
import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import me.mattstudios.mf.base.components.TypeResult;
import net.crankedpvp.customexplosions.commands.AdminExplosiveCommand;
import net.crankedpvp.customexplosions.listeners.CreeperListener;
import net.crankedpvp.customexplosions.listeners.TntListener;
import net.crankedpvp.customexplosions.struct.CreeperTypes;
import net.crankedpvp.customexplosions.struct.TNTTypes;
import org.bukkit.command.CommandExecutor;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Arrays;
import java.util.stream.Collectors;

@Getter
public class CustomExplosionsPlugin extends JavaPlugin {
    @Getter
    private static CustomExplosionsPlugin instance;

    private ProtocolManager protocolManager;
    private CommandManager commandManager;


    public void onEnable() {
        instance = this;
        this.commandManager = new CommandManager(this, true);
        registerCommandParameters();
        registerCommandCompletion();
        registerCommands();
        this.registerListeners();
        this.protocolManager = ProtocolLibrary.getProtocolManager();
    }

    public void onDisable() {
        instance = null;
    }



    private void registerListeners() {
        //this.getServer().getPluginManager().registerEvents((Listener)new TntListener(), (Plugin)this);
        this.getServer().getPluginManager().registerEvents((Listener)new CreeperListener(), (Plugin)this);

    }

    private void registerCommands() {
        commandManager.register(new AdminExplosiveCommand());
    }

    private void registerCommandParameters() {
        this.commandManager.getParameterHandler().register(TNTTypes.class, argument -> {
            TNTTypes tntTypes = TNTTypes.valueOf(String.valueOf(argument).toUpperCase());
            return new TypeResult(tntTypes, argument);
        });
        this.commandManager.getParameterHandler().register(CreeperTypes.class, argument -> {
            CreeperTypes creeperTypes = CreeperTypes.valueOf(String.valueOf(argument).toUpperCase());
            return new TypeResult(creeperTypes, argument);
        });
    }

    private void registerCommandCompletion() {
        this.commandManager.getCompletionHandler().register("#creepertypes", input -> {
            return Arrays.stream(CreeperTypes.values()).map(CreeperTypes::name).collect(Collectors.toList());
        });
        this.commandManager.getCompletionHandler().register("#tnttypes", input -> {
            return Arrays.stream(TNTTypes.values()).map(TNTTypes::name).collect(Collectors.toList());
        });
    }

}

