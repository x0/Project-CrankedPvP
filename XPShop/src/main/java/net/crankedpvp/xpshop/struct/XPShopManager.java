package net.crankedpvp.xpshop.struct;


import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedutils.utils.*;
import net.crankedpvp.xpshop.language.Language;
import net.crankedpvp.xpshop.utils.ConfigManager;
import net.crankedpvp.crankedutils.utils.serializer.item.ItemStackSerializer;
import net.crankedpvp.xpshop.XPShopPlugin;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;
import java.util.Map;

@Getter
@Setter
public class XPShopManager {

    private Map<ItemStack, Integer> shopItems;
    private final ConfigManager configManager;

    public XPShopManager(XPShopPlugin plugin) {
        this.shopItems = new HashMap<>();
        this.configManager = plugin.getConfigManager();
        load(plugin);
    }

    public int getPurchaseAbleItemsAmount(long balance) {
        int amount = 0;
        for (Integer price : shopItems.values()) {
            if (balance >= price) {
                amount++;
            }
        }
        return amount;
    }

    public void reload(XPShopPlugin plugin) {
        this.shopItems.clear();
        plugin.getConfigManager().getAbstractConfig(ConfigManager.ConfigFile.SHOP).reloadConfig();
        load(plugin);
    }

    public void load(XPShopPlugin plugin) {
        ConfigManager configmanager = plugin.getConfigManager();
        FileConfiguration config = configmanager.getConfig(ConfigManager.ConfigFile.SHOP);
        ConfigurationSection configurationSection = config.getConfigurationSection("shop.items");
        for (String key : configurationSection.getKeys(false)) {
            int price = configurationSection.getInt(key);
            ItemStack item = ItemStackSerializer.deserialize(key);
            this.shopItems.put(item, price);
        }
    }

    public void save(XPShopPlugin plugin) {
        ConfigManager configmanager = plugin.getConfigManager();
        FileConfiguration config = configmanager.getConfig(ConfigManager.ConfigFile.SHOP);
        ConfigurationSection configurationSection = config.getConfigurationSection("shop.items");
        for (Map.Entry<ItemStack, Integer> entry : this.shopItems.entrySet()) {
            double price = entry.getValue();
            ItemStack item = entry.getKey();
            configurationSection.set(ItemStackSerializer.serialize(item), price);
        }

        XPShopPlugin.getInstance().getConfigManager().getAbstractConfig(ConfigManager.ConfigFile.SHOP).saveConfig();
    }

    public void deleteItemStack(ItemStack item) {
        ConfigManager configmanager = XPShopPlugin.getInstance().getConfigManager();
        FileConfiguration config = configmanager.getConfig(ConfigManager.ConfigFile.SHOP);
        ConfigurationSection configurationSection = config.getConfigurationSection("shop.items");
        configurationSection.set(ItemStackSerializer.serialize(item), null);
        XPShopPlugin.getInstance().getConfigManager().getAbstractConfig(ConfigManager.ConfigFile.SHOP).saveConfig();
    }

    public void addItemStack(ItemStack item, double price) {
        ConfigManager configmanager = XPShopPlugin.getInstance().getConfigManager();
        FileConfiguration config = configmanager.getConfig(ConfigManager.ConfigFile.SHOP);
        ConfigurationSection configurationSection = config.getConfigurationSection("shop.items");
        configurationSection.set(ItemStackSerializer.serialize(item), price);
        XPShopPlugin.getInstance().getConfigManager().getAbstractConfig(ConfigManager.ConfigFile.SHOP).saveConfig();
    }

    public void purchaseItem(Player player, ItemStack item, float price) {

        if (LuckpermUtils.getRanks(player).contains("satan")) {
            int discountPercent = this.configManager.getAbstractConfig(ConfigManager.ConfigFile.SETTINGS).getConfig().getInt("satan-discount");
            price = price - (price * discountPercent / 100);
        }

        if (canAfford(player, price)) {
            removeExp(player, price);

            String message = Language.SUCCESSFUL_ITEM_PURCHASE.getMessage().replace("%price%", NumberUtils.formatMoney(price));
            message = message.replace("%itemName%", item.getItemMeta().getDisplayName() == null ? StringUtils.getProperCase(item.getType().name()) : item.getItemMeta().getDisplayName());
            player.sendMessage(message);
            PlayerUtils.giveOrDropProtectedItem(player, item, 60);
        } else {
            double missing = price - player.getExp();
            String message = Language.NOT_ENOUGH_EXP.getMessage().replace("%missing%", NumberUtils.formatMoney(missing));
            message = message.replace("%itemName%", item.getItemMeta().getDisplayName() == null ? StringUtils.getProperCase(item.getType().name()) : item.getItemMeta().getDisplayName());
            player.sendMessage(message);
        }
    }

    public boolean canAfford(Player player, float price) {
        return XPUtils.getTotalExperience(player) >= price;
    }

    public void removeExp(Player player, float price) {
        XPUtils.removeExperience(player, (int) price);
    }
}
