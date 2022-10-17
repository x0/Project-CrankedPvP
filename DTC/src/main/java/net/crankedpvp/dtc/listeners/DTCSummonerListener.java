package net.crankedpvp.dtc.listeners;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CustomItemUtils;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.dtc.DTCPlugin;
import org.bukkit.Sound;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

public class DTCSummonerListener implements Listener {

    private final DTCPlugin plugin;
    public DTCSummonerListener(DTCPlugin envoyPlugin) {
        this.plugin = envoyPlugin;
    }

    @EventHandler
    public void useItem(PlayerInteractEvent event) {
        if(event.getPlayer() == null) return;
        if(event.getPlayer().getItemInHand() == null) return;
        ItemStack itemStack = event.getPlayer().getItemInHand();
        if(!CustomItemUtils.isCrankedCustomItem(itemStack)) return;
        if(!CustomItemUtils.getCrankedCustomItem(itemStack).equals("dtcSummoner")) return;
        if(this.plugin.getDtcManager().isActive()) {
            event.setCancelled(true);
            event.getPlayer().sendMessage(CC.translate("&c&l(!) &cThere is already an active dtc event"));
            event.getPlayer().playSound(event.getPlayer().getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
        }

        event.getPlayer().setItemInHand(ItemUtils.decreaseItemStackAmountByOne(itemStack));
        this.plugin.getDtcManager().startEvent();
    }
}
