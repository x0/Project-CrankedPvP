package net.crankedpvp.crankedarmor.listeners;

import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.CrankedArmorAPI;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;

import java.util.Objects;

public class HeroicUpgradeListener implements Listener {

    private final CrankedArmor plugin;
    public HeroicUpgradeListener(CrankedArmor plugin) {
        this.plugin = plugin;
    }


    @EventHandler
    public void heroicUpgradeClickCheckArmor(InventoryClickEvent event) {
        if(ItemUtils.isAirOrNull(event.getCurrentItem())) return;
        if(ItemUtils.isAirOrNull(event.getCursor())) return;
        if(!ItemUtils.isArmor(event.getCurrentItem())) return;
        if(!(event.getWhoClicked() instanceof Player)) return;
        if(!CrankedArmorAPI.isHeroicArmorUpgrade(event.getCursor())) return;
        if(!CrankedArmorAPI.isArmorSet(event.getCurrentItem())) return;
        if(CrankedArmorAPI.isArmorHeroic(event.getCurrentItem())) return;
        Player player = (Player)event.getWhoClicked();
        ArmorSet armorSet = CrankedArmorAPI.getSetTypeOnItem(event.getCurrentItem());
        if(!Objects.equals(armorSet, CrankedArmorAPI.getArmorSetFromHeroicArmorUpgrade(event.getCursor()))) {
            player.sendMessage(CC.translate("&cThis is the wrong heroic upgrade for this item"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0f, 2.0f);
            return;
        }
        event.setCancelled(true);
        event.setCursor(ItemUtils.decreaseItemStackAmountByOne(event.getCursor()));
        event.setCurrentItem(CrankedArmorAPI.heroifyArmor(event.getCurrentItem(), armorSet));
    }

    @EventHandler
    public void heroicUpgradeClickCheckWeapon(InventoryClickEvent event) {
        if(ItemUtils.isAirOrNull(event.getCurrentItem())) return;
        if(ItemUtils.isAirOrNull(event.getCursor())) return;
        if(!ItemUtils.isWeapon(event.getCurrentItem())) return;
        if(!(event.getWhoClicked() instanceof Player)) return;
        if(!CrankedArmorAPI.isHeroicWeaponUpgrade(event.getCursor())) return;
        if(!CrankedArmorAPI.isWeapon(event.getCurrentItem())) return;
        if(CrankedArmorAPI.isWeaponHeroic(event.getCurrentItem())) return;
        Player player = (Player)event.getWhoClicked();
        ArmorSet armorSet = CrankedArmorAPI.getArmorSetFromWeaponTypeOfItem(event.getCurrentItem());
        if(!Objects.equals(armorSet, CrankedArmorAPI.getArmorSetFromHeroicWeaponUpgrade(event.getCursor()))) {
            player.sendMessage(CC.translate("&cThis is the wrong heroic upgrade for this item"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0f, 2.0f);
            return;
        }
        event.setCancelled(true);
        event.setCursor(ItemUtils.decreaseItemStackAmountByOne(event.getCursor()));
        event.setCurrentItem(CrankedArmorAPI.heroifyArmor(event.getCurrentItem(), armorSet));
    }

    @EventHandler
    public void heroicUpgradeClickCheckHook(InventoryClickEvent event) {
        if(ItemUtils.isAirOrNull(event.getCurrentItem())) return;
        if(ItemUtils.isAirOrNull(event.getCursor())) return;
        if(!ItemUtils.isWeapon(event.getCurrentItem())) return;
        if(!ItemUtils.isTool(event.getCurrentItem())) return;
        if(!(event.getWhoClicked() instanceof Player)) return;
        if(!CrankedArmorAPI.isHeroicHookUpgrade(event.getCursor())) return;
        if(!CrankedArmorAPI.isWeapon(event.getCurrentItem())) return;
        if(CrankedArmorAPI.isWeaponHeroic(event.getCurrentItem())) return;

        Player player = (Player)event.getWhoClicked();
        ArmorSet armorSet = CrankedArmorAPI.getArmorSetFromWeaponTypeOfItem(event.getCurrentItem());
        if(!Objects.equals(armorSet, CrankedArmorAPI.getArmorSetFromHeroicHookUpgrade(event.getCursor()))) {
            player.sendMessage(CC.translate("&cThis is the wrong heroic upgrade for this item"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0f, 2.0f);
            return;
        }
        event.setCancelled(true);
        event.setCursor(ItemUtils.decreaseItemStackAmountByOne(event.getCursor()));
        event.setCurrentItem(CrankedArmorAPI.heroifyHook(event.getCurrentItem(), armorSet));
    }


}
