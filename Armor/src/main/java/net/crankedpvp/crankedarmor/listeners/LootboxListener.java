package net.crankedpvp.crankedarmor.listeners;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.ArmorSetRegister;
import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.GodsetUtils;
import net.crankedpvp.crankedutils.utils.InventoryUtils;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

import java.util.concurrent.ThreadLocalRandom;

public class LootboxListener implements Listener {

    private final CrankedArmor plugin;
    public LootboxListener(CrankedArmor plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void armorLootboxInteract(PlayerInteractEvent event) {
        if(event.getItem() == null || event.getItem().getType() == Material.AIR) return;
        if(event.getAction() != Action.RIGHT_CLICK_BLOCK && event.getAction() != Action.RIGHT_CLICK_AIR) return;
        if(event.getPlayer() == null) return;

        Player player = event.getPlayer();
        ItemStack itemStack = event.getItem();
        NBTItem nbtItem = new NBTItem(itemStack);

        if(nbtItem.hasNBTData() &&
                nbtItem.hasKey("crankedCustomItem") &&
                (nbtItem.getString("crankedCustomItem").equals("armorSetLootbox") || nbtItem.getString("crankedCustomItem").equals("armorSetBundle")) &&
                (nbtItem.hasKey("armorSetLootboxType") || nbtItem.hasKey("armorSetBundleType"))) {

            int slotsNeeded = nbtItem.getString("crankedCustomItem").equals("armorSetBundle") ? 4 : 1;
            if(!InventoryUtils.hasAvaliableSlot(event.getPlayer(), slotsNeeded)) {
                event.getPlayer().sendMessage(CC.translate("&cYour inventory does not have enough open slots to open this"));
                event.getPlayer().playSound(event.getPlayer().getLocation(), Sound.LAVA_POP, 1.0F, 1.0F);
                return;
            }

            event.setCancelled(true);
            int amount = itemStack.getAmount();
            if (amount <= 1) {
                event.getPlayer().setItemInHand(null);
            } else {
                itemStack.setAmount(amount - 1);
                event.getPlayer().setItemInHand(itemStack);
            }


            if(nbtItem.getString("crankedCustomItem").equals("armorSetLootbox")) {
                String armorSetType = nbtItem.getString("armorSetLootboxType");
                ArmorSet armorSet = ArmorSetRegister.getInstance().getArmorSetFromID(armorSetType);
                ItemStack randomPiece = armorSet.applyData(armorSet.getArmorSet().get(ThreadLocalRandom.current().nextInt(4)));
                randomPiece = nbtItem.getBoolean("enchanted") ? nbtItem.getBoolean("random") ? applyRandomEnchants(randomPiece) : applyEnchants(randomPiece) : randomPiece;
                player.getInventory().addItem(randomPiece);
                player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
            } else if(nbtItem.getString("crankedCustomItem").equals("armorSetBundle")) {
                String armorSetType = nbtItem.getString("armorSetBundleType");
                ArmorSet armorSet = ArmorSetRegister.getInstance().getArmorSetFromID(armorSetType);
                for(ItemStack armorPiece : armorSet.getSetItemsWithData()) {
                    armorPiece = nbtItem.getBoolean("enchanted") ? nbtItem.getBoolean("random") ? applyRandomEnchants(armorPiece) : applyEnchants(armorPiece) : armorPiece;
                    player.getInventory().addItem(armorPiece);
                }
                player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
            }

        }
    }

    private ItemStack applyEnchants(ItemStack itemStack) {
        EnchantRegister enchantRegister = CrankedEnchants.getInstance().getEnchantRegister();
        EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(itemStack);
        enchantedItemBuilder.setSlots(10);
        enchantedItemBuilder.updateSlotsLore(10);
        for(String enchantName : GodsetUtils.enchantments.get(itemStack.getType().name().split("_")[1].toLowerCase())) {
            Enchantment enchantment = enchantRegister.getEnchantmentFromID(enchantName);
            int level = enchantment.getMax();
            enchantedItemBuilder.addEnchantment(enchantment, level);
        }

        enchantedItemBuilder.sortEnchantLore();

        return enchantedItemBuilder.build();
    }

    private ItemStack applyRandomEnchants(ItemStack itemStack) {
        EnchantRegister enchantRegister = CrankedEnchants.getInstance().getEnchantRegister();
        EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(itemStack);

        for(String enchantName : GodsetUtils.enchantments.get(itemStack.getType().name().split("_")[1].toLowerCase())) {
            if(chanceOf(0.33)) continue;
            Enchantment enchantment = enchantRegister.getEnchantmentFromID(enchantName);
            int level = enchantment.getRandomLevel();
            enchantedItemBuilder.addEnchantment(enchantment, level);
        }

        enchantedItemBuilder.sortEnchantLore();
        if(chanceOf(0.3)) enchantedItemBuilder.setProtected(true);
        if(chanceOf(0.2)) {
            enchantedItemBuilder.updateSlotsLore(10);
            enchantedItemBuilder.setSlots(10);
        }

        return enchantedItemBuilder.build();
    }

    private static boolean chanceOf(double chance) {
        return Math.random() < chance;
    }


}
