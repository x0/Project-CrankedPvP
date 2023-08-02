package net.crankedpvp.crankedarmor.mage;


import lombok.Getter;
import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.mage.effects.*;
import org.bukkit.Bukkit;

import java.util.*;

public class MageEffectRegister {

    @Getter
    private static MageEffectRegister instance;
    private final Map<String, MageEffect> mageEffects;


    public MageEffectRegister() {
        instance = this;
        this.mageEffects = new HashMap<>();
    }

    public void initialize() {
        this.registerAll(new Coal(), new GoldenNugget(), new InkSack(), new RottenFlesh(), new Seeds(), new SpiderEye());
    }

    public void registerAll(MageEffect... bardEffects) {
        for (MageEffect bardEffect : bardEffects) {
            this.register(bardEffect);
        }
    }

    public void register(MageEffect bardEffect) {
        try {
            this.mageEffects.put(bardEffect.getName().toUpperCase(Locale.ROOT), bardEffect);
            CrankedArmor.getInstance().getServer().getPluginManager().registerEvents(bardEffect, CrankedArmor.getInstance());
        } catch (Exception e) {
            Bukkit.getLogger().warning("Failed to register mage effect " + bardEffect.getName());
            System.out.println(e.getMessage());
        }
    }

    public void unregisterAll() {
        this.mageEffects.clear();
    }

    public void unregister(MageEffect bardEffect) {
        this.mageEffects.remove(bardEffect.getName());
    }

    public void reload() {
        this.unregisterAll();
        this.initialize();
    }

    public boolean isMageEffect(String name) {
        return (this.getBardEffectFromID(name) != null);
    }

    public MageEffect getBardEffectFromID(String name) {
        return this.mageEffects.get(name.toUpperCase(Locale.ROOT));
    }

    public MageEffect getMageEffectFromName(String name) {
        name = this.getBardEffectIDFromName(name);
        if (this.mageEffects.get(name) == null) {
            return this.mageEffects.get("SUGAR");
        }
        return this.mageEffects.get(name.toUpperCase(Locale.ROOT));
    }

    public String getBardEffectIDFromName(String name) {
        return name.replace(" ", "").toUpperCase(Locale.ROOT);
    }

    public Collection<MageEffect> getMageEffects() {
        return Collections.unmodifiableCollection(this.mageEffects.values());
    }
}
