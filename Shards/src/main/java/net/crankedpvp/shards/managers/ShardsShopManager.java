package net.crankedpvp.shards.managers;

import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedutils.utils.serializer.item.ItemStackSerializer;
import net.crankedpvp.shards.ShardsPlugin;
import net.crankedpvp.shards.utils.ConfigManager;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;
import java.util.Map;

@Getter
@Setter
public class ShardsShopManager {
    private Map<ItemStack, Double> shopItems;
    public ShardsShopManager(ShardsPlugin plugin) {
        this.shopItems = new HashMap<>();
        this.shopItems.put(new ItemStack(Material.GRASS, 1), 400.0);
        load(plugin);

    }
    public int getPurchaseAbleItemsAmount(long balance) {
        int amount = 0;
        for (Double price : shopItems.values()) {
            if (balance >= price) {
                amount++;
            }
        }
        return amount;
    }
    public void reload(ShardsPlugin plugin) {
        this.shopItems.clear();
        ShardsPlugin.getInstance().getConfigManager().getAbstractConfig(ConfigManager.ConfigFile.SHOP).reloadConfig();
        load(plugin);
    }
    public void load(ShardsPlugin plugin) {
        ConfigManager configmanager = plugin.getConfigManager();
        FileConfiguration config = configmanager.getConfig(ConfigManager.ConfigFile.SHOP);
        ConfigurationSection configurationSection = config.getConfigurationSection("shop.items");
        for (String key : configurationSection.getKeys(false)) {
            double price = configurationSection.getDouble(key);
            ItemStack item = ItemStackSerializer.deserialize(key);
            this.shopItems.put(item, price);
        }
    }
    public void save(ShardsPlugin plugin) {
        ConfigManager configmanager = plugin.getConfigManager();
        FileConfiguration config = configmanager.getConfig(ConfigManager.ConfigFile.SHOP);
        ConfigurationSection configurationSection = config.getConfigurationSection("shop.items");
        for (Map.Entry<ItemStack, Double> entry : this.shopItems.entrySet()) {
            double price = entry.getValue();
            ItemStack item = entry.getKey();
            configurationSection.set(ItemStackSerializer.serialize(item), price);
        }

        ShardsPlugin.getInstance().getConfigManager().getAbstractConfig(ConfigManager.ConfigFile.SHOP).saveConfig();
    }

    public void deleteItemStack(ItemStack item) {
        ConfigManager configmanager = ShardsPlugin.getInstance().getConfigManager();
        FileConfiguration config = configmanager.getConfig(ConfigManager.ConfigFile.SHOP);
        ConfigurationSection configurationSection = config.getConfigurationSection("shop.items");
        configurationSection.set(ItemStackSerializer.serialize(item), null);
        ShardsPlugin.getInstance().getConfigManager().getAbstractConfig(ConfigManager.ConfigFile.SHOP).saveConfig();
    }

    public void addItemStack(ItemStack item, double price) {
        ConfigManager configmanager = ShardsPlugin.getInstance().getConfigManager();
        FileConfiguration config = configmanager.getConfig(ConfigManager.ConfigFile.SHOP);
        ConfigurationSection configurationSection = config.getConfigurationSection("shop.items");
        configurationSection.set(ItemStackSerializer.serialize(item), price);
        ShardsPlugin.getInstance().getConfigManager().getAbstractConfig(ConfigManager.ConfigFile.SHOP).saveConfig();
    }


}
