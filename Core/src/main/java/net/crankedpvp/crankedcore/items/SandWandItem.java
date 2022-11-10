package net.crankedpvp.crankedcore.items;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.language.Language;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import com.massivecraft.factions.*;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class SandWandItem implements Listener {

    private final CrankedCore plugin;

    public SandWandItem(CrankedCore plugin) {
        this.plugin = plugin;
    }

    public static ItemStack createSandWand(int sandWandUses) {
        ItemStack itemStack = new ItemBuilder(Material.IRON_HOE, 1, (short) 0,
                "&eSand Wand&8 (&7" + NumberUtils.formatNum(sandWandUses) + " uses&8)",
                "",
                "&7&oThis wand can be used to remove",
                "&7&osand pillars in your territory",
                "",
                "&e* &7Usage: &fRight-Click Sand to use"
        ).colorize().build();
        ItemMeta meta = itemStack.getItemMeta();
        meta.addEnchant(Enchantment.DURABILITY, 3, true);
        meta.spigot().setUnbreakable(true);
        meta.addItemFlags(ItemFlag.HIDE_UNBREAKABLE);
        meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        itemStack.setItemMeta(meta);
        NBTItem nbtItem = new NBTItem(itemStack);
        nbtItem.setString("extinctCustomItem", "sandWand");
        nbtItem.setInteger("sandWandUses", sandWandUses);
        return nbtItem.getItem();
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        if (event.getClickedBlock() == null || event.getPlayer().getItemInHand() == null) return;
        if (event.getClickedBlock().getType() == Material.SAND || event.getClickedBlock().getType() == Material.GRAVEL) {
            ItemStack itemStack = event.getPlayer().getInventory().getItemInHand();
            if (itemStack.getType() == Material.IRON_HOE) {
                NBTItem nbtItem = new NBTItem(itemStack);
                if (nbtItem.hasKey("extinctCustomItem")) {
                    if (nbtItem.getString("extinctCustomItem").equalsIgnoreCase("sandWand")) {
                        Player p = event.getPlayer();
                        int uses = nbtItem.getInteger("sandWandUses");
                        if (uses <= 1) {
                            p.getInventory().setItemInHand(null);
                            p.playSound(p.getLocation(), Sound.ITEM_BREAK, 10.0F, 1.2F);
                        } else {
                            FPlayer fplayer = FPlayers.getInstance().getByPlayer(p);
                            if (!fplayer.getFaction().isWilderness()) {
                                Location startLocation = event.getClickedBlock().getLocation();
                                FLocation flocation = new FLocation(startLocation);
                                Faction faction = Board.getInstance().getFactionAt(flocation);
                                if (faction == fplayer.getFaction()) {
                                    plugin.getServer().getScheduler().runTaskAsynchronously(plugin, () -> p.getInventory().setItem(p.getInventory().getHeldItemSlot(), createSandWand(uses - 1)));
                                    int count = 0;
                                    for (int y = 255; y >= 1; y--) {
                                        startLocation.setY(y);
                                        Block b = startLocation.getBlock();
                                        if (b.getType().equals(Material.SAND) || b.getType().equals(Material.GRAVEL)) {
                                            b.setType(Material.AIR);
                                            count++;
                                        }
                                    }
                                    int finalCount = count;
                                    Language.WAND_REMOVED_SAND.send(p, str -> str.replace("%count%", String.valueOf(finalCount)));
                                } else {
                                    Language.WRONG_TERRITORY.send(p);
                                }
                            } else {
                                Language.NEED_FACTION_TO_USE.send(p);
                            }
                        }
                    }
                }
            }
        }
    }
}