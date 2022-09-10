package net.crankedpvp.chattitles.struct;

import com.google.common.collect.Maps;
import lombok.Getter;
import lombok.SneakyThrows;
import net.crankedpvp.chattitles.ChatTitlesPlugin;
import net.crankedpvp.chattitles.data.Title;
import org.apache.commons.lang.Validate;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.Map;

public class TitleRegister {

    private final ChatTitlesPlugin plugin;

    @Getter
    private final Map<String, Title> titles;

    public TitleRegister(ChatTitlesPlugin plugin) {
        this.plugin = plugin;
        this.titles = Maps.newConcurrentMap();
    }

    @SneakyThrows
    public void loadTitles() {
        File file = new File(this.plugin.getDataFolder(), "titles.yml");
        checkExists(file);
        YamlConfiguration yamlConfiguration = new YamlConfiguration();
        try {
            yamlConfiguration.load(file);
        } catch (IOException |org.bukkit.configuration.InvalidConfigurationException e) {
            e.printStackTrace();
        }
        if(!yamlConfiguration.contains("Titles"))
            yamlConfiguration.createSection("Titles");

        yamlConfiguration.getConfigurationSection("Titles").getKeys(false).forEach(title -> register(new Title(title, yamlConfiguration.getString("Titles."+title))));
    }

    @SneakyThrows
    public void loadHiddenTitles() {
        File file = new File(this.plugin.getDataFolder(), "hidden-titles.yml");
        checkExists(file);
        YamlConfiguration yamlConfiguration = new YamlConfiguration();
        try {
            yamlConfiguration.load(file);
        } catch (IOException |org.bukkit.configuration.InvalidConfigurationException e) {
            e.printStackTrace();
        }
        if(!yamlConfiguration.contains("Titles"))
            yamlConfiguration.createSection("Titles");

        yamlConfiguration.getConfigurationSection("Titles").getKeys(false).forEach(title -> registerHidden(new Title(title, yamlConfiguration.getString("Titles."+title))));
    }

    @SneakyThrows
    public void saveTitles() {
        File file = new File(this.plugin.getDataFolder(), "titles.yml");
        checkExists(file);
        YamlConfiguration yamlConfiguration = new YamlConfiguration();
        try {
            yamlConfiguration.load(file);
        } catch (IOException |org.bukkit.configuration.InvalidConfigurationException e) {
            e.printStackTrace();
        }
        this.titles.forEach((id, title) -> {
            if(!id.contains("hidden"))
                yamlConfiguration.set("Titles."+id, title.getFancyName());
        });
        yamlConfiguration.save(file);
    }

    @SneakyThrows
    public void saveHiddenTitles() {
        File file = new File(this.plugin.getDataFolder(), "hidden-titles.yml");
        checkExists(file);
        YamlConfiguration yamlConfiguration = new YamlConfiguration();
        try {
            yamlConfiguration.load(file);
        } catch (IOException |org.bukkit.configuration.InvalidConfigurationException e) {
            e.printStackTrace();
        }
        this.titles.forEach((id, title) ->  {
            if(id.contains("hidden"))
                yamlConfiguration.set(("Titles."+id).replace("-hidden", ""), title.getFancyName());
        });
        yamlConfiguration.save(file);
    }

    private void checkExists(File file) {
        if(file.exists()) return;
        boolean ignored = file.getParentFile().mkdirs();
        try {
            boolean ignore = file.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void register(Title title) {
        try {
            this.titles.put(title.getId(), title);
            this.plugin.getLogger().info("Successfully registered title: " + title.getId());
        } catch (Exception var3) {
            System.err.println("&8(&c!&8) Failed to register title, " + title.getId());
        }
    }

    public void registerHidden(Title title) {
        try {
            this.titles.put(title.getId() + "-hidden", title);
            this.plugin.getLogger().info("Successfully registered hidden title: " + title.getId());
        } catch (Exception var3) {
            System.err.println("&8(&c!&8) Failed to register hidden title, " + title.getId());
        }
    }

    public boolean isTitle(String name) {
        return (getTitle(name) != null);
    }

    public Title getTitle(String name) {
        Validate.notNull(name);
        Validate.notEmpty(name);
        return this.titles.get(name);
    }

}
