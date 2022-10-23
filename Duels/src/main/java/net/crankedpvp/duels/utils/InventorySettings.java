package net.crankedpvp.duels.utils;

import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedpets.CrankedPetsAPI;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.duels.struct.DuelManager;
import net.crankedpvp.duels.struct.DuelSetting;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.EnumMap;

public class InventorySettings {

    public static void applyInventorySettings(Player player, EnumMap<DuelSetting, Boolean> currentSettings) {
        if(!currentSettings.get(DuelSetting.POTIONS))
            checkPotions(player);

        if(!currentSettings.get(DuelSetting.ENDER_PEARLS))
            checkEnderPearls(player);

        if(!currentSettings.get(DuelSetting.GOLDEN_APPLES))
            checkGoldenApples(player);

        if(!currentSettings.get(DuelSetting.BOWS))
            checkBows(player);

        if(!currentSettings.get(DuelSetting.PETS))
            checkPets(player);

        if(!currentSettings.get(DuelSetting.SOUL_GEMS))
            checkSoulGems(player);

        if(!currentSettings.get(DuelSetting.ARMOR))
            checkArmor(player);

        if(!currentSettings.get(DuelSetting.WEAPONS))
            checkWeapons(player);
    }

    private static void checkPotions(Player player) {
        if(!player.getInventory().contains(Material.POTION)) return;
        player.getInventory().remove(Material.POTION);
        player.sendMessage(CC.translate(DuelManager.prefix + "&cPotion(s) were removed from your inventory due to duel settings"));
    }

    private static void checkEnderPearls(Player player) {
        if(!player.getInventory().contains(Material.ENDER_PEARL)) return;
        player.getInventory().remove(Material.ENDER_PEARL);
        player.sendMessage(CC.translate(DuelManager.prefix + "&cEnder Pearl(s) were removed from your inventory due to duel settings"));
    }

    private static void checkGoldenApples(Player player) {
        if(!player.getInventory().contains(Material.GOLDEN_APPLE)) return;
        player.getInventory().remove(Material.GOLDEN_APPLE);
        player.sendMessage(CC.translate(DuelManager.prefix + "&cGolden Apple(s) were removed from your inventory due to duel settings"));
    }

    private static void checkPets(Player player) {
        if(!player.getInventory().contains(Material.SKULL_ITEM)) return;
        for(int i = 0; i < player.getInventory().getContents().length; i++) {
            ItemStack itemStack = player.getInventory().getItem(i);
            if(itemStack.getType() == Material.SKULL_ITEM) {
                if(CrankedPetsAPI.isPet(itemStack)) player.getInventory().remove(itemStack);
            }
        }
        player.sendMessage(CC.translate(DuelManager.prefix + "&cPet(s) were removed from your inventory due to duel settings"));
    }

    private static void checkArmor(Player player) {
        boolean msg = false;
        for(int i = 0; i < player.getInventory().getContents().length; i++) {
            ItemStack itemStack = player.getInventory().getItem(i);
            if(ItemUtils.isArmor(itemStack)) {
                msg = true;
                player.getInventory().remove(itemStack);
            }
        }
        if(msg) player.sendMessage(CC.translate(DuelManager.prefix + "&cArmor has been removed from your inventory due to duel settings"));
    }

    private static void checkWeapons(Player player) {
        boolean msg = false;
        for(int i = 0; i < player.getInventory().getContents().length; i++) {
            ItemStack itemStack = player.getInventory().getItem(i);
            if(ItemUtils.isWeapon(itemStack)) {
                msg = true;
                player.getInventory().remove(itemStack);
            }
        }
        if(msg) player.sendMessage(CC.translate(DuelManager.prefix + "&cWeapon(s) were removed from your inventory due to duel settings"));
    }

    private static void checkSoulGems(Player player) {
        if(!player.getInventory().contains(Material.EMERALD)) return;
        for(int i = 0; i < player.getInventory().getContents().length; i++) {
            ItemStack itemStack = player.getInventory().getItem(i);
            if(itemStack.getType() == Material.EMERALD) {
                if(CrankedEnchantsAPI.isSoulGem(itemStack)) player.getInventory().remove(itemStack);
            }
        }
        player.sendMessage(CC.translate(DuelManager.prefix + "&cSoul Gem(s) were removed from your inventory due to duel settings"));
    }

    private static void checkBows(Player player) {
        if(!player.getInventory().contains(Material.GOLDEN_APPLE)) return;
        player.getInventory().remove(Material.GOLDEN_APPLE);
        player.sendMessage(CC.translate(DuelManager.prefix + "&cBow(s) were removed from your inventory due to duel settings"));
    }
}
