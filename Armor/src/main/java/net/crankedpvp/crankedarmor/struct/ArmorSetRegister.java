package net.crankedpvp.crankedarmor.struct;

import net.crankedpvp.crankedarmor.CrankedArmor;
import lombok.Getter;
import net.crankedpvp.crankedarmor.armorsets.*;
import net.crankedpvp.crankedarmor.armorsets.KothArmorSet;
import net.crankedpvp.crankedarmor.armorsets.old.*;
import org.apache.commons.lang.Validate;
import org.bukkit.Bukkit;

import java.util.*;

public class ArmorSetRegister {

    @Getter
    private static ArmorSetRegister instance;
    private final Map<String, ArmorSet> sets;


    public ArmorSetRegister() {
        instance = this;
        this.sets = new HashMap<>();
    }

    public void initialize() {
        /*
        this.registerAll(
                new KothArmorSet(), new AgaresArmorSet(), new DracoArmorSet(), new GoblinArmorSet(), new KothArmorSet(), new LucidArmorSet(), new NightmareArmorSet(), new ReaperArmorSet(), new SacredArmorSet(), new SpectreArmorSet(), new SpiritArmorSet()
        );
        this.register(new AssassinArmorSet());
        this.register(new GamblerArmorSet());
        this.register(new JuggernautArmorSet());
        this.register(new LuciferArmorSet());

         */

        this.registerAll(new DiabloArmorSet(), new FortuneArmorSet(), new InfernoArmorSet(), new KothArmorSet(), new LeviathanArmorSet(), new MarksmanArmorSet(), new OrcArmorSet(),
                new PirateArmorSet(), new RavagerArmorSet(), new RoverArmorSet(), new WraithArmorSet());
    }

    public void registerAll(ArmorSet... armorSets) {
        for (ArmorSet set : armorSets) {
            this.register(set);
        }
    }

    public void register(ArmorSet set) {
        try {
            this.sets.put(set.getID(), set);
            CrankedArmor.getInstance().getServer().getPluginManager().registerEvents(set, CrankedArmor.getInstance());
        } catch (Exception e) {
            Bukkit.getLogger().warning("Failed to register armor set " + set.getID());
            System.out.println(e.getMessage());
        }
    }

    public void unregisterAll() {
        this.sets.clear();
    }

    public void unregister(ArmorSet set) {
        this.sets.remove(set.getID());
    }

    public void reload() {
        this.unregisterAll();
        this.initialize();
    }

    public boolean isArmorSet(String name) {
        return (this.getArmorSetFromID(name) != null);
    }

    public ArmorSet getArmorSetFromID(String name) {
        Validate.notNull(name);
        Validate.notEmpty(name);
        return this.sets.get(name.toLowerCase());
    }

    public ArmorSet getArmorSetFromName(String name) {
        Validate.notNull(name);
        Validate.notEmpty(name);
        name = this.getArmorIDFromName(name);
        return this.sets.get(name.toLowerCase());
    }

    public String getArmorIDFromName(String name) {
        return name.replace(" ", "").toLowerCase(Locale.ROOT);
    }

    public Collection<ArmorSet> getArmorSets() {
        return Collections.unmodifiableCollection(this.sets.values());
    }
}
