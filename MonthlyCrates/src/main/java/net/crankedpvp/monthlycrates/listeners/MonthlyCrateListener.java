package net.crankedpvp.monthlycrates.listeners;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.Clickable;
import net.crankedpvp.monthlycrates.MonthlyCratesPlugin;
import net.crankedpvp.monthlycrates.inventory.MonthlyCrateInventory;
import net.crankedpvp.monthlycrates.managers.MonthlyCrateManager;
import net.crankedpvp.monthlycrates.struct.MonthlyCrate;
import net.crankedpvp.monthlycrates.utils.Utils;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

import java.util.UUID;

public class MonthlyCrateListener implements Listener {

    private final MonthlyCratesPlugin plugin;
    public MonthlyCrateListener(MonthlyCratesPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent event) {
        if(event.getAction() == null) return;
        if(event.getAction() != Action.RIGHT_CLICK_BLOCK && event.getAction() != Action.RIGHT_CLICK_AIR) return;
        if(event.getItem() == null) return;

        ItemStack itemStack = event.getItem();
        if(!MonthlyCrateManager.isMonthlyCrate(itemStack)) return;

        event.setCancelled(true);
        NBTItem nbtItem = new NBTItem(itemStack);
        MonthlyCrate monthlyCrate = this.plugin.getMonthlyCrateManager().getMonthlyCrate(nbtItem.getString("monthlyCrateType"));

        if(!Utils.hasAvaliableSlot(event.getPlayer(), 10)) {
            event.getPlayer().sendMessage(Utils.fixColor("&cYour inventory does not have enough open slots to open this"));
            event.getPlayer().playSound(event.getPlayer().getLocation(), Sound.LAVA_POP, 1.0F, 1.0F);
            return;
        }

        int amount = itemStack.getAmount();
        if (amount <= 1) {
            event.getPlayer().setItemInHand(null);
        } else {
            itemStack.setAmount(amount - 1);
            event.getPlayer().setItemInHand(itemStack);
        }

        MonthlyCrateInventory monthlyCrateInventory = new MonthlyCrateInventory(event.getPlayer(), monthlyCrate);
        monthlyCrateInventory.getUI().open(event.getPlayer());

        UUID uuid = UUID.randomUUID();
        this.plugin.getMonthlyCrateManager().getMonthlyCrateBeingOpened().put(uuid, monthlyCrateInventory);

        Clickable clickable = new Clickable("&f✧ &eClick to watch &6" + event.getPlayer().getName() + " &eopen a " + monthlyCrate.getDisplayName(), "&eClick to view &6" + event.getPlayer().getName() + "'s &emonthlycrate &f✧", "/viewcrateopen " + uuid);
        clickable.add(CC.translate("&eYou can purchase this monthlycrate at &fbuy.crankedpvp.org&e!"));
        for(Player onlinePlayer : Bukkit.getOnlinePlayers()) {
            onlinePlayer.sendMessage("");
            clickable.sendToPlayer(onlinePlayer);
            onlinePlayer.sendMessage("");
        }
    }




}
