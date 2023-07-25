package net.crankedpvp.grindingsword.struct;


import com.google.common.collect.ImmutableList;
import com.google.common.collect.Maps;
import net.crankedpvp.grindingsword.GrindingSwordPlugin;
import net.crankedpvp.grindingsword.enchants.Inquisitive;
import net.crankedpvp.grindingsword.enchants.KeyGrind;
import net.crankedpvp.grindingsword.enchants.ShardGrind;
import org.apache.commons.lang.Validate;
import org.bukkit.event.Listener;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

public class EnchantRegister {

    private final GrindingSwordPlugin plugin;

    public EnchantRegister(GrindingSwordPlugin plugin) {
        this.plugin = plugin;
    }

    private final Map<String, Enchant> enchants = Maps.newConcurrentMap();

    public void initialize() {
        registerAll(new Enchant[] {
                new ShardGrind(), new KeyGrind(), new Inquisitive()
        });
    }

    public void registerAll(Enchant[] enchants) {
        for (Enchant enchant : enchants) {
            register(enchant);
        }
    }

    public void register(Enchant enchant) {
        try {
            this.enchants.put(enchant.getId().toLowerCase(), enchant);
            Listener.class.isAssignableFrom(enchant.getClass());
            plugin.getServer().getPluginManager().registerEvents(enchant, plugin);
        } catch (Exception var3) {
            System.err.println("&8(&c!&8) Failed to register enchant, " + enchant.getId());
        }
    }

    public boolean isEnchant(String name) {
        return (getEnchant(name) != null);
    }

    public Enchant getEnchant(String name) {
        Validate.notNull(name);
        Validate.notEmpty(name);
        return this.enchants.get(name.toLowerCase());
    }

    public Collection<Enchant> getEnchants() {
        return Collections.unmodifiableCollection(this.enchants.values());
    }
    public Enchant select(Collection<Enchant> enchantCollection) {
        return (enchantCollection.size() > 0) ? ImmutableList.copyOf(enchantCollection).get(ThreadLocalRandom.current().nextInt(enchantCollection.size())) : null;
    }
}
