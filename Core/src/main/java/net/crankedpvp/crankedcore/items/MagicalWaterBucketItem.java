package net.crankedpvp.crankedcore.items;

import de.tr7zw.nbtapi.NBTItem;
import com.massivecraft.factions.*;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.BlockFace;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerBucketEmptyEvent;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.UUID;

public class MagicalWaterBucketItem implements Listener {

    public static ItemStack createMagicalWaterBucket(int waterBucketUses) {
        ItemStack itemStack = new ItemBuilder(Material.WATER_BUCKET, 1, (short) 0,
                "&9Magical Water Bucket&8 (&7" + NumberUtils.formatNum(waterBucketUses) + " uses&8)",
                "",
                "&7&oThis water bucket is capable of",
                "&7&orefilling its self when used",
                "",
                "&9* &7Usage: &fRight-Click on a block"
        ).colorize().build();
        ItemMeta meta = itemStack.getItemMeta();
        meta.addEnchant(Enchantment.DURABILITY, 3, true);
        meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        itemStack.setItemMeta(meta);
        NBTItem nbtItem = new NBTItem(itemStack);
        nbtItem.setString("randomUUID", String.valueOf(UUID.randomUUID()));
        nbtItem.setString("extinctCustomItem", "magicalWaterBucket");
        nbtItem.setInteger("waterBucketUses", waterBucketUses);
        return nbtItem.getItem();
    }

    @EventHandler
    public void onWaterBucketPlace(PlayerBucketEmptyEvent event) {
        Player player = event.getPlayer();
        NBTItem nbtItem = new NBTItem(player.getItemInHand());

        BlockFace blockFace = event.getBlockFace();
        Location location = event.getBlockClicked().getLocation().add(blockFace.getModX(), blockFace.getModY(), blockFace.getModZ());

        FLocation fLocation = new FLocation(location);
        FPlayer fPlayer = FPlayers.getInstance().getByPlayer(player);
        Faction faction = fPlayer.getFaction();

        if (nbtItem.hasKey("extinctCustomItem")) {
            if (nbtItem.getString("extinctCustomItem").equalsIgnoreCase("magicalWaterBucket")) {
                event.setCancelled(true);

                if (!Board.getInstance().getFactionAt(fLocation).isWilderness() &&
                        Board.getInstance().getFactionAt(fLocation) != faction) {
                    event.getPlayer().setItemInHand(nbtItem.getItem());
                    return;
                }
                event.getBlockClicked().getRelative(event.getBlockFace()).setType(Material.WATER);
                int uses = nbtItem.getInteger("waterBucketUses");
                if (uses <= 1) {
                    player.getInventory().setItemInHand(new ItemStack(Material.BUCKET));
                    player.updateInventory();
                } else {
                    player.getInventory().setItem(player.getInventory().getHeldItemSlot(), createMagicalWaterBucket(uses - 1));
                }
            }
        }
    }
}
