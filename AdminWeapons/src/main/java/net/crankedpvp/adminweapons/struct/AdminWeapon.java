package net.crankedpvp.adminweapons.struct;

import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import lombok.Getter;
import net.crankedpvp.adminweapons.AdminWeaponsPlugin;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.utils.DamageHandler;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

import java.util.List;
import java.util.Locale;

public abstract class AdminWeapon implements Listener {


    @Getter
    private final DamageHandler damageHandler;
    @Getter
    private final AdminWeaponsPlugin adminWeaponsPlugin;

    public AdminWeapon() {
        this.damageHandler = CrankedUtils.instance.getDamageHandler();
        this.adminWeaponsPlugin = AdminWeaponsPlugin.getInstance();
    }


    public abstract String getName();

    public abstract Material getMaterial();

    public abstract String getDisplayName();

    public abstract List<String> getLore();

    public String getID() { return this.getName().toLowerCase(Locale.ROOT).replace(" ", ""); }


    public void onOutgoingDamage(Player attacker, Entity victim, EntityDamageByEntityEvent event) {}
    public void onIncomingDamage(Player victim, Entity attacker, EntityDamageByEntityEvent event) {}


    public ItemStack buildItem() {
        ItemBuilder itemBuilder = new ItemBuilder(getMaterial(), getDisplayName());
        itemBuilder.addLore(getLore());
        itemBuilder.addEnchantment(Enchantment.DAMAGE_ALL, 5);
        itemBuilder.addEnchantment(Enchantment.DURABILITY, 3);
        NBTItem wrapper = new NBTItem(itemBuilder.colorize().build());
        wrapper.setString("cosmicType", "adminWeapon");
        NBTCompound cosmicData = wrapper.getOrCreateCompound("cosmicData");
        cosmicData.setString("adminWeaponType", this.getID());
        ItemStack itemStack = wrapper.getItem();

        if(this instanceof IVanillaEnchantments) itemStack.addUnsafeEnchantments(((IVanillaEnchantments) this).getVanillaEnchantments());
        if(this instanceof ICustomEnchantments) {
            EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(itemStack);
            enchantedItemBuilder.addEnchantments(((ICustomEnchantments) this).getCustomEnchantments());
            enchantedItemBuilder.sortEnchantLore();
            enchantedItemBuilder.setProtected(true);
            itemStack = enchantedItemBuilder.build();
        }
        return itemStack;
    }


}
