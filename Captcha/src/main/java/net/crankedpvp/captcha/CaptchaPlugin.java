package net.crankedpvp.captcha;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.captcha.commands.AdminCaptchaCommand;
import net.crankedpvp.captcha.struct.CaptchaManager;
import org.bukkit.plugin.java.JavaPlugin;

public class CaptchaPlugin extends JavaPlugin {

    @Getter
    private static CaptchaPlugin instance;

    @Getter
    private CommandManager commandManager;

    @Getter
    private CaptchaManager captchaManager;

    @Override
    public void onEnable() {
        instance = this;

        this.commandManager = new CommandManager(this);
        this.commandManager.register(new AdminCaptchaCommand(this));

        this.captchaManager = new CaptchaManager(this);

    }

    @Override
    public void onDisable() {
        instance = null;
    }

}