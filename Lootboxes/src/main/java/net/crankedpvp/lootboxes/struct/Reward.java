package net.crankedpvp.lootboxes.struct;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.bukkit.inventory.ItemStack;

@AllArgsConstructor
@Getter
public class Reward {

    private final ItemStack itemStack;
    private final int chance;
    private final boolean jackpot;

    public boolean isJackpot() {
        return this.jackpot;
    }

}