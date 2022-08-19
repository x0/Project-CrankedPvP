package net.crankedpvp.loottable.struct;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.StringUtils;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

@AllArgsConstructor
@Getter
public enum LootTableType {
    KOTH(Material.STICK, ChatColor.LIGHT_PURPLE),
    COMMON_KEY(Material.TRIPWIRE_HOOK,  ChatColor.WHITE),
    UNCOMMON_KEY(Material.TRIPWIRE_HOOK,  ChatColor.GREEN),
    RARE_KEY(Material.TRIPWIRE_HOOK,  ChatColor.AQUA),
    MYTHIC_KEY(Material.TRIPWIRE_HOOK,  ChatColor.YELLOW),
    SEASON_KEY(Material.TRIPWIRE_HOOK,  ChatColor.GOLD),
    BOSS_TIER_ONE_DEMON(Material.MONSTER_EGG,  ChatColor.RED),
    ;

    public String getFancy() {
        return StringUtils.getProperCase(this.name()).replace("_", " ");
    }
    private final Material material;
    private final ChatColor color;


}
