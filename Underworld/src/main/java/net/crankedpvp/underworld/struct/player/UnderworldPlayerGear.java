package net.crankedpvp.underworld.struct.player;

import lombok.Setter;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawnerTier;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemFlag;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Setter
public class UnderworldPlayerGear {

    private final Map<GearType, EnchantsAndLevels> gearItems;

    private static final Map<WaveSpawnerTier, Color> gearColor;

    static {
        gearColor = new HashMap<>();
        gearColor.put(WaveSpawnerTier.TIER_I, Color.GRAY);
        gearColor.put(WaveSpawnerTier.TIER_II, Color.LIME);
        gearColor.put(WaveSpawnerTier.TIER_III, Color.AQUA);
        gearColor.put(WaveSpawnerTier.TIER_IV, Color.YELLOW);
        gearColor.put(WaveSpawnerTier.TIER_V, Color.RED);
        gearColor.put(WaveSpawnerTier.TIER_VI, Color.fromRGB(139, 0, 0));
    }
    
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

    public EnchantedItemBuilder getItem(WaveSpawnerTier waveSpawnerTier, GearType gearType, Material material) {
        Enchantment enchantment = gearType == GearType.SWORD ? Enchantment.DAMAGE_ALL : Enchantment.PROTECTION_ENVIRONMENTAL;

        String enchantLore = gearType == GearType.SWORD ? "Sharpness V" : "Protection IV";

        ItemBuilder itemBuilder = new ItemBuilder(material).setName("&c&lUnderworld " + gearType.getFormatedName())
                .addLore(
                    "&7" + enchantLore,
                    "&7Unbreaking III",
                    "",
                    "&7&oMythical gear that was discovered by",
                    "&7&oancient travellers exploring the &7&ounderworld.",
                    "&7&oIt can be imbued with magical enchantments",
                    "&7&oto help kill these corrupted creatures.",
                    "",
                    "&c&lUnderworld Effects",
                    " &c• &fDeal +15% damage to underworld mobs",
                    " &c• &fUnderworld mobs deal 10% less damage to you",
                    " &c• &f-10% Draculas Lifesteal Cooldown"

                )
                .setUnbreakable(true)
                .addItemFlag(ItemFlag.HIDE_UNBREAKABLE)
                .addItemFlag(ItemFlag.HIDE_PLACED_ON)
                .addItemFlag(ItemFlag.HIDE_ATTRIBUTES)
                .addItemFlag(ItemFlag.HIDE_DESTROYS)
                .addItemFlag(ItemFlag.HIDE_ENCHANTS)
                .addEnchantment(enchantment, 5)
                .colorize();

        if (gearType != GearType.SWORD) {
            itemBuilder.setLeatherArmorColor(gearColor.get(waveSpawnerTier));
        }

        return new EnchantedItemBuilder(itemBuilder.build()).addEnchantments(getEnchantsAndLevels(gearType).getEnchantsAndLevelsMap());
    }
}
