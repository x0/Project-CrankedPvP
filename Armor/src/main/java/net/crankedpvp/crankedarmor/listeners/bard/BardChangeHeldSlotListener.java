package net.crankedpvp.crankedarmor.listeners.bard;

import net.crankedpvp.crankedarmor.CrankedArmorAPI;
import net.crankedpvp.crankedarmor.bard.BardEffectRegister;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerItemHeldEvent;
import org.bukkit.inventory.ItemStack;

public class BardChangeHeldSlotListener implements Listener {

    @EventHandler
    public void changePlayersHeldSlot(PlayerItemHeldEvent event) {
        ItemStack itemStack = event.getPlayer().getInventory().getItem(event.getNewSlot());
        if(ItemUtils.isAirOrNull(itemStack)) return;
        ArmorSet armorSet = CrankedArmorAPI.getCurrentArmorSet(event.getPlayer());
        if(armorSet == null || !armorSet.getID().equals("bard")) return;

        BardEffectRegister bardEffectRegister = BardEffectRegister.getInstance();
        String bardEffectName = itemStack.getType().name();
        if (!bardEffectRegister.isBardEffect(bardEffectName)) return;
        bardEffectRegister.getBardEffectFromName(bardEffectName).runEffectWhenHeld(event.getPlayer());
    }


}
