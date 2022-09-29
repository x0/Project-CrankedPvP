package net.crankedpvp.underworld.struct.levels;

import org.bukkit.inventory.ItemStack;

import java.util.*;

public class UnderworldLevelRewards {

    private Map<String, String> commandsOnClaim;
    private List<ItemStack> itemsOnClaim;

    public UnderworldLevelRewards() {
        this.commandsOnClaim = new HashMap<>();
        this.itemsOnClaim = new ArrayList<>();
    }

    public void addCommandOnClaim(String command, String displayName) {
        this.commandsOnClaim.put(command, displayName);
    }

    public void addItemOnClaim(ItemStack itemStack) {
        this.itemsOnClaim.add(itemStack);
    }

    public Set<String> getCommandsOnClaim() {
        return this.commandsOnClaim.keySet();
    }

    public Collection<String> getCommandsNamesOnClaim() {
        return this.commandsOnClaim.values();
    }

    public List<ItemStack> getItemsOnClaim() {
        return Collections.unmodifiableList(this.itemsOnClaim);
    }
}
