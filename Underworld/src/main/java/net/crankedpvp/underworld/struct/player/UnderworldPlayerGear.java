package net.crankedpvp.underworld.struct.player;

import lombok.Setter;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemFlag;

import java.util.Collection;
import java.util.HashMap;

@Setter
public class UnderworldPlayerGear {

    private final HashMap<GearType, EnchantsAndLevels> gearItems;
    
    public UnderworldPlayerGear() {
        this.gearItems = new HashMap<>();
        
        this.gearItems.put(GearType.HELMET, new EnchantsAndLevels());
        this.gearItems.put(GearType.CHESTPLATE, new EnchantsAndLevels());
        this.gearItems.put(GearType.LEGGINGS, new EnchantsAndLevels());
        this.gearItems.put(GearType.BOOTS, new EnchantsAndLevels());
        this.gearItems.put(GearType.SWORD, new EnchantsAndLevels());
    }
    
    public EnchantsAndLevels getEnchantsAndLevels(GearType gearType) {
        return this.gearItems.get(gearType);
    }

    public Collection<GearType> getAllGearTypes() {
        return this.gearItems.keySet();
    }

    public EnchantedItemBuilder getItem(GearType gearType, Material material) {
        Enchantment enchantment = gearType == GearType.SWORD ? Enchantment.DAMAGE_ALL : Enchantment.PROTECTION_ENVIRONMENTAL;
        return new EnchantedItemBuilder(new ItemBuilder(material).setName("&c&lUnderworld " + gearType.getFormatedName())
                .addEnchantment(enchantment, 5)
                .addLore(
                        "",
                        "&7This &emythical gear&7 was used by",
                        "&7ancient travellers exploring the &cunderworld&7.",
                        "&7It can be imbued with magical &nenchantments",
                        "&7to help kill these corrupted creatures."
                )
                .setUnbreakable(true)
                .addItemFlag(ItemFlag.HIDE_UNBREAKABLE)
                .colorize()
                .build()
        ).addEnchantments(getEnchantsAndLevels(gearType).getEnchantsAndLevelsMap());
    }
}
