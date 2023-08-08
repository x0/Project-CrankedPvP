package net.crankedpvp.combatlog;

import com.lunarclient.bukkitapi.cooldown.LCCooldown;
import com.lunarclient.bukkitapi.cooldown.LunarClientAPICooldown;
import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.combatlog.commands.AdminCombatCommand;
import net.crankedpvp.combatlog.commands.ToggleBarCommand;
import net.crankedpvp.combatlog.language.Language;
import net.crankedpvp.combatlog.language.LanguageHandler;
import net.crankedpvp.combatlog.listeners.CombatDamageListener;
import net.crankedpvp.combatlog.listeners.CombatWhitelistedCommand;
import net.crankedpvp.combatlog.tasks.CombatTimer;
import net.crankedpvp.crankedutils.utils.PluginUtils;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.plugin.java.JavaPlugin;

@Getter
public class CombatlogPlugin extends JavaPlugin {
    @Getter
    private static CombatlogPlugin instance;
    private LanguageHandler languageHandler;
    private CommandManager commandManager;
    public void onEnable() {
        LunarClientAPICooldown.registerCooldown(new LCCooldown("CombatTag", Long.parseLong(Language.COMBAT_DURATION.getValue()), Material.DIAMOND_SWORD));
        instance = this;
        this.languageHandler = new LanguageHandler(this);
        this.languageHandler.load();
        PluginUtils.registerListeners(this, new CombatDamageListener(), new CombatWhitelistedCommand());
        Bukkit.getScheduler().scheduleSyncRepeatingTask(this, new CombatTimer(), 20L, 20L);
        this.commandManager = new CommandManager(this);
        commandManager.register(new AdminCombatCommand());
        commandManager.register(new ToggleBarCommand());

    }

    public void onDisable() {
        CombatTimer.playersInCombat.clear();
        instance = null;
    }
}
