package net.crankedpvp.grindingsword;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.grindingsword.struct.EnchantRegister;
import org.bukkit.plugin.java.JavaPlugin;

public class GrindingSwordPlugin extends JavaPlugin {

    @Getter
    private static GrindingSwordPlugin instance;

    private CommandManager commandManager;
    @Getter
    private EnchantRegister enchantRegister;

    @Override
    public void onEnable() {
        instance = this;
        this.commandManager = new CommandManager(this);
        this.commandManager.register();

        this.enchantRegister = new EnchantRegister(this);
        this.enchantRegister.initialize();
    }
}
