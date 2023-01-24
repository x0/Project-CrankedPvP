package net.crankedpvp.crankedarmor.listeners;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedarmor.struct.*;
import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.GodsetUtils;
import net.crankedpvp.crankedutils.utils.InventoryUtils;
import net.crankedpvp.crankedutils.utils.StringUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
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

    public LootboxListener() {}

    @EventHandler
    public void armorLootboxInteract(PlayerInteractEvent event) {
        if(event.getItem() == null || event.getItem().getType() == Material.AIR) return;
        if(event.getAction() != Action.RIGHT_CLICK_BLOCK && event.getAction() != Action.RIGHT_CLICK_AIR) return;
        if(event.getPlayer() == null) return;

        Player player = event.getPlayer();
        ItemStack itemStack = event.getItem();
        NBTItem nbtItem = new NBTItem(itemStack);

        if(this.hasChecks(nbtItem)) {
            if(!this.hasSlots(nbtItem, event.getPlayer())) return;

            event.setCancelled(true);
            event.getPlayer().setItemInHand(ItemUtils.decreaseItemStackAmountByOne(event.getItem()));

            String armorSetType = nbtItem.hasKey("armorSetLootboxType") ? nbtItem.getString("armorSetLootboxType") : nbtItem.getString("armorSetBundleType");
            ArmorSet armorSet = ArmorSetRegister.getInstance().getArmorSetFromID(armorSetType);

            if(nbtItem.getString("crankedCustomItem").equals("armorSetLootbox")) {
                this.runLootboxCode(nbtItem, armorSet, player);
            } else if(nbtItem.getString("crankedCustomItem").equals("armorSetBundle")) {
                this.runBundleCode(nbtItem, armorSet, player);
            }

        }
    }

    private void runBundleCode(NBTItem nbtItem, ArmorSet armorSet, Player player) {
        for(ItemStack armorPiece : armorSet.getSetItemsWithData()) {
            armorPiece = nbtItem.getBoolean("enchanted") ? nbtItem.getBoolean("random") ? applyRandomEnchants(armorPiece) : applyEnchants(armorPiece) : armorPiece;
            if(nbtItem.getBoolean("enchanted"))
                armorPiece = getItemWithEditedName(nbtItem, armorSet, armorPiece);
            player.getInventory().addItem(armorPiece);
        }
        player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
    }

    private void runLootboxCode(NBTItem nbtItem, ArmorSet armorSet, Player player) {
        ItemStack randomPiece;
        if(ThreadLocalRandom.current().nextInt(100) < 10) {
            randomPiece = this.choosePiece(armorSet);
        } else {
            randomPiece = armorSet.applyData(armorSet.getArmorSet().get(ThreadLocalRandom.current().nextInt(4)));
        }
        randomPiece = nbtItem.getBoolean("enchanted") ? nbtItem.getBoolean("random") ? applyRandomEnchants(randomPiece) : applyEnchants(randomPiece) : randomPiece;
        if(nbtItem.getBoolean("enchanted"))
            randomPiece = getItemWithEditedName(nbtItem, armorSet, randomPiece);

        player.getInventory().addItem(randomPiece);
        player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
    }

    private ItemStack choosePiece(ArmorSet armorSet) {
        if(!(armorSet instanceof Weapon)) {
            return armorSet.applyData(armorSet.getArmorSet().get(ThreadLocalRandom.current().nextInt(4)));
        } else {
            if(armorSet instanceof Sword) {
                return armorSet.tryBuildSword();
            } else if(armorSet instanceof Axe) {
                return armorSet.tryBuildAxe();
            } else if(armorSet instanceof Bow) {
                return armorSet.tryBuildBow();
            }
        }
        return null;
    }

    private ItemStack getItemWithEditedName(NBTItem nbtItem, ArmorSet armorSet, ItemStack itemStack) {
        String editName = nbtItem.getBoolean("random") ?
                "&f&ki&r"+armorSet.getColorAsString()+"✧&f&ki&r &f&l&nRandomised&r " + armorSet.getDisplayName() + " " + armorSet.getColorAsString() + "&l" + StringUtils.getProperCase(itemStack.getType().name().split("_")[1]) + "&r &f&ki&r"+armorSet.getColorAsString()+"✧&f&ki&r" :
                "&f&ki&r"+armorSet.getColorAsString()+"✧&f&ki&r &f&l&nPremade&r " + armorSet.getDisplayName() + " " + armorSet.getColorAsString() + "&l" + StringUtils.getProperCase(itemStack.getType().name().split("_")[1]) + "&r &f&ki&r"+armorSet.getColorAsString()+"✧&f&ki&r";

        ItemBuilder itemBuilder = new ItemBuilder(itemStack);
        itemBuilder.setName(editName);
        return itemBuilder.colorize().build();
    }

    private boolean hasSlots(NBTItem nbtItem, Player player) {
        int slotsNeeded = nbtItem.getString("crankedCustomItem").equals("armorSetBundle") ? 4 : 1;
        if(!InventoryUtils.hasAvaliableSlot(player, slotsNeeded)) {
            player.sendMessage(CC.translate("&cYour inventory does not have enough open slots to open this"));
            player.playSound(player.getLocation(), Sound.LAVA_POP, 1.0F, 1.0F);
            return false;
        }
        return true;
    }

    private boolean hasChecks(NBTItem nbtItem) {
        return nbtItem.hasNBTData() &&
                nbtItem.hasKey("crankedCustomItem") &&
                (nbtItem.getString("crankedCustomItem").equals("armorSetLootbox") || nbtItem.getString("crankedCustomItem").equals("armorSetBundle")) &&
                (nbtItem.hasKey("armorSetLootboxType") || nbtItem.hasKey("armorSetBundleType"));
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
