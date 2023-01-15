package net.crankedpvp.crankedarmor.listeners;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.CrankedArmorAPI;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.Heroic;
import net.crankedpvp.crankedutils.modifiers.ModifierType;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.Pair;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.minecraft.server.v1_8_R3.EnumDifficulty;
import net.minecraft.server.v1_8_R3.ItemArmor;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftItemStack;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.LeatherArmorMeta;

import java.lang.reflect.Field;
import java.util.Objects;

public class HeroicUpgradeListener implements Listener {

    private final CrankedArmor plugin;
    public HeroicUpgradeListener(CrankedArmor plugin) {
        this.plugin = plugin;
    }


    @EventHandler
    public void heroicUpgradeClickCheck(InventoryClickEvent event) {
        if(ItemUtils.isAirOrNull(event.getCurrentItem())) return;
        if(ItemUtils.isAirOrNull(event.getCursor())) return;
        if(!ItemUtils.isArmor(event.getCurrentItem())) return;
        if(!(event.getWhoClicked() instanceof Player)) return;
        if(!CrankedArmorAPI.isHeroicUpgrade(event.getCursor())) return;
        if(!CrankedArmorAPI.isArmorSet(event.getCurrentItem())) return;

        Player player = (Player)event.getWhoClicked();
        ArmorSet armorSet = CrankedArmorAPI.getArmorSetFromItem(event.getCurrentItem());
        if(!Objects.equals(armorSet, CrankedArmorAPI.getArmorSetFromHeroicUpgrade(event.getCursor()))) {
            player.sendMessage(CC.translate("&cThis is the wrong heroic upgrade for this item"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0f, 2.0f);
            return;
        }

        event.setCancelled(true);
        event.setCursor(ItemUtils.decreaseItemStackAmountByOne(event.getCursor()));
        event.setCurrentItem(this.heroify(event.getCurrentItem(), armorSet));
    }

    private ItemStack heroify(ItemStack itemStack, ArmorSet armorSet) {
        if(!(armorSet instanceof Heroic)) return itemStack;
        Material material = itemStack.getType();
        itemStack.setType(Material.getMaterial("LEATHER_" + itemStack.getType().name().split("_")[1]));
        LeatherArmorMeta leatherArmorMeta = (LeatherArmorMeta) itemStack.getItemMeta().clone();
        leatherArmorMeta.setColor(((Heroic) armorSet).getColor());
        leatherArmorMeta.spigot().setUnbreakable(true);
        leatherArmorMeta.addItemFlags(ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ATTRIBUTES);
        itemStack.setItemMeta(leatherArmorMeta);
        Pair<ModifierType, Double> armorPair = new Pair<>(ModifierType.ARMOR, getArmorStrengthFromItem(material));
        Pair<ModifierType, Double> armorToughnessPair = new Pair<>(ModifierType.ARMOR_TOUGHNESS, 2D);
        //itemStack = AttributeModifier.applyModifications(itemStack, Arrays.asList(armorPair, armorToughnessPair));
        NBTItem nbtItem = new NBTItem(itemStack);
        nbtItem.setBoolean("heroic", true);
        return nbtItem.getItem();
    }

    private double getArmorStrengthFromItem(Material material) {
        switch(material) {
            case DIAMOND_HELMET:
                return 3;
            case DIAMOND_CHESTPLATE:
                return 8;
            case DIAMOND_LEGGINGS:
                return 6;
            case DIAMOND_BOOTS:
                return 3;
            default:
                return 0;
        }
    }

}
