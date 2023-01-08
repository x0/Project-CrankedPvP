package net.crankedpvp.lootboxes.listeners;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.SoundUtils;
import net.crankedpvp.lootboxes.CrankedLootboxes;
import net.crankedpvp.lootboxes.struct.Lootbox;
import net.crankedpvp.lootboxes.struct.LootboxManager;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class CombineListener implements Listener {

    private final CrankedLootboxes plugin;
    public CombineListener(CrankedLootboxes plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void combine(InventoryClickEvent event) {
        if(event.getCurrentItem() == null || event.getCurrentItem().getType() == Material.AIR) return;
        if(event.getCursor() == null || event.getCursor().getType() == Material.AIR) return;

        Player player = (Player) event.getWhoClicked();
        ItemStack clickedItem = event.getCurrentItem();
        ItemStack cursorItem = event.getCursor();

        if(!LootboxManager.isLootboxHalf(clickedItem)) return;
        if(!LootboxManager.isLootboxHalf(cursorItem)) return;

        if(clickedItem.getAmount() > 1 || cursorItem.getAmount() > 1) {
            player.sendMessage(CC.translate("&cYou cannot merge stacked half lootboxes"));
            SoundUtils.tryPlayErrorSound(player);
            return;
        }

        NBTItem nbtClickedItem = new NBTItem(clickedItem);
        NBTItem nbtCursorItem = new NBTItem(cursorItem);

        String lootbox = nbtClickedItem.getString("halfLootbox");
        if(!nbtCursorItem.getString("halfLootbox").equals(lootbox)) return;

        Lootbox lootboxObject = CrankedLootboxes.getInstance().getLootboxRegister().getLootbox(lootbox);
        String side = nbtClickedItem.getString("side");
        if(nbtCursorItem.getString("side").equals(side)) return;

        event.setCurrentItem(null);
        event.setCursor(null);
        player.getInventory().addItem(lootboxObject.createLootbox(1));
        player.playSound(player.getLocation(), Sound.ANVIL_USE, 2.0f, 2.0f);

    }
}
