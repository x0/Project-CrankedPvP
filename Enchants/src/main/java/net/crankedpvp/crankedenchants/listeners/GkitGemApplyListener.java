package net.crankedpvp.crankedenchants.listeners;

import com.massivecraft.factions.util.CC;
import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.gkits.Gkit;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

public class GkitGemApplyListener implements Listener {

    private final CrankedEnchants plugin;
    public GkitGemApplyListener(CrankedEnchants plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void interact(PlayerInteractEvent event) {
        if(event.getItem() == null) return;
        if(event.getItem().getType() == null) return;
        ItemStack itemStack = event.getPlayer().getItemInHand();
        NBTItem nbtItem = new NBTItem(itemStack);
        if(!nbtItem.hasNBTData()) return;
        if(nbtItem.getCompound("cosmicData") == null) return;
        NBTCompound nbtCompound = nbtItem.getCompound("cosmicData");
        if(!nbtCompound.hasKey("gkitType")) return;
        Player player = event.getPlayer();
        Gkit gkit = CrankedEnchants.getInstance().getGkitManager().getGkitFromID(nbtCompound.getString("gkitType"));

        if(player.hasPermission(gkit.getPermission())) {
            player.sendMessage(CC.translate("&d&lGkits &8➥ &cYou already have permission to use this gkit"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }

        event.setCancelled(true);
        player.setItemInHand(ItemUtils.decreaseItemStackAmountByOne(itemStack));

        this.plugin.getServer().dispatchCommand(this.plugin.getServer().getConsoleSender(), "lp user %player% permission set ".replace("%player%", player.getName()) + gkit.getPermission());
        player.sendMessage(CC.translate("&d&lGkits &8➥ &7Successfully claimed the &f" + gkit.getName() + " &7/gkit gem."));
        player.playSound(player.getLocation(), Sound.LEVEL_UP, 1.0F, 1.0F);


    }
}
