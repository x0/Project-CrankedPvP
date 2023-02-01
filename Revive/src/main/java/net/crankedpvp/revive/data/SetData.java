package net.crankedpvp.revive.data;

import lombok.Getter;
import net.crankedpvp.crankedarmor.CrankedArmorAPI;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedmasks.CrankedMasksAPI;
import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.staritems.StarItemsAPI;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.entity.Player;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Getter
public class SetData implements Serializable {
    /*
    private List<Mask> masks;
    private List<StarItem> starItems;
    private ArmorSet armorSet;
    private Set<Enchantment> armorEnchantments;

     */

    private List<String> masks;
    private List<String> starItems;
    private String armorSet;
    private int armorEnchantments;

    public SetData() {}

    public void buildSetDataFromPlayer(Player player) {
        /*&
        this.armorEnchantments = CrankedEnchantsAPI.getEnchantments(player);
        if(!ItemUtils.isAirOrNull(player.getInventory().getHelmet())) this.masks = CrankedMasksAPI.getMasksOnItem(player.getInventory().getHelmet());
        this.armorSet = CrankedArmorAPI.getCurrentArmorSet(player);
        this.starItems = StarItemsAPI.getStarItemFromCache(player);

         */

        this.armorEnchantments = (CrankedEnchantsAPI.getEnchantments(player) == null || CrankedEnchantsAPI.getEnchantments(player).isEmpty()) ? 0 : CrankedEnchantsAPI.getEnchantments(player).size();
        if(!ItemUtils.isAirOrNull(player.getInventory().getHelmet())) {
            List<Mask> masks = CrankedMasksAPI.getMasksOnItem(player.getInventory().getHelmet());
            this.masks = (masks == null || masks.isEmpty()) ? new ArrayList<>() : CrankedMasksAPI.getMasksOnItem(player.getInventory().getHelmet()).stream().map(Mask::getName).collect(Collectors.toList());
        }
        this.armorSet = (CrankedArmorAPI.getCurrentArmorSet(player) == null) ? "none" : CrankedArmorAPI.getCurrentArmorSet(player).getName();
        this.starItems = (StarItemsAPI.getStarItemFromCache(player) == null || StarItemsAPI.getStarItemFromCache(player).isEmpty()) ? new ArrayList<>() : StarItemsAPI.getStarItemFromCache(player).stream().map(StarItem::getName).collect(Collectors.toList());
    }

}
