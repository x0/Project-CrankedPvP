package net.crankedpvp.adminweapons.listeners;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.CrankedUtils;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

public class HookListener implements Listener {

    @EventHandler(priority = EventPriority.LOWEST)
    public void hookDamageListener(EntityDamageByEntityEvent event) {
        if(event.getEntity() == null || !(event.getEntity() instanceof Player)) return;
        if(event.getDamager() == null || !(event.getDamager() instanceof Player)) return;

        Player attacker = ((Player) event.getDamager());
        ItemStack itemStack = attacker.getItemInHand();
        if(itemStack == null || !itemStack.getType().name().endsWith("_HOE")) return;
        NBTItem nbtItem = new NBTItem(attacker.getItemInHand());
        if(!nbtItem.hasNBTData()) return;
        if(!nbtItem.hasKey("weaponType")) return;
        if(nbtItem.getString("weaponType").equals("diamondHook")) {
            CrankedUtils.instance.getDamageHandler().increaseDamage(200, event, "BASE HOOK DAMAGE");
        }
    }
}
