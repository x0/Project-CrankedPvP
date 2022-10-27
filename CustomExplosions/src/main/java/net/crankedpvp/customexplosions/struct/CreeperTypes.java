package net.crankedpvp.customexplosions.struct;

import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public enum CreeperTypes {
    HUGE(ChatColor.AQUA.toString() + ChatColor.BOLD + "Gigantic Creeper", ChatColor.GRAY.toString() + ChatColor.ITALIC + "Explodes in a much larger radius."),
    RAID(ChatColor.RED.toString() + ChatColor.BOLD + "Raid Creeper", ChatColor.GRAY.toString() + ChatColor.ITALIC + "100% chance of spawner drops."),
    LUCKY(ChatColor.YELLOW.toString() + ChatColor.BOLD + "Lucky Creeper", ChatColor.GRAY.toString() + ChatColor.ITALIC + "Increases chances of spawner drops.");
    final String display;
    final String[] lore;

    CreeperTypes(String name, String... lore) {
        this.display = name;
        this.lore = lore;
    }

    public String getItemName() {
        return this.display.replace(ChatColor.BOLD.toString(), "");
    }

    public String getMobName() {
        return this.display;
    }

    public ItemStack getCCItem() {
        return new ItemBuilder(Material.MONSTER_EGG, 1, (short)50).setLore(lore).setName(display).colorize().build();
    }

}

