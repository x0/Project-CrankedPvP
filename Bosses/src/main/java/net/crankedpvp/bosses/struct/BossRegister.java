package net.crankedpvp.bosses.struct;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.crankedpvp.bosses.BossPlugin;
import net.crankedpvp.bosses.bosses.*;
import org.apache.commons.lang.Validate;
import org.bukkit.Bukkit;
import org.bukkit.event.HandlerList;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@Getter
@AllArgsConstructor
public class BossRegister {

    @Getter
    private static BossRegister instance;
    private final BossPlugin plugin;
    private final Map<String, Boss> registeredBosses;

    public BossRegister(BossPlugin plugin) {
        instance = this;
        this.plugin = plugin;
        this.registeredBosses = new HashMap<>();
    }

    public void initialize() {
        registerAll(
                new KingSlime(),
                new BroodMother(),
                new Gauntlet(),
                //new PlagueBloater(),
                new TreasureGoblin(),
                new CrankedGuardian(),
                new Cranker(),
                new Warlord(),
                new CrazedWerewolf(),
                new FireLord(),
                new Slimicle(),
                new Cerberus()
        );
    }

    public void registerAll(Boss... bosses) {
        for (Boss boss : bosses) {
            register(boss);
        }
    }

    public void register(Boss boss) {
        try {
            this.registeredBosses.put(boss.getID(), boss);
            this.plugin.getServer().getPluginManager().registerEvents(boss, plugin);
        } catch (Exception e) {
            Bukkit.getLogger().warning("Failed to register boss " + boss.getName());
            System.out.println(e.getMessage());
        }
    }

    public void unregisterAll() {
        this.registeredBosses.forEach(((enchantName, boss) -> HandlerList.unregisterAll(boss)));
        this.registeredBosses.clear();
    }

    private void unregister(Boss boss) {
        HandlerList.unregisterAll(boss);
        this.registeredBosses.remove(boss.getName());
    }

    public void reload() {
        this.unregisterAll();
        this.initialize();
    }

    public Collection<Boss> getBosses() {
        return Collections.unmodifiableCollection(this.registeredBosses.values());
    }

    public boolean isBoss(String name) {
        return (getBossFromID(name) != null);
    }

    public Boss getBossFromID(String name) {
        Validate.notNull(name);
        Validate.notEmpty(name);
        return this.registeredBosses.get(name.toLowerCase());
    }
}
