package net.crankedpvp.shop;


import lombok.Getter;
import net.crankedpvp.crankedutils.utils.EconomyUtils;
import net.crankedpvp.shop.commands.SellCommand;
import net.crankedpvp.shop.commands.ShopCommand;
import net.crankedpvp.shop.handlers.ShopHandler;
import net.crankedpvp.shop.handlers.ShopsFile;
import net.crankedpvp.shop.listeners.MainMenuClick;
import net.crankedpvp.shop.listeners.ShopClick;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.plugin.java.JavaPlugin;

@Getter
public class ShopPlugin extends JavaPlugin {

    @Getter
    private static ShopPlugin instance;
    @Getter
    private static Economy econ;

    private static ShopsFile shopsFile;
    private static ShopHandler shopHandler;

    @Override
    public void onEnable() {
        instance = this;
        econ = EconomyUtils.getEconomy();
        reloadConfig();

        ShopPlugin.loadStuff();

        this.getCommand("shop").setExecutor(new ShopCommand());
        this.getCommand("sell").setExecutor(new SellCommand());

        Bukkit.getPluginManager().registerEvents(new MainMenuClick(), this);
        Bukkit.getPluginManager().registerEvents(new ShopClick(), this);
    }

    @Override
    public void onDisable() {
        instance = null;
    }

    @Override
    public void reloadConfig() {
        super.reloadConfig();
        saveDefaultConfig();
        getConfig().options().copyDefaults(true);
        saveConfig();
    }

    public static void loadStuff() {
        shopsFile = new ShopsFile(getInstance());
        shopHandler = new ShopHandler(getInstance());
    }


    public static ShopsFile getShopsFile() {
        return shopsFile;
    }

    public static ShopHandler getShopHandler() {
        return shopHandler;
    }

    public static String color(String input) {
        return ChatColor.translateAlternateColorCodes('&', input);
    }
}
