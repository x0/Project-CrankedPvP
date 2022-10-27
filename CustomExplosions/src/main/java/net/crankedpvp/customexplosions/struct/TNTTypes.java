package net.crankedpvp.customexplosions.struct;

import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public enum TNTTypes {
    HUGE(ChatColor.AQUA + "Gigantic TNT", new String[]{ChatColor.AQUA.toString() + ChatColor.ITALIC + "Explodes in a much larger radius.", "", ChatColor.GRAY + "Spawns 2 extra explosions at", ChatColor.GRAY + "y+3 and y-3 of TNT, and another", ChatColor.GRAY + "2 explosions at either x+3, z+3 or", ChatColor.GRAY + "x-3 and z-3."}),
    LETHAL(ChatColor.DARK_RED + "Lethal TNT", new String[]{ChatColor.DARK_RED.toString() + ChatColor.ITALIC + "A more dense, dangerous explosion.", "", ChatColor.GRAY + "Creates 4x extra TNT explosions at", ChatColor.GRAY + "same location as the original."}),
    LUCKY(ChatColor.YELLOW + "Lucky TNT", new String[]{ChatColor.YELLOW.toString() + ChatColor.ITALIC + "Increases chances of spawner drops.", "", ChatColor.GRAY + "200% the normal chance of a", ChatColor.GRAY + "spawner dropping from explosion."}),
    MIMIC(ChatColor.GREEN + "Mimic TNT", new String[]{ChatColor.GREEN.toString() + ChatColor.ITALIC + "Repeats the same explosion many times.", "", ChatColor.GRAY + "Spawns a TNT explosion at", ChatColor.GRAY + "same location every 5s", ChatColor.GRAY + "for 15s total, or 3 explosions."});

    final String display;
    final String[] lore;

    TNTTypes(String name, String[] lore) {
        this.display = name;
        this.lore = lore;
    }

    public String getItemName() {
        return this.display;
    }

    public ItemStack getTNTItem() {
        return new ItemBuilder(Material.TNT, display, lore).colorize().build();
    }

}

