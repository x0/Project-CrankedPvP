package net.crankedpvp.shop.handlers;

import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.shop.ShopPlugin;

import net.crankedpvp.shop.nbt.NBTApi;
import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.*;
import java.util.stream.Collectors;

public class ShopHandler {

    // String category, ShopItem material
    private static HashMap<String, List<ShopItem>> items = new HashMap<>();

    // String category, String invName
    private static HashMap<String, String> shopNames = new HashMap<>();

    // int slot, String itemName
    private static HashMap<Integer, String> mainMenu = new HashMap<>();

    public ShopHandler(JavaPlugin instance) {
        FileConfiguration fc = ShopPlugin.getShopsFile().getFc();
        for(String shop : fc.getConfigurationSection("shops").getKeys(false)) {
            String invName = ShopPlugin.color(fc.getString("shops."+shop+".name"));
            shopNames.put(shop, invName);

            List<ShopItem> itemsList = new ArrayList<>();
            for (String item : fc.getConfigurationSection("shops." + shop + ".items").getKeys(false)) {
                String path = "shops."+shop+".items."+item;

                boolean command = !fc.getString(path+".type").equalsIgnoreCase("item");
                boolean spawner = fc.getBoolean(path+".item.spawner");
                String mt = fc.getString(path+".item.material");

                if(spawner) {
                    mt = "MOB_SPAWNER";
                }

                Material m = Material.matchMaterial(mt);

                int damage = fc.getInt(path+".item.damage");
                int quantity = fc.getInt(path+".item.quantity");

                double sellPrice = fc.getDouble(path+".sellPrice")/quantity;
                double buyPrice = fc.getDouble(path+".buyPrice")/quantity;

                String name = fc.getString(path+".item.name");
                if(name != null) {
                    name = ShopPlugin.color(name);
                }

                List<String> lore = new ArrayList<>();
                if(fc.contains(path+".item.lore")) {
                    for(String line : fc.getStringList(path+".item.lore")) {
                        lore.add(ShopPlugin.color(line));
                    }
                }
                ShopItem shopItem = new ShopItem(m, damage, command, path, buyPrice, sellPrice, quantity, name,
                        !command ? null : fc.getStringList(path+".commands").get(0), !spawner ? null : fc.getString(path+".item.mob"), lore);
                itemsList.add(shopItem);
            }
            items.put(shop, itemsList);
        }

        for(String item : instance.getConfig().getConfigurationSection("shopMenuItems").getKeys(false)) {
            mainMenu.put(instance.getConfig().getInt("shopMenuItems."+item+".slot"), item);
        }
    }

    public String getShopNameByInvName(String input) {
        for(Map.Entry<String, String> names : shopNames.entrySet()) {
            if(!names.getValue().equalsIgnoreCase(input))
                continue;

            return names.getKey();
        }
        return null;
    }

    public double getSellPrice(ItemStack item) {
        if(item == null)
            return 0;

        if(item.hasItemMeta()) {
            ItemMeta im = item.getItemMeta();
            if(im.hasLore()) {
                return 0;
            }

            if(im.hasDisplayName())
                return 0;

            if(im.hasEnchants())
                return 0;
        }

        Material m = item.getType();
        short dur = item.getDurability();

        if(m.equals(Material.MOB_SPAWNER))
            return 0;

        for(Map.Entry<String, List<ShopItem>> entry : items.entrySet()) {
            for(ShopItem si : entry.getValue()) {
                if(
                        si.getMaterial().equals(m) &&
                        si.getDamage() == dur &&
                        !si.isCommand() &&
                        si.getSpawner() == null
                ) {
                    return si.getSellPrice();
                }
            }
        }
        return 0;
    }
    
    public double getBuyPrice(ItemStack item) {
        if(item == null)
            return 0;
        
        if(item.hasItemMeta()) {
            ItemMeta im = item.getItemMeta();
            if(im.hasLore()) {
                return 0;
            }
            
            if(im.hasDisplayName())
                return 0;
            
            if(im.hasEnchants())
                return 0;
        }
        
        Material m = item.getType();
        short dur = item.getDurability();
        
        if(m.equals(Material.MOB_SPAWNER))
            return 0;
        
        for(Map.Entry<String, List<ShopItem>> entry : items.entrySet()) {
            for(ShopItem si : entry.getValue()) {
                if(
                        si.getMaterial().equals(m) &&
                                si.getDamage() == dur &&
                                !si.isCommand() &&
                                si.getSpawner() == null
                ) {
                    return si.getBuyPrice();
                }
            }
        }
        return 0;
    }

    public String getInvNameByShop(String input) {
        return shopNames.get(input);
    }

    public List<ShopItem> getItems(String shop) {
        return items.get(shop);
    }

    public ShopItem getShopItem(Material m, int damage, String shop, String spawner, String cmd) {
        for(ShopItem si : getItems(shop).stream().filter(s->m.equals(s.getMaterial())).collect(Collectors.toList())) {
            if(si.getMaterial().equals(m) && si.getDamage() == damage) {
                if(spawner != null) {
                    if(spawner.equalsIgnoreCase(si.getSpawner())) {
                        return si;
                    } else {
                        continue;
                    }
                }
                if(cmd != null) {
                    if(cmd.equalsIgnoreCase(si.getCmd())) {
                        return si;
                    } else {
                        continue;
                    }
                }
                return si;
            }
        }

        return null;
    }

    public String getItemName(int slot) {
        return mainMenu.get(slot);
    }

    public String getItemName(ItemStack i) {
        if (ItemUtils.isAirOrNull(i)) return "none";
        return NBTApi.getKey(i, "menu");
    }
}
