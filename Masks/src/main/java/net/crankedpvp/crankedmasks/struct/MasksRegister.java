package net.crankedpvp.crankedmasks.struct;

import lombok.Getter;
import net.crankedpvp.crankedmasks.CrankedMasks;
import net.crankedpvp.crankedmasks.masks.*;
import org.bukkit.Bukkit;

import javax.annotation.Nullable;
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
            //new SantaMask(),
                new GhostMask(),
                new PartyMask(),
                new ReindeerMask(),
                new TinkerMask(),
                new VampireMask(),
                new ZeusMask(),
                new MonopolyMask(),
                new BossMask(),
                new LeviathanMask(),
                new DreamMask(),
                new WitchMask(),
                new AntiSilenceMask(),
                //new UnderworldMask(),
                new PurgeMask()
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
            Bukkit.getLogger().warning("Failed to register mask " + mask.getID());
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

    @Nullable
    public Mask getMaskFromID(String id) {
        if (!this.masks.containsKey(id)) return null;
        return this.masks.get(id.toLowerCase());
    }

    public String getMaskIDFromName(String name) {
        return name.replace(" ", "").toLowerCase(Locale.ROOT);
    }

    public Collection<Mask> getMasks() {
        return Collections.unmodifiableCollection(this.masks.values());
    }
}
