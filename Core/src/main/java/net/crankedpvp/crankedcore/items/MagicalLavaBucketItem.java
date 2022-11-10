package net.crankedpvp.crankedcore.items;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerBucketEmptyEvent;
import org.bukkit.inventory.ItemStack;

import java.util.UUID;

public class MagicalLavaBucketItem implements Listener {

    private final CrankedCore plugin;

    public MagicalLavaBucketItem(CrankedCore plugin) {
        this.plugin = plugin;
    }

    public static ItemStack createMagicalLavaBucket(int lavaBucketUses) {
        ItemStack item = new ItemBuilder(Material.LAVA_BUCKET, 1, (short) 0,
                "&cMagical Lava Bucket&8 (&7" + NumberUtils.formatNum(lavaBucketUses) + " uses&8)",
                "",
                "&7&oThis lava bucket is capable of",
                "&7&orefilling its self when used",
                "",
                "&c* &7Usage: &fRight-Click on a block"
        ).setGlowing().colorize().build();
        NBTItem nbtItem = new NBTItem(item);
        nbtItem.setString("randomUUID", String.valueOf(UUID.randomUUID()));
        nbtItem.setString("extinctCustomItem", "magicalLavaBucket");
        nbtItem.setInteger("lavaBucketUses", lavaBucketUses);
        return nbtItem.getItem();
    }

    @EventHandler
    public void onLavaBucketPlace(PlayerBucketEmptyEvent event) {
        Player p = event.getPlayer();
        NBTItem nbtItem = new NBTItem(p.getItemInHand());
        if (nbtItem.hasKey("extinctCustomItem")) {
            if (nbtItem.getString("extinctCustomItem").equalsIgnoreCase("magicalLavaBucket")) {
                int uses = nbtItem.getInteger("lavaBucketUses");
                if (uses <= 1) {
                    p.getInventory().setItemInHand(new ItemStack(Material.BUCKET));
                    p.updateInventory();
                } else {
                    plugin.getServer().getScheduler().runTaskAsynchronously(plugin, () -> p.getInventory().setItem(p.getInventory().getHeldItemSlot(), createMagicalLavaBucket(uses - 1)));
                }
            }
        }
    }
}