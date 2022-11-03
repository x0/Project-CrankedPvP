package net.crankedpvp.underworld.struct.player;

import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;

import java.util.Collection;
import java.util.HashMap;

public class EnchantsAndLevels {

    @Getter
    @Setter
    private HashMap<Enchantment, Integer> enchantsAndLevelsMap;

    public EnchantsAndLevels() {
        this.enchantsAndLevelsMap = new HashMap<>();
    }

    public Collection<Enchantment> getEnchants() {
        return this.enchantsAndLevelsMap.keySet();
    }

    public boolean hasEnchantment(Enchantment enchantment) {
        return this.enchantsAndLevelsMap.containsKey(enchantment);
    }

    public void addOrUpdateEnchantment(Enchantment enchantment, int level) {
        this.enchantsAndLevelsMap.put(enchantment, level);
    }

    public int getEnchantmentLevel(Enchantment enchantment) {
        return this.enchantsAndLevelsMap.get(enchantment);
    }
}
