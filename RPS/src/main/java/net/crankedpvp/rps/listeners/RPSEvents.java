package net.crankedpvp.rps.listeners;

import net.crankedpvp.rps.RPSPlugin;
import net.crankedpvp.rps.players.PlayerData;
import net.crankedpvp.rps.players.wages.InventoryEnum;
import net.crankedpvp.rps.utilities.ItemBuilder;
import net.crankedpvp.rps.utilities.NBTEditor;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public class RPSEvents implements Listener {
    private final RPSPlugin core;

    private final Inventory inv;

    public RPSEvents(RPSPlugin core) {
        this.core = core;
        this.inv = Bukkit.createInventory(null, 9, "Rock, Paper or Scissors...");
        this.inv.setItem(2, (new ItemBuilder(Material.COBBLESTONE)).setName("&a&lRock")
                .addLoreLine("&7Click to choose this type.").toItemStack());
        this.inv.setItem(4, (new ItemBuilder(Material.PAPER)).setName("&c&lPaper").addLoreLine("&7Click to choose this type.")
                .toItemStack());
        this.inv.setItem(6, (new ItemBuilder(Material.SHEARS)).setName("&6&lScissors")
                .addLoreLine("&7Click to choose this type.").toItemStack());
    }

    @EventHandler
    private void onClick(InventoryClickEvent e) {
        if (!(e.getWhoClicked() instanceof Player))
            return;
        Player viewer = (Player)e.getWhoClicked();
        PlayerData viewerData = this.core.getPlayerDataManager().getData(viewer);
        Inventory inv = e.getInventory();
        if (viewerData.getInventoryEnum() != InventoryEnum.RPS_GUI || !inv.equals(viewerData.getInventory()))
            return;
        e.setCancelled(true);
        ItemStack item = e.getCurrentItem();
        if (item == null || item.getType() == Material.AIR)
            return;
        Object obj = NBTEditor.getItemTag(item, new Object[] { "wager" });
        if (!(obj instanceof String))
            return;
        String wagerName = obj.toString();
        PlayerData wagerData = this.core.getPlayerDataManager().getData(wagerName);
        if (wagerName.equalsIgnoreCase(viewer.getName()))
            return;
        if (wagerData.getMoney() == -1L) {
            this.core.getRpsUtilities().openRps((CommandSender)viewer);
            return;
        }
        if (this.core.getPlayerDataManager().getBalance((OfflinePlayer)viewer) < wagerData.getMoney())
            return;
        openChoose(viewer, wagerData);
    }

    private void openChoose(Player player, PlayerData wagerData) {
        player.openInventory(this.inv);
        PlayerData data = this.core.getPlayerDataManager().getData(player);
        data.setInventory(this.inv);
        data.setChoosePlayer(wagerData);
        data.setInventoryEnum(InventoryEnum.RPS_CHOOSE_GUI);
    }
}
