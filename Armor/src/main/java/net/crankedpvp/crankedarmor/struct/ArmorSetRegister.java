package net.crankedpvp.crankedarmor.struct;

import lombok.Getter;
import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.armorsets.current.*;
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

        this.registerAll(
                new GoblinArmorSet(),

                new PhantomArmorSet(),
                new YetiArmorSet(),
                new YijkiArmorSet(),

                new DragonArmorSet(),

                new KothArmorSet(),

                new AssassinArmorSet(),
                new NightmareArmorSet(),

                new WraithArmorSet(),

                new DracoArmorSet(),
                new ReaperArmorSet()
        );

        /*
        this.registerAll(
                new CosmicPhantomSet(), new CosmicDragonSet(), new CosmicYetiSet(), new CosmicYijkiSet(), new CosmicTravelerSet(), new CosmicKothSet()
        );

         */

        /*
        this.registerAll(
                new KothArmorSet(), new GoblinArmorSet(), new DragonArmorSet(), new PhantomArmorSet(), new YijkiArmorSet(), new YetiArmorSet(), new AssassinArmorSet(), new NightmareArmorSet(), new WraithArmorSet(), new DracoArmorSet(), new ReaperArmorSet()
        );

         */
        //this.registerAll(new BardArmorSet());
        //this.register(new MageArmorSet());




        //cadia sets
        //this.registerAll(new DiabloArmorSet(), new FortuneArmorSet(), new InfernoArmorSet(), new CadiaKothArmorSet(), new LeviathanArmorSet(), new MarksmanArmorSet(), new OrcArmorSet(),
                //new PirateArmorSet(), new RavagerArmorSet(), new RoverArmorSet(), new WraithArmorSet());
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
        if (this.sets.get(name.toLowerCase()) == null) {
            return this.sets.get("phantom");
        }
        return this.sets.get(name.toLowerCase());
    }

    public ArmorSet getArmorSetFromName(String name) {
        name = this.getArmorIDFromName(name);
        if (this.sets.get(name.toLowerCase()) == null) {
            return this.sets.get("phantom");
        }
        return this.sets.get(name.toLowerCase());
    }

    public String getArmorIDFromName(String name) {
        return name.replace(" ", "").toLowerCase(Locale.ROOT);
    }

    public Collection<ArmorSet> getArmorSets() {
        return Collections.unmodifiableCollection(this.sets.values());
    }
}
