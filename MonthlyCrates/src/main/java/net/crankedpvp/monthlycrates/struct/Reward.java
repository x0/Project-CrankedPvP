package net.crankedpvp.monthlycrates.struct;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.bukkit.inventory.ItemStack;

@AllArgsConstructor
@Getter
public class Reward {

    private final ItemStack itemStack;
    private final double chance;
    private final LootType lootType;
    private final String getSpecialName;

}