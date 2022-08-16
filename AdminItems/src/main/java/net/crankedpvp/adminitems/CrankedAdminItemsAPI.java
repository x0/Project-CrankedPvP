package net.crankedpvp.adminitems;

import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.adminitems.language.Language;
import net.crankedpvp.adminitems.struct.AdminItem;
import net.crankedpvp.adminitems.struct.AdminItemRegister;
import net.crankedpvp.adminitems.struct.Interactable;
import net.crankedpvp.adminitems.struct.Throwable;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class CrankedAdminItemsAPI {

    public static boolean isAdminItem(ItemStack itemStack) {
        if (itemStack == null) return false;
        if (itemStack.getType() == Material.AIR) return false;
        NBTItem nbtItem = new NBTItem(itemStack);

        if (!nbtItem.hasKey("cosmicType")) return false;
        return nbtItem.getString("cosmicType").equals("adminItem");
    }

    public static AdminItem getAdminItemFromItem(ItemStack itemStack) {
        NBTItem nbtItem = new NBTItem(itemStack);

        NBTCompound compound = nbtItem.getCompound("cosmicData");
        String adminItemType = compound.getString("adminItemType");

        return AdminItemRegister.getInstance().getAdminItemFromID(adminItemType);
    }

    public static int getUsesFromFromItem(ItemStack itemStack) {
        NBTItem nbtItem = new NBTItem(itemStack);

        NBTCompound compound = nbtItem.getCompound("cosmicData");
        return compound.getInteger("adminItemUses");
    }

    public static ItemStack decreaseUsesFromFromItem(ItemStack itemStack) {
        NBTItem nbtItem = new NBTItem(itemStack);

        NBTCompound compound = nbtItem.getCompound("cosmicData");
        final int uses = compound.getInteger("adminItemUses");
        compound.setInteger("adminItemUses", uses - 1);
        return nbtItem.getItem();
    }

    public static boolean canUseAdminItem(Player player, ItemStack itemStack, String cooldownID, AdminItem adminItem) {
        if (!CrankedAdminItemsAPI.getAdminItemFromItem(itemStack).getID().equals(adminItem.getID())) {
            return false;
        }
        if (itemStack.getAmount() > 1) {
            Language.USE_STACKED_ADMIN_ITEM.send(player);
            player.playSound(player.getLocation(), Sound.VILLAGER_NO, 10f, 1.1f);
            if (adminItem instanceof Throwable) {
                int amount = itemStack.getAmount();
                ItemStack item = adminItem.getItem().clone();
                item.setAmount(amount);
                player.setItemInHand(item);
            }
            return false;
        }
        if (CooldownUtils.isCooldownActive(player, cooldownID)) {
            player.sendMessage(CC.translate(Language.ADMIN_ITEM_ABILITY_COOLDOWN.getMessage().replace("%time%", CooldownUtils.getFormattedCooldown(player, cooldownID))));
            player.playSound(player.getLocation(), Sound.VILLAGER_NO, 10f, 1.1f);
            if (adminItem instanceof Throwable) {
                player.setItemInHand(adminItem.getItem());
            }
            return false;
        }

        if (adminItem instanceof Interactable) {
            int uses = CrankedAdminItemsAPI.getUsesFromFromItem(itemStack);
            if (uses != -1) {
                if (uses - 1 == 0) {
                    player.setItemInHand(null);
                } else {
                    player.setItemInHand(CrankedAdminItemsAPI.decreaseUsesFromFromItem(itemStack));
                }
            }
        }
        return true;
    }


}
