package net.crankedpvp.showcase.data;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.bukkit.inventory.ItemStack;

@Getter
@Setter
@AllArgsConstructor
public class ShowcaseItem {
    private ItemStack showcaseItemStack;
    private long showcaseTime;

}
