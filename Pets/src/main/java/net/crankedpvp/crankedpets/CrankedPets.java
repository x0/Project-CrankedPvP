package net.crankedpvp.crankedpets;

import lombok.Getter;
import net.crankedpvp.crankedpets.language.LanguageHandler;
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
    }
}
