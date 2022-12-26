package net.crankedpvp.envoys.listeners;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CustomItemUtils;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.envoys.EnvoyPlugin;
import org.bukkit.Sound;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

public class EnvoySummonerListener implements Listener {

    private final EnvoyPlugin plugin;
    public EnvoySummonerListener(EnvoyPlugin envoyPlugin) {
        this.plugin = envoyPlugin;
    }

    @EventHandler
    public void useItem(PlayerInteractEvent event) {
        if(event.getPlayer() == null) return;
        if(event.getPlayer().getItemInHand() == null) return;
        ItemStack itemStack = event.getPlayer().getItemInHand();
        if(!CustomItemUtils.isCrankedCustomItem(itemStack)) return;
        if(!CustomItemUtils.getCrankedCustomItem(itemStack).equals("envoySummoner")) return;
        if(!this.plugin.getEnvoyManager().isActive() || this.plugin.getEnvoyManager().canSpawnEnvoy()) {
            event.getPlayer().setItemInHand(ItemUtils.decreaseItemStackAmountByOne(itemStack));
            this.plugin.getEnvoyManager().startEnvoyEvent();
            return;
        }

        event.setCancelled(true);
        event.getPlayer().sendMessage(CC.translate("&c&l(!) &cThere is already an active envoy event"));
        event.getPlayer().playSound(event.getPlayer().getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);

    }
}
