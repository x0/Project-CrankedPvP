package net.astropvp.combatlog;

import java.io.File;

import lombok.Getter;
import net.astropvp.combatlog.language.LanguageHandler;
import net.astropvp.combatlog.listeners.CombatDamageListener;
import net.astropvp.combatlog.tasks.CombatTimer;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

@Getter
public class CombatlogPlugin extends JavaPlugin {
    @Getter
    private static CombatlogPlugin instance;
    private LanguageHandler languageHandler;

    public void onEnable() {
        instance = this;
        this.languageHandler = new LanguageHandler(this);
    }

    public void onDisable() {
        CombatTimer.playersInCombat.clear();
        instance = null;
    }
}
