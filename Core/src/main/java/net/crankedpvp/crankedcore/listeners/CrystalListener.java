package net.crankedpvp.crankedcore.listeners;

import de.tr7zw.nbtapi.NBTItem;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class CrystalListener implements Listener {

    public boolean isCrystal(ItemStack itemStack) {
        if (itemStack.getType() != Material.PRISMARINE_CRYSTALS) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        if (!nbtItem.hasNBTData()) return false;
        return nbtItem.getString("extinctCustomItem").equals("enchantShard");
    }

    public Enchantment getCrystalEnchant(ItemStack crystal) {
        if (!isCrystal(crystal)) return null;
        NBTItem nbtItem = new NBTItem(crystal);
        return Enchantment.getByName(nbtItem.getString("shardEnchant"));
    }

    public int getCrystalEnchantLevel(ItemStack crystal) {
        if (!isCrystal(crystal)) return -1;
        NBTItem nbtItem = new NBTItem(crystal);
        return nbtItem.getInteger("shardLevel");
    }

    public ItemStack applyCrystalEnchant(ItemStack crystal, ItemStack itemStack) {
        if (!isCrystal(crystal)) return null;
        Enchantment enchantment = getCrystalEnchant(crystal);
        int enchantmentLevel = getCrystalEnchantLevel(crystal);
        if (enchantment == null || enchantmentLevel == -1) return null;
        if (!enchantment.canEnchantItem(itemStack)) return null;
        itemStack.addUnsafeEnchantment(enchantment, enchantmentLevel);
        return itemStack;
    }

    @SuppressWarnings("Deprecated")
    @EventHandler
    public void onShardApply(InventoryClickEvent e) {
        if (e.getCurrentItem() == null || e.getCurrentItem().getType() == Material.AIR) return;
        if (!isCrystal(e.getCursor())) return;
        ItemStack crystal = e.getCursor();
        ItemStack itemStack = e.getCurrentItem();
        int crystalAmount = crystal.getAmount();
        if (itemStack.getAmount() > 1) return;
        ItemStack enchantedItemStack = applyCrystalEnchant(crystal, itemStack);
        if (enchantedItemStack == null) return;
        e.setCancelled(true);
        e.setCurrentItem(enchantedItemStack);
        if (crystalAmount > 1) {
             crystal.setAmount(crystalAmount - 1);
             e.setCursor(crystal);
             return;
        }
        e.setCursor(null);
    }
}
