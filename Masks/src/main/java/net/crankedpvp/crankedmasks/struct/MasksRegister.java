package net.crankedpvp.crankedmasks.struct;

import lombok.Getter;
import net.crankedpvp.crankedmasks.CrankedMasks;
import net.crankedpvp.crankedmasks.masks.*;
import org.apache.commons.lang.Validate;
import org.bukkit.Bukkit;

import java.util.*;

public class MasksRegister {
    
    @Getter
    private static MasksRegister instance;
    private final Map<String, Mask> masks;


    public MasksRegister() {
        instance = this;
        this.masks = new HashMap<>();
    }

    public void initialize() {
        this.registerAll(
            new SantaMask(),
                new GhostMask(),
                new PartyMask(),
                new ReindeerMask(),
                new TinkerMask(),
                new VampireMask(),
                new ZeusMask()
        );
    }

    public void registerAll(Mask... Masks) {
        for (Mask set : Masks) {
            this.register(set);
        }
    }

    public void register(Mask mask) {
        try {
            this.masks.put(mask.getID(), mask);
            CrankedMasks.getInstance().getServer().getPluginManager().registerEvents(mask, CrankedMasks.getInstance());
        } catch (Exception e) {
            Bukkit.getLogger().warning("Failed to register armor set " + mask.getID());
            System.out.println(e.getMessage());
        }
    }

    public void unregisterAll() {
        this.masks.clear();
    }

    public void unregister(Mask mask) {
        this.masks.remove(mask.getID());
    }

    public void reload() {
        this.unregisterAll();
        this.initialize();
    }

    public boolean isMask(String name) {
        return (this.getMaskFromID(name) != null);
    }

    public Mask getMaskFromID(String id) {
        Validate.notNull(id);
        Validate.notEmpty(id);
        return this.masks.get(id.toLowerCase());
    }

    public Mask getMaskFromName(String name) {
        Validate.notNull(name);
        Validate.notEmpty(name);
        name = this.getMaskIDFromName(name);
        return this.masks.get(name.toLowerCase());
    }

    public String getMaskIDFromName(String name) {
        return name.replace(" ", "").toLowerCase(Locale.ROOT);
    }

    public Collection<Mask> getMasks() {
        return Collections.unmodifiableCollection(this.masks.values());
    }
}
