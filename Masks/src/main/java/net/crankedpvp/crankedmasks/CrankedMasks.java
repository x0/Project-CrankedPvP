package net.crankedpvp.crankedmasks;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import me.mattstudios.mf.base.components.TypeResult;
import net.crankedpvp.crankedmasks.commands.AdminMaskCommand;
import net.crankedpvp.crankedmasks.commands.MasksCommand;
import net.crankedpvp.crankedmasks.language.LanguageHandler;
import net.crankedpvp.crankedmasks.listeners.MaskListener;
import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedmasks.struct.MaskSkinManager;
import net.crankedpvp.crankedmasks.struct.MasksRegister;
import net.crankedpvp.crankedmasks.struct.config.MaskConfigManager;
import net.crankedpvp.crankedutils.utils.PluginUtils;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.stream.Collectors;

@Getter
public class CrankedMasks extends JavaPlugin {
    @Getter
    private static CrankedMasks instance;

    private MasksRegister masksRegister;
    private LanguageHandler languageHandler;
    private CommandManager commandManager;
    private MaskSkinManager maskSkinManager;
    private MaskConfigManager maskConfigManager;

    @Override
    public void onEnable() {
        instance = this;

        this.languageHandler = new LanguageHandler(this);
        this.languageHandler.load();

        this.maskSkinManager = new MaskSkinManager();
        this.maskSkinManager.load(this);

        this.masksRegister = new MasksRegister();
        this.masksRegister.initialize();

        this.maskConfigManager = new MaskConfigManager(this);
        this.maskConfigManager.setupFiles();

        this.commandManager = new CommandManager(this);
        this.registerCommandParameters();
        this.registerCommandCompletion();
        this.commandManager.register(new AdminMaskCommand(this));
        this.commandManager.register(new MasksCommand());



        PluginUtils.registerListeners(this, new MaskListener());
    }

    private void registerCommandParameters() {
        this.commandManager.getParameterHandler().register(Mask.class, argument -> {
            Mask mask = this.masksRegister.getMaskFromID(this.masksRegister.getMaskIDFromName(String.valueOf(argument)));
            return new TypeResult(mask, argument);
        });
    }

    private void registerCommandCompletion() {
        this.commandManager.getCompletionHandler().register("#masks", input -> this.masksRegister.getMasks().stream().map(Mask::getID).collect(Collectors.toList()));
    }

    @Override
    public void onDisable() {
        this.maskSkinManager.unload();
        instance = null;
    }
}
