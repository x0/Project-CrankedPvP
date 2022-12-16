package net.crankedpvp.crankedcore.managers;

import net.crankedpvp.crankedutils.utils.CC;
import lombok.Getter;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.utils.ConfigManager;
import net.crankedpvp.crankedutils.utils.serializer.item.ItemStackSerializer;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Getter
public class CommandBlockerManager {
    private List<String> blockedCommands;
    private CrankedCore plugin;

    public CommandBlockerManager(CrankedCore plugin) {
        this.plugin = plugin;
        this.blockedCommands = new ArrayList<>();
    }

    public void blockCommand(Player player, String command) {
        command = command.toLowerCase();
        if (isBlocked(command)) {
            player.sendMessage(CC.translate("&c&l(!)&c &7&n/" + command + "&c is already blocked!"));
            return;
        }

        blockedCommands.add(command);
        player.sendMessage(CC.translate("&a&l(!)&a You have blocked &7&n/" + command + "&a!"));
    }

    public void unBlockCommand(Player player, String command) {
        command = command.toLowerCase();
        if (!isBlocked(command)) {
            player.sendMessage(CC.translate("&c&l(!)&c &7&n/" + command + "&c is not a blocked command!"));
            return;
        }

        blockedCommands.remove(command);
        player.sendMessage(CC.translate("&a&l(!)&a You have unblocked &7&n/" + command + "&a!"));
    }

    public boolean isBlocked(String command) {
        command = command.toLowerCase();
        return blockedCommands.contains(command);
    }

    public void reloadConfig(CrankedCore plugin) {
        this.blockedCommands.clear();
        CrankedCore.getInstance().getConfigManager().getAbstractConfig(ConfigManager.ConfigFile.BLOCKED_COMMANDS).reloadConfig();
        loadCommands(plugin);
    }

    public void loadCommands(CrankedCore plugin) {
        ConfigManager configmanager = plugin.getConfigManager();
        FileConfiguration config = configmanager.getConfig(ConfigManager.ConfigFile.BLOCKED_COMMANDS);
        this.blockedCommands.addAll(config.getStringList("blocked"));
    }

    public void saveCommands(CrankedCore plugin) {
        ConfigManager configmanager = plugin.getConfigManager();
        FileConfiguration config = configmanager.getConfig(ConfigManager.ConfigFile.BLOCKED_COMMANDS);
        config.set("blocked", new ArrayList<>());
        config.set("blocked", this.blockedCommands);


        CrankedCore.getInstance().getConfigManager().getAbstractConfig(ConfigManager.ConfigFile.BLOCKED_COMMANDS).saveConfig();
    }

}
