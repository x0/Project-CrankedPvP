package net.crankedpvp.duels.struct;

import lombok.Getter;
import lombok.Setter;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.UUID;

@Getter @Setter
public class DuelPlayer {

    private UUID playerUUID;
    private boolean dead;

    private ItemStack[] initialInventory;
    private ItemStack helmet;
    private ItemStack chestplate;
    private ItemStack leggings;
    private ItemStack boots;

    private double damageReceived;
    private double damageSent;
    private int hitsReceived;
    private int hitsSent;

    public DuelPlayer(UUID uuid, ItemStack[] initialInventory, ItemStack helmet, ItemStack chestplate, ItemStack leggings, ItemStack boots) {
        this.playerUUID = uuid;
        this.initialInventory = initialInventory;
        this.helmet = helmet;
        this.chestplate = chestplate;
        this.leggings = leggings;
        this.boots = boots;
        this.dead = false;

        this.damageReceived = 0;
        this.damageSent = 0;
        this.hitsReceived = 0;
        this.hitsSent = 0;
    }

    public double getAverageDamage() {
        return damageSent / hitsSent;
    }

    public Player getPlayer() {
        return Bukkit.getPlayer(this.playerUUID);
    }
}
