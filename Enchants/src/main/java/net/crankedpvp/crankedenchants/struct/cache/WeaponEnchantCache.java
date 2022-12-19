package net.crankedpvp.crankedenchants.struct.cache;

import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedenchants.struct.NbtTags;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedutils.utils.cache.Cache;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class WeaponEnchantCache extends Cache {

    @Getter @Setter
    private int swordSlot;
    private long time;
    private final Map<String, Integer> playerEnchantments;

    public WeaponEnchantCache() {
        super(NbtTags.WEAPON_ENCHANTMENT_CACHE_ID);
        this.playerEnchantments = new HashMap<>();
        this.swordSlot = -1;
        this.time = 0;
    }

    public void invalidateCache() {
        this.clearEnchantments();
        this.swordSlot = -1;
    }

    public void updateTime() {
        this.time = System.currentTimeMillis();
    }

    public boolean shouldRefreshCash() {
        return this.time + 10000 < System.currentTimeMillis();
    }

    public boolean hasEnchantment(Enchantment enchantment) {
        return this.playerEnchantments.containsKey(enchantment.getID());
    }

    public boolean hasEnchantment(String enchantmentID) {
        return this.playerEnchantments.containsKey(enchantmentID);
    }

    public Integer getEnchantLevel(Enchantment enchantment) {
        return this.playerEnchantments.get(enchantment.getID());
    }

    public Integer getEnchantLevel(String enchantmentID) {
        return this.playerEnchantments.get(enchantmentID);
    }

    public void removeEnchantment(Enchantment enchantment) {
        this.playerEnchantments.remove(enchantment.getID());
    }

    public void addEnchantment(Enchantment enchantment, int level) {
        this.playerEnchantments.put(enchantment.getID(), level);
    }

    public void addEnchantment(String enchantmentID, int level) {
        this.playerEnchantments.put(enchantmentID, level);
    }

    public void clearEnchantments() {
        this.playerEnchantments.clear();
    }

    public boolean hasEnchants() {
        return !this.playerEnchantments.isEmpty();
    }

    public Set<Enchantment> getEnchants() {
        return this.playerEnchantments.keySet().stream()
                .map(enchantID -> EnchantRegister.getInstance().getEnchantmentFromID(enchantID))
                .collect(Collectors.toSet());
    }

    public Map<String, Integer> getEnchantsAndLevels() {
        return this.playerEnchantments;
    }

    public Set<String> getEnchantIDs() {
        return this.playerEnchantments.keySet();
    }
}
