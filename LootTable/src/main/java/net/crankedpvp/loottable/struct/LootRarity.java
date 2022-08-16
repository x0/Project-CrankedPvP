package net.crankedpvp.loottable.struct;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.StringUtils;
import org.bukkit.ChatColor;
import org.bukkit.DyeColor;
import org.bukkit.Material;

@AllArgsConstructor
@Getter
public enum LootRarity {
    COMMON(25, DyeColor.GRAY, ChatColor.GRAY),
    UNCOMMON(20, DyeColor.GREEN, ChatColor.GREEN),
    RARE(10,DyeColor.LIGHT_BLUE, ChatColor.AQUA),
    SUPER_RARE(5,DyeColor.PURPLE, ChatColor.DARK_PURPLE),
    GODLY(1,DyeColor.RED, ChatColor.DARK_RED),
    SUPERIOR(0.25,DyeColor.YELLOW, ChatColor.YELLOW),
    ;
    private final double chance;

    public String getFancy() {
        return StringUtils.getProperCase(this.name());
    }
    private final DyeColor dyeColor;
    private final ChatColor color;
}
