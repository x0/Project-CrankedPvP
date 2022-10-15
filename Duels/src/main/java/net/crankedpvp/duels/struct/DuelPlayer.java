package net.crankedpvp.duels.struct;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.bukkit.inventory.ItemStack;

import java.util.UUID;

@Getter @AllArgsConstructor @Setter
public class DuelPlayer {

    private UUID playerUUID;
    private boolean dead;

    private ItemStack[] initialInventory;
    private ItemStack helmet;
    private ItemStack chestplate;
    private ItemStack leggings;
    private ItemStack boots;
}
