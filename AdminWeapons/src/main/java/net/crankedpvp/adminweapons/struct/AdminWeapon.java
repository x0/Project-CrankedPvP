package net.crankedpvp.adminweapons.struct;

import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import lombok.Getter;
import net.crankedpvp.adminweapons.AdminWeaponsPlugin;
import net.crankedpvp.crankedarmor.struct.Weapon;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.modifiers.AttributeModifier;
import net.crankedpvp.crankedutils.modifiers.ModifierType;
import net.crankedpvp.crankedutils.utils.DamageHandler;
import net.crankedpvp.crankedutils.utils.HookUtils;
import net.crankedpvp.crankedutils.utils.Pair;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.holywhitescrolls.HolyWhitescrollAPI;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;

import javax.swing.plaf.TableHeaderUI;
import java.util.Arrays;
import java.util.Collections;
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
        if(this instanceof IArmorSet) {
            IArmorSet iArmorSet = ((IArmorSet) this);
            if(iArmorSet.getArmorSet() != null) {
                if(iArmorSet.getArmorSet() instanceof Weapon) {
                    for(String s : ((Weapon) iArmorSet.getArmorSet()).getWeaponLore()) {
                        itemBuilder.addLoreLine(s);
                    }
                }
            }
        }
        itemBuilder.addLore(getLore());
        //if(this instanceof IHook) itemBuilder.addLore(Arrays.asList("&7A powerful hoe that has the ability", "&7to harness Axe & Sword enchants.", ""));
        itemBuilder.setUnbreakable(true);
        itemBuilder.addItemFlag(ItemFlag.HIDE_ATTRIBUTES).addItemFlag(ItemFlag.HIDE_UNBREAKABLE);
        NBTItem wrapper = new NBTItem(itemBuilder.colorize().build());
        wrapper.setString("cosmicType", "adminWeapon");
        //if(this instanceof IHook) wrapper.setString("hookItem", "hookItem");
        NBTCompound cosmicData = wrapper.getOrCreateCompound("cosmicData");
        cosmicData.setString("adminWeaponType", this.getID());
        ItemStack itemStack = wrapper.getItem();

        if(this instanceof ICustomEnchantments) {
            EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(itemStack);
            enchantedItemBuilder.addEnchantments(((ICustomEnchantments) this).getCustomEnchantments());
            enchantedItemBuilder.sortEnchantLore().addEnchantAmountToName();
            itemStack = enchantedItemBuilder.build();
        }
        if(this instanceof ICustomItems) {
            ICustomItems customItems = (ICustomItems) this;
            EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(itemStack);
            if(customItems.equipWeaponOrb() > 9) {
                enchantedItemBuilder.setSlots(customItems.equipWeaponOrb());
                enchantedItemBuilder.updateSlotsLore(customItems.equipWeaponOrb());
            }
            if(customItems.equipWhiteScroll()) enchantedItemBuilder.setProtected(true);
            itemStack = enchantedItemBuilder.build();
            if(customItems.equipHolyWhiteScroll()) itemStack = HolyWhitescrollAPI.addHolyWhitescrollToItem(itemStack);
        }
        if(this instanceof IHook && getMaterial().name().endsWith("_HOE")) {
            itemStack = HookUtils.applyHookData(itemStack);
            //Pair<ModifierType, Double> modifierTypePair = new Pair<>(ModifierType.ATTACK_DAMAGE, 7D);
            //itemStack = AttributeModifier.applyModifications(itemStack, Collections.singletonList(modifierTypePair));
        }
        if(this instanceof IVanillaEnchantments) itemStack.addUnsafeEnchantments(((IVanillaEnchantments) this).getVanillaEnchantments());
        if(this instanceof IArmorSet) {
            NBTItem nbtItemForArmorSet = new NBTItem(itemStack);
            NBTCompound cosmicDataForArmorSet = nbtItemForArmorSet.getOrCreateCompound("cosmicData");
            cosmicDataForArmorSet.setString("weaponType", this.getID());
            nbtItemForArmorSet.setString("weaponType", this.getID());
            return nbtItemForArmorSet.getItem();
        }
        return itemStack;
    }


}
