package net.crankedpvp.shards.struct;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.bukkit.inventory.ItemStack;

@AllArgsConstructor
@Getter
@Setter
public class ShardTransaction {
    private long amount;
    private long time;
    private ItemStack item;
}
