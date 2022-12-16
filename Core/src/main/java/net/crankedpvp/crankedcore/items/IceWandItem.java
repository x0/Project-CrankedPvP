package net.crankedpvp.crankedcore.items;

import com.massivecraft.factions.Board;
import com.massivecraft.factions.FLocation;
import com.massivecraft.factions.FPlayers;
import com.massivecraft.factions.Faction;
import net.crankedpvp.crankedutils.utils.CC;
import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.UUID;

public class IceWandItem implements Listener {

    private final Board board = Board.getInstance();
    private final FPlayers fPlayers = FPlayers.getInstance();

    public static ItemStack createItem(int radius, int iceWandUses) {
        boolean unlimited = iceWandUses < 1;
        ItemStack item = new ItemBuilder(Material.BLAZE_ROD, 1, (short) 0,
                "&bIce Wand &8(&7" + (unlimited ? "Unlimited" : NumberUtils.formatNum(iceWandUses)) + " uses&8)",
                "",
                "&7&oWith this magical ice wand, you",
                "&7&ohave the ability to control ice.",
                "",
                "&b* &7Radius: &f" + radius + "x" + radius,
                "",
                "&b* &7Usage: &fRight-Click to melt ice."
        ).setGlowing().colorize().build();

        NBTItem nbtItem = new NBTItem(item);
        nbtItem.setString("extinctCustomItem", "iceWand");
        nbtItem.setString("NoStackingUUID", UUID.randomUUID().toString());
        NBTCompound extinctItemData = nbtItem.addCompound("ExtinctItemData");
        extinctItemData.setInteger("iceWandUses", iceWandUses);
        extinctItemData.setBoolean("iceWandUnlimited", unlimited);
        extinctItemData.setInteger("iceWandRadius", radius);
        return nbtItem.getItem();
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        Player player = event.getPlayer();
        if (event.getClickedBlock() == null || player.getItemInHand() == null) return;

        if (event.getClickedBlock().getType() != Material.ICE) return;

        if (player.getItemInHand().getType() != Material.BLAZE_ROD) return;

        Faction playerFac = fPlayers.getByPlayer(player).getFaction();
        Faction facAtBlock = board.getFactionAt(new FLocation(event.getClickedBlock().getLocation()));
        if (!playerFac.equals(facAtBlock) && !facAtBlock.isWilderness()) return;

        NBTItem iceWand = new NBTItem(player.getItemInHand());
        if (!iceWand.getString("extinctCustomItem").equals("iceWand")) return;

        event.setCancelled(true);

        NBTCompound extinctItemData = iceWand.getCompound("ExtinctItemData");
        int radius = extinctItemData.getInteger("iceWandRadius");
        int usesLeft = extinctItemData.getInteger("iceWandUses");

        Block target;
        Faction facAtLoc;
        for (int x = -radius; x <= radius; x++) {
            for (int z = -radius; z <= radius; z++) {
                target = event.getClickedBlock().getRelative(x,0, z);

                facAtLoc = board.getFactionAt(new FLocation(target.getLocation()));
                if (!playerFac.equals(facAtLoc) && !facAtLoc.isWilderness()) continue;

                for (int y = -radius; y <= radius; y++) {
                    target = event.getClickedBlock().getRelative(x, y, z);
                    if (target.getType() == Material.ICE) target.setType(Material.WATER, false);
                }
            }
        }

        boolean unlimited = extinctItemData.getBoolean("iceWandUnlimited");
        if (!unlimited) {
            usesLeft -= 1;
            extinctItemData.setInteger("iceWandUses", usesLeft);
            if (usesLeft < 1) {
                player.setItemInHand(new ItemStack(Material.AIR));
                player.playSound(player.getLocation(), Sound.ITEM_BREAK,0.8f,0.9f);
                return;
            }
        }

        ItemMeta meta = iceWand.getItem().getItemMeta();
        meta.setDisplayName(CC.translate("&bIce Wand &8(&7" + (unlimited ? "Unlimited" : NumberUtils.formatNum(usesLeft)) + " uses&8)"));

        iceWand.getItem().setItemMeta(meta);
        player.setItemInHand(iceWand.getItem());
    }

}
