package net.crankedpvp.revive.managers;

import lombok.Getter;
import net.crankedpvp.revive.CrankedRevivePlugin;

import java.util.ArrayList;
import java.util.List;

public class AdminLogManager {

    @Getter
    private final List<String> logs;
    private final CrankedRevivePlugin plugin;

    public AdminLogManager(CrankedRevivePlugin plugin) {
        this.plugin = plugin;
        this.logs = new ArrayList<>();
    }

    public void addLog(String string) {
        this.logs.add(string);
    }

    public void save() {
        this.plugin.getConfig().set("logs", this.logs);
        this.plugin.saveConfig();
    }

    public void load() {
        if(!this.plugin.getConfig().contains("logs")) return;
        this.plugin.getConfig().getStringList("logs").forEach(this::addLog);
    }

    public void clear() {
        this.logs.clear();
        this.plugin.getConfig().set("logs", null);
    }
}
