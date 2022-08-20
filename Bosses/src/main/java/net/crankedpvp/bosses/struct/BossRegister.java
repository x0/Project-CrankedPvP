package net.crankedpvp.bosses.struct;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.crankedpvp.bosses.BossPlugin;
import net.crankedpvp.bosses.bosses.TierOneDemon;
import org.apache.commons.lang.Validate;
import org.bukkit.Bukkit;
import org.bukkit.event.HandlerList;

import java.util.HashMap;
import java.util.Map;

@Getter
@AllArgsConstructor
public class BossRegister {

    @Getter
    private static BossRegister instance;
    private final BossPlugin plugin;
    private final Map<String, Boss> bosses;


    public BossRegister(BossPlugin plugin) {
        instance = this;
        this.plugin = plugin;
        this.bosses = new HashMap<>();
    }

    public void initialize() {
        registerAll(
                new TierOneDemon()
        );
    }

    private void registerAll(Boss... bosss) {
        for (Boss boss : bosss) {
            register(boss);
        }
    }

    private void register(Boss boss) {
        try {
            this.bosses.put(boss.getID(), boss);
            this.plugin.getServer().getPluginManager().registerEvents(boss, plugin);
        } catch (Exception e) {
            Bukkit.getLogger().warning("Failed to register boss " + boss.getName());
            System.out.println(e.getMessage());
        }
    }

    public void unregisterAll() {
        this.bosses.forEach(((enchantName, boss) -> HandlerList.unregisterAll(boss)));
        this.bosses.clear();
    }

    private void unregister(Boss boss) {
        HandlerList.unregisterAll(boss);
        this.bosses.remove(boss.getName());
    }

    public void reload() {
        this.unregisterAll();
        this.initialize();
    }

    public boolean isBoss(String name) {
        return (getBossFromID(name) != null);
    }

    public Boss getBossFromID(String name) {
        Validate.notNull(name);
        Validate.notEmpty(name);
        return this.bosses.get(name.toLowerCase());
    }
}
