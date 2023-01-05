package net.crankedpvp.showcase.data;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedutils.utils.TimeUtils;
import org.bukkit.inventory.ItemStack;

import java.io.Serializable;

@Getter
@Setter
@AllArgsConstructor
public class ShowcaseItem implements Serializable {
    private ItemStack item;
    private long time;

}
