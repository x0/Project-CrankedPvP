package net.crankedpvp.crankedenchants.enchantments.unique;

import net.crankedpvp.crankedenchants.struct.enchantstruct.BlockBreakEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import org.bukkit.Material;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemStack;

public class Telepathy extends BlockBreakEventEnchant {

    public Telepathy() {
        super("Telepathy", EnchantTier.UNIQUE, 4, EnchantType.TOOL, "Automatically places blocks broken by tools in your inventory.");
    }

    @Override
    public void runBlockBreakEvent(BlockBreakEvent event, EnchantedItemBuilder enchantedItemBuilder) {
        event.setCancelled(true);
        for (ItemStack drop : event.getBlock().getDrops()) {
            event.getPlayer().getInventory().addItem(drop);
        }
        event.getBlock().setType(Material.AIR);
    }
}
