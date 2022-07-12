package net.crankedpvp.crankedpets;

import lombok.Getter;
import net.crankedpvp.crankedpets.language.LanguageHandler;
import net.crankedpvp.crankedpets.listeners.PetListeners;
import net.crankedpvp.crankedutils.utils.PluginUtils;
import org.bukkit.plugin.java.JavaPlugin;

public class CrankedPets extends JavaPlugin {

    @Getter
    public static CrankedPets instance;
    public LanguageHandler languageHandler;

    @Override
    public void onEnable() {
        instance = this;

        this.languageHandler = new LanguageHandler(this);
        this.languageHandler.load();

        PluginUtils.registerListeners(this, new PetListeners());
    }
}
