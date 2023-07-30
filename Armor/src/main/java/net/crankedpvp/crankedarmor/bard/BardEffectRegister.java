package net.crankedpvp.crankedarmor.bard;

import lombok.Getter;
import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.bard.effects.*;
import org.bukkit.Bukkit;

import java.util.*;

public class BardEffectRegister {

    @Getter
    private static BardEffectRegister instance;
    private final Map<String, BardEffect> bardEffects;


    public BardEffectRegister() {
        instance = this;
        this.bardEffects = new HashMap<>();
    }

    public void initialize() {

        this.registerAll(new Sugar(), new Feather(), new BlazePowder(), new GhastTear(), new IronIngot());


    }

    public void registerAll(BardEffect... bardEffects) {
        for (BardEffect bardEffect : bardEffects) {
            this.register(bardEffect);
        }
    }

    public void register(BardEffect bardEffect) {
        try {
            this.bardEffects.put(bardEffect.getName().toUpperCase(Locale.ROOT), bardEffect);
            CrankedArmor.getInstance().getServer().getPluginManager().registerEvents(bardEffect, CrankedArmor.getInstance());
        } catch (Exception e) {
            Bukkit.getLogger().warning("Failed to register bard effect " + bardEffect.getName());
            System.out.println(e.getMessage());
        }
    }

    public void unregisterAll() {
        this.bardEffects.clear();
    }

    public void unregister(BardEffect bardEffect) {
        this.bardEffects.remove(bardEffect.getName());
    }

    public void reload() {
        this.unregisterAll();
        this.initialize();
    }

    public boolean isBardEffect(String name) {
        return (this.getBardEffectFromID(name) != null);
    }

    public BardEffect getBardEffectFromID(String name) {
        return this.bardEffects.get(name.toUpperCase(Locale.ROOT));
    }

    public BardEffect getBardEffectFromName(String name) {
        name = this.getBardEffectIDFromName(name);
        if (this.bardEffects.get(name) == null) {
            return this.bardEffects.get("SUGAR");
        }
        return this.bardEffects.get(name.toUpperCase(Locale.ROOT));
    }

    public String getBardEffectIDFromName(String name) {
        return name.replace(" ", "").toUpperCase(Locale.ROOT);
    }

    public Collection<BardEffect> getBardEffects() {
        return Collections.unmodifiableCollection(this.bardEffects.values());
    }
}
