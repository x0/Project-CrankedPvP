package net.crankedpvp.customexplosions.struct;

import lombok.Getter;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public enum CreeperTypes {
    HUGE(ChatColor.AQUA.toString() + ChatColor.BOLD.toString() + "Gigantic Creeper", ChatColor.GRAY.toString() + ChatColor.ITALIC.toString() + "Explodes in a much larger radius."),
    RAID(ChatColor.RED.toString() + ChatColor.BOLD.toString() + "Raid Creeper", ChatColor.GRAY.toString() + ChatColor.ITALIC.toString() + "100% chance of spawner drops."),
    LUCKY(ChatColor.YELLOW.toString() + ChatColor.BOLD.toString() + "Lucky Creeper", ChatColor.GRAY.toString() + ChatColor.ITALIC.toString() + "Increases chances of spawner drops.");
    String display;
    String[] lore;

    private CreeperTypes(String name, String ... lore) {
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

