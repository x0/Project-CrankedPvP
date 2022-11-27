package net.crankedpvp.staritems.struct;

import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import lombok.Getter;
import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.utils.DamageHandler;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.staritems.StarItemsPlugin;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

import java.util.List;
import java.util.Locale;

public abstract class StarItem implements Listener {

    @Getter
    private final DamageHandler damageHandler;
    @Getter
    private final StarItemsPlugin starItemsPlugin;

    public StarItem() {
        this.damageHandler = CrankedUtils.instance.getDamageHandler();
        this.starItemsPlugin = StarItemsPlugin.getInstance();
    }


    public abstract String getName();

    public abstract Material getMaterial();

    public abstract short getData();

    public abstract String getDisplayName();

    public abstract List<String> getLore();

    public abstract List<String> getAbilities();

    public abstract List<ArmorType> getArmorTypes();

    public String getID() {
        return this.getName().toLowerCase(Locale.ROOT).replace(" ", "");
    }


    public void onOutgoingDamage(Player attacker, Entity victim, EntityDamageByEntityEvent event) {}

    public void onIncomingDamage(Player victim, Entity attacker, EntityDamageByEntityEvent event) {}

    public void onEquip(Player player) {}

    public void onUnequip(Player player) {}




    public ItemStack buildItem() {
        ItemBuilder itemBuilder = new ItemBuilder(getMaterial(), 1, getData(), getDisplayName());
        itemBuilder.setLore(getLore());
        itemBuilder.addLoreLine("&eAbilities:");
        getAbilities().forEach(ability -> {
            itemBuilder.addLoreLine(" &f• " + ability);
        });
        itemBuilder.addLore("", "&7&oAttach this item to any helmet",
                "&7&oto give it a visual override!",
                "",
                "&7To attach, place this item on a " + getMaterialStringForLore(),
                "&7Once attached, it cannot be removed!");

        NBTItem wrapper = new NBTItem(itemBuilder.colorize().build());
        wrapper.setString("cosmicType", "staritem");
        NBTCompound cosmicData = wrapper.getOrCreateCompound("cosmicData");
        cosmicData.setString("starItemType", this.getID());
        return wrapper.getItem();
    }

    private String getMaterialStringForLore() {
        return getMaterial().name().toUpperCase(Locale.ROOT).equals("BOW") ? "bow" :
                (getMaterial().name().split("_")[1].toUpperCase(Locale.ROOT).equals("LEGGINGS") || getMaterial().name().split("_")[1].toUpperCase(Locale.ROOT).equals("BOOTS"))
                        ? "pair of " +  getMaterial().name().split("_")[1].toLowerCase(Locale.ROOT) :
                        getMaterial().name().split("_")[1].toLowerCase(Locale.ROOT);

    }

    public ItemStack apply(ItemStack itemStack) {
        ItemBuilder clickedItem = new ItemBuilder(itemStack);
        clickedItem.addLore("&f&lSTAR ITEM: " + this.getDisplayName());
        NBTItem clickedItemNBT = new NBTItem(clickedItem.colorize().build());
        clickedItemNBT.setString("starItem", this.getID());
        return clickedItemNBT.getItem();
    }

}
