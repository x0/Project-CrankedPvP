package net.crankedpvp.staritems.struct;

import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import lombok.Getter;
import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.utils.CC;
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

    public abstract Material getHeldMaterial();

    public abstract Material getVisualMaterial();

    public abstract short getData();

    public abstract String getDisplayName();

    public abstract List<String> getLore();

    public abstract List<String> getAbilities();

    public abstract ArmorType getArmorType();

    public String getID() {
        return this.getName().toLowerCase(Locale.ROOT).replace(" ", "");
    }


    public void onOutgoingDamage(Player attacker, Entity victim, EntityDamageByEntityEvent event) {}

    public void onIncomingDamage(Player victim, Entity attacker, EntityDamageByEntityEvent event) {}

    public void onEquip(Player player) {}

    public void onUnequip(Player player) {}




    public ItemStack buildItem() {
        ItemBuilder itemBuilder = new ItemBuilder(this.getHeldMaterial(), 1, getData(), getDisplayName());
        itemBuilder.setLore(getLore());
        itemBuilder.addLoreLine("&eAbilities:");
        getAbilities().forEach(ability -> itemBuilder.addLoreLine(" &f• " + ability));
        itemBuilder.addLore("", "&7&oAttach this item to any " + getMaterialStringForLore(),
                "&7&oto give it a visual override!",
                "",
                "&7&oTo attach, place this item on a " + getMaterialStringForLore(),
                "&7&oOnce attached, it cannot be removed!");

        NBTItem wrapper = new NBTItem(itemBuilder.colorize().build());
        wrapper.setString("cosmicType", "staritem");
        wrapper.setString("starItemType", this.getID());
        NBTCompound cosmicData = wrapper.getOrCreateCompound("cosmicData");
        cosmicData.setString("starItemType", this.getID());
        return wrapper.getItem();
    }

    private String getMaterialStringForLore() {
        return this.isWeapon() ? this.getArmorType().name().toLowerCase(Locale.ROOT) : this.isBow() ? "bow" :
                (this.getArmorType() == ArmorType.LEGGINGS || this.getArmorType() == ArmorType.BOOTS)
                        ? "pair of " + this.getArmorType().name().toLowerCase(Locale.ROOT) :
                        this.getArmorType().name().toLowerCase(Locale.ROOT);

    }

    private boolean isBow() {
        return this.getArmorType() == ArmorType.BOW;
    }

    private boolean isWeapon() {
        return (this.getArmorType() == ArmorType.AXE || this.getArmorType() == ArmorType.SWORD || this.getArmorType() == ArmorType.WEAPON);
    }

    public ItemStack apply(ItemStack itemStack) {
        ItemBuilder clickedItem = new ItemBuilder(itemStack);
        clickedItem.addLore("&f&lSTAR ITEM: " + this.getDisplayName());
        NBTItem clickedItemNBT = new NBTItem(clickedItem.colorize().build());
        clickedItemNBT.setString("starItem", this.getID());
        return clickedItemNBT.getItem();
    }

    public ItemStack unapply(ItemStack itemStack) {
        ItemBuilder clickedItem = new ItemBuilder(itemStack);
        clickedItem.removeLoreLine(CC.translate("&f&lSTAR ITEM: " + this.getDisplayName()));
        NBTItem clickedItemNBT = new NBTItem(clickedItem.colorize().build());
        clickedItemNBT.removeKey("starItem");
        return clickedItemNBT.getItem();
    }
}
