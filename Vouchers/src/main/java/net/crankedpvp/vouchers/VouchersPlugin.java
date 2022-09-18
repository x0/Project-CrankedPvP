package net.crankedpvp.vouchers;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.vouchers.commands.VoucherCommand;
import net.crankedpvp.vouchers.listeners.VoucherListener;
import net.crankedpvp.vouchers.struct.VoucherRegister;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

public class VouchersPlugin extends JavaPlugin {

    @Getter
    private static VouchersPlugin instance;

    @Getter
    private VoucherRegister voucherRegister;

    @Getter
    private CommandManager commandManager;

    @Override
    public void onEnable() {
        instance = this;
        this.voucherRegister = new VoucherRegister(this);
        this.voucherRegister.createDefaultConfig("-example");
        this.voucherRegister.initializeVouchers();

        this.commandManager = new CommandManager(this);
        this.commandManager.register(new VoucherCommand(this));

        this.registerListeners();
    }

    private void registerListeners() {
        PluginManager pluginManager = this.getServer().getPluginManager();
        pluginManager.registerEvents(new VoucherListener(this), this);
    }


    @Override
    public void onDisable() {
        instance = null;
    }
}
