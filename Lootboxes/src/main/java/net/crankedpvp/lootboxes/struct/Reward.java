package net.crankedpvp.lootboxes.struct;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.bukkit.inventory.ItemStack;

@AllArgsConstructor
@Getter
public class Reward {

    private final ItemStack itemStack;
    private final double chance;
    private final boolean jackpot;

    public boolean isJackpot() {
        return this.jackpot;
    }

}