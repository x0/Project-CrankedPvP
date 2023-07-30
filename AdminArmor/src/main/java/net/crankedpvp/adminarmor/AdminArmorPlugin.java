package net.crankedpvp.adminarmor;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.adminarmor.commands.AdminArmorCommand;
import net.crankedpvp.adminarmor.inventory.AdminArmorInventory;
import net.crankedpvp.adminarmor.struct.AdminArmor;
import net.crankedpvp.adminarmor.struct.AdminArmorRegister;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Arrays;
import java.util.stream.Collectors;

public class AdminArmorPlugin extends JavaPlugin {

    @Getter
    private static AdminArmorPlugin instance;
    @Getter
    private AdminArmorRegister adminArmorRegister;
    @Getter
    private CommandManager commandManager;

    @Getter
    private AdminArmorInventory adminArmorInventory;

    @Override
    public void onEnable() {
        instance = this;
        this.adminArmorRegister = new AdminArmorRegister(this);
        this.adminArmorRegister.initialize();

        this.commandManager = new CommandManager(this);
        this.registerCommandCompletion();
        this.commandManager.register(new AdminArmorCommand(this));

        this.adminArmorInventory = new AdminArmorInventory();

    }


    @Override
    public void onDisable() {

    }


    private void registerCommandCompletion() {
        this.commandManager.getCompletionHandler().register("#adminarmor", input -> this.adminArmorRegister.getAdminArmor().stream().map(AdminArmor::getID).collect(Collectors.toList()));
        this.commandManager.getCompletionHandler().register("#boolean", input -> Arrays.asList("true", "false"));
    }

}
