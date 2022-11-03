package net.crankedpvp.underworld.struct.gear;

import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.struct.config.ConfigManager;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;

import java.util.*;

public class UnderworldGearManager {

    private final Map<Enchantment, PricesPerLevels> enchantUpgradePrice;
    private final Map<GearType, Set<Enchantment>> typeEnchants;
    private final FileConfiguration config;
    private final EnchantRegister enchantRegister;

    public UnderworldGearManager(UnderworldPlugin plugin) {
        this.enchantUpgradePrice = new HashMap<>();
        this.typeEnchants = new HashMap<>();
        this.config = plugin.getConfigManager().getConfig(ConfigManager.ConfigFile.GEAR_SETTINGS);
        this.enchantRegister = EnchantRegister.getInstance();
    }

    public void reloadPricesAndTypes() {
        this.clearPricesAndTypes();
        this.initialisePricesAndTypes();
    }

    public Set<Enchantment> getEnchantsFromType(GearType gearType) {
        return this.typeEnchants.get(gearType);
    }

    public void initialisePricesAndTypes() {
        ConfigurationSection enchantPricesConfigSection = this.config.getConfigurationSection("enchants");
        for (String enchantmentString : enchantPricesConfigSection.getKeys(false)) {
            PricesPerLevels pricesPerLevels = new PricesPerLevels();
            for (String enchantPriceAndLevel : enchantPricesConfigSection.getStringList(enchantmentString + ".levels")) {
                int level = Integer.parseInt(enchantPriceAndLevel.split(":")[0]);
                int price = Integer.parseInt(enchantPriceAndLevel.split(":")[1]);
                pricesPerLevels.addPrice(level, price);
            }
            Enchantment enchantment = this.enchantRegister.getEnchantmentFromID(enchantmentString);

            this.enchantUpgradePrice.put(enchantment, pricesPerLevels);
            this.addEnchantToArmorType(enchantPricesConfigSection.getStringList(enchantmentString + ".type"), enchantment);
        }
    }

    private void clearPricesAndTypes() {
        this.enchantUpgradePrice.clear();
        this.typeEnchants.clear();
    }

    private void addEnchantToArmorType(List<String> armorType, Enchantment enchantment) {
        for (String armorTypeAsString : armorType) {
            GearType gearType = GearType.valueOf(armorTypeAsString);

            if (!this.typeEnchants.containsKey(gearType)) {
                this.typeEnchants.put(gearType, new HashSet<>());
            }

            this.typeEnchants.get(gearType).add(enchantment);
        }
    }

    public int getPriceForEnchantLevel(String enchantment, int level) {
        return this.enchantUpgradePrice.get(this.enchantRegister.getEnchantmentFromID(enchantment)).getPriceForLevel(level);
    }

    public int getPriceForEnchantLevel(Enchantment enchantment, int level) {
        return this.enchantUpgradePrice.get(enchantment).getPriceForLevel(level);
    }
}
