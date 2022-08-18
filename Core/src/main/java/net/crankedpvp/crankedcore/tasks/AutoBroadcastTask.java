package net.crankedpvp.crankedcore.tasks;

import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.scheduler.BukkitRunnable;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class AutoBroadcastTask extends BukkitRunnable {

    private int currentMessage = 0;
    private List<List<String>> messages = new ArrayList<>(new ArrayList<>());

    private final CrankedCore plugin;
    public AutoBroadcastTask(CrankedCore plugin) {
        this.plugin = plugin;

    }




    private List<String> getNextMessage() {
        currentMessage++;
        if(currentMessage >= messages.size()) currentMessage = 0;
        return this.messages.get(currentMessage);
    }

    public void setupMessages() {

        File file = new File(this.plugin.getDataFolder(), "auto-messages.yml");

        file = new File(plugin.getDataFolder(), "auto-messages.yml");
        if (!file.exists()) {
            file.getParentFile().mkdirs();
            plugin.saveResource("auto-messages.yml", false);
        }

        YamlConfiguration yamlConfiguration = new YamlConfiguration();

        try {
            yamlConfiguration.load(file);
        } catch (IOException |org.bukkit.configuration.InvalidConfigurationException e) {
            e.printStackTrace();
        }

        for(String test : yamlConfiguration.getConfigurationSection("Messages").getKeys(false)) {
            messages.add(yamlConfiguration.getStringList("Messages." + test));
        }
    }

    public void reload() {
        messages.clear();
        File file = new File(this.plugin.getDataFolder(), "auto-messages.yml");
        YamlConfiguration yamlConfiguration = new YamlConfiguration();

        try {
            yamlConfiguration.load(file);
        } catch (IOException |org.bukkit.configuration.InvalidConfigurationException e) {
            e.printStackTrace();
        }

        for(String test : yamlConfiguration.getConfigurationSection("Messages").getKeys(false)) {
            messages.add(yamlConfiguration.getStringList("Messages." + test));
        }
    }

    @Override
    public void run() {
        List<String> message = getNextMessage();
        this.plugin.getServer().getOnlinePlayers().forEach(player -> {
            message.forEach(line -> player.sendMessage(CC.translate(line)));
        });
    }
}
