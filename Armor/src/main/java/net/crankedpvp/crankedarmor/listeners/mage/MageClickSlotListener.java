package net.crankedpvp.crankedarmor.listeners.mage;

import net.crankedpvp.combatlog.CombatTagAPI;
import net.crankedpvp.crankedarmor.CrankedArmorAPI;
import net.crankedpvp.crankedarmor.mage.MageEffectRegister;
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

public class MageClickSlotListener implements Listener {

    @EventHandler
    public void clickBardBuff(PlayerInteractEvent event) {
        if(!(event.getAction() == Action.RIGHT_CLICK_AIR || event.getAction() == Action.RIGHT_CLICK_BLOCK)) return;
        ItemStack itemStack = event.getItem();
        if(ItemUtils.isAirOrNull(itemStack)) return;
        if(!CrankedArmorAPI.canUseMageEffects(event.getPlayer())) return;
        MageEffectRegister mageEffectRegister = MageEffectRegister.getInstance();
        String mageEffectName = itemStack.getType().name();
        if (!mageEffectRegister.isMageEffect(mageEffectName)) return;
        if(CooldownUtils.isCooldownActive(event.getPlayer(), "MageCooldown")) {
            event.getPlayer().playSound(event.getPlayer().getLocation(), Sound.ANVIL_LAND, 3.0f, 3.0f);
            new ActionBarUtils(CC.translate("&2Mage: &cCooldown: &f" + CooldownUtils.getFormattedCooldown(event.getPlayer(), "MageCooldown"))).sendToPlayer(event.getPlayer());
            event.getPlayer().sendMessage(CC.translate("&2&lMage &8" + Arrow.arrow() + "&cYou are still on cooldown for " + CooldownUtils.getFormattedCooldown(event.getPlayer(), "MageCooldown")));
            return;
        }
        CombatTagAPI.putPlayerInCombat(event.getPlayer());
        mageEffectRegister.getMageEffectFromName(mageEffectName).runEffectWhenClicked(event.getPlayer());
        event.getPlayer().setItemInHand(ItemUtils.decreaseItemStackAmountByOne(itemStack));
    }


}
