package net.crankedpvp.crankedarmor.listeners.bard;

import net.crankedpvp.combatlog.CombatTagAPI;
import net.crankedpvp.combatlog.CombatlogPlugin;
import net.crankedpvp.crankedarmor.CrankedArmorAPI;
import net.crankedpvp.crankedarmor.bard.BardEffectRegister;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedutils.utils.ActionBarUtils;
import net.crankedpvp.crankedutils.utils.Arrow;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.Sound;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

public class BardClickSlotListener implements Listener {

    @EventHandler
    public void clickBardBuff(PlayerInteractEvent event) {
        if(!(event.getAction() == Action.RIGHT_CLICK_AIR || event.getAction() == Action.RIGHT_CLICK_BLOCK)) return;
        ItemStack itemStack = event.getItem();
        if(ItemUtils.isAirOrNull(itemStack)) return;
        ArmorSet armorSet = CrankedArmorAPI.getCurrentArmorSet(event.getPlayer());
        if(armorSet == null || !armorSet.getID().equals("bard")) return;
        BardEffectRegister bardEffectRegister = BardEffectRegister.getInstance();
        String bardEffectName = itemStack.getType().name();
        if (!bardEffectRegister.isBardEffect(bardEffectName)) return;
        if(CooldownUtils.isCooldownActive(event.getPlayer(), "BardCooldown")) {
            event.getPlayer().playSound(event.getPlayer().getLocation(), Sound.ANVIL_LAND, 3.0f, 3.0f);
            new ActionBarUtils(CC.translate("&6Bard: &cCooldown: &f" + CooldownUtils.getFormattedCooldown(event.getPlayer(), "BardCooldown"))).sendToPlayer(event.getPlayer());
            event.getPlayer().sendMessage(CC.translate("&6&lBard &8" + Arrow.arrow() + "&cYou are still on cooldown for " + CooldownUtils.getFormattedCooldown(event.getPlayer(), "BardCooldown")));
            return;
        }
        CombatTagAPI.putPlayerInCombat(event.getPlayer());
        bardEffectRegister.getBardEffectFromName(bardEffectName).runEffectWhenClicked(event.getPlayer());
        event.getPlayer().setItemInHand(ItemUtils.decreaseItemStackAmountByOne(itemStack));
    }


}
