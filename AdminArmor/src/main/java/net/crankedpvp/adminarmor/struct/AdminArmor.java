package net.crankedpvp.adminarmor.struct;

import lombok.Getter;
import net.crankedpvp.adminarmor.AdminArmorPlugin;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.utils.DamageHandler;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

import java.util.List;
import java.util.Locale;

public abstract class AdminArmor implements Listener {


    @Getter
    private final DamageHandler damageHandler;
    @Getter
    private final AdminArmorPlugin adminArmorPlugin;

    public AdminArmor() {
        this.damageHandler = CrankedUtils.instance.getDamageHandler();
        this.adminArmorPlugin = AdminArmorPlugin.getInstance();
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
        ItemStack itemStack = itemBuilder.colorize().build();
        if(this instanceof CustomSet) {
            itemStack = ((CustomSet)this).getArmorSet().applyData(itemStack);
        }
        ItemBuilder newItemBuilder = new ItemBuilder(itemStack);
        newItemBuilder.addLore(getLore());
        ItemStack newItemStack = newItemBuilder.colorize().build();
        if(this instanceof VanillaEnchantments) newItemStack.addUnsafeEnchantments(((VanillaEnchantments) this).getVanillaEnchantments());
        if(this instanceof CustomEnchantments) newItemStack = this.addCustomEnchantments(newItemStack);
        return newItemStack;
    }

    private ItemStack addCustomEnchantments(ItemStack itemStack) {
        CustomEnchantments customEnchantments = (CustomEnchantments)this;
        EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(itemStack);
        enchantedItemBuilder.addEnchantments(((CustomEnchantments) this).getCustomEnchantments());
        enchantedItemBuilder.sortEnchantLore();
        if(customEnchantments.isWhitescrolled()) enchantedItemBuilder.setProtected(true);
        if(customEnchantments.getArmorOrbLevel() > 9) {
            enchantedItemBuilder.setSlots(customEnchantments.getArmorOrbLevel());
            enchantedItemBuilder.updateSlotsLore(customEnchantments.getArmorOrbLevel());
        }
        return enchantedItemBuilder.build();
    }


}
