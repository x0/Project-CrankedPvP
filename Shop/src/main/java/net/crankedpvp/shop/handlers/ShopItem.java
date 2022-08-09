package net.crankedpvp.shop.handlers;

import org.bukkit.Material;

import java.util.List;

public class ShopItem {

    private Material m;
    private boolean command;

    private int damage;

    private String path;

    private double buyPrice;

    private List<String> lore;
    private double sellPrice;

    private int quantity;

    String name;
    String cmd;
    String spawner;

    public ShopItem(Material material, int damage, boolean command, String path, double buyPrice, double sellPrice, int quanity, String name, String cmd, String spawner, List<String> lore) {
        this.m = material;
        this.damage = damage;
        this.command = command;
        this.path = path;
        this.buyPrice = buyPrice;
        this.sellPrice = sellPrice;
        this.quantity = quanity;
        this.name = name;
        this.cmd = cmd;
        this.spawner = spawner;
        this.lore = lore;
    }

    public String getPath() {
        return path;
    }

    public boolean isCommand() {
        return command;
    }

    public double getBuyPrice() {
        return buyPrice;
    }

    public double getSellPrice() {
        return sellPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public Material getMaterial() {
        return m;
    }

    public int getDamage() {
        return damage;
    }

    public String getName() {
        return name;
    }

    public String getCmd() {
        return cmd;
    }

    public String getSpawner() {
        return spawner;
    }

    public List<String> getLore() {
        return lore;
    }
}
