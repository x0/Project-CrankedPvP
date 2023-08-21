package net.crankedpvp.loottable.struct;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.StringUtils;
import org.bukkit.ChatColor;
import org.bukkit.Material;

@AllArgsConstructor
@Getter
public enum LootTableType {
    KOTH(Material.STICK, ChatColor.LIGHT_PURPLE),
    COMMON_KEY(Material.TRIPWIRE_HOOK,  ChatColor.WHITE),
    RARE_KEY(Material.TRIPWIRE_HOOK,  ChatColor.AQUA),
    LEGENDARY_KEY(Material.TRIPWIRE_HOOK,  ChatColor.GOLD),
    MYTHIC_KEY(Material.TRIPWIRE_HOOK,  ChatColor.YELLOW),
    SEASON_KEY(Material.TRIPWIRE_HOOK,  ChatColor.GOLD),
    UNDERWORLD_TIER_1(Material.CHEST,  ChatColor.GRAY),
    UNDERWORLD_TIER_2(Material.TRAPPED_CHEST,  ChatColor.GREEN),
    UNDERWORLD_TIER_3(Material.ENDER_CHEST,  ChatColor.AQUA),
    UNDERWORLD_TIER_4(Material.ENCHANTMENT_TABLE,  ChatColor.YELLOW),
    UNDERWORLD_TIER_5(Material.ENDER_PORTAL_FRAME,  ChatColor.RED),
    UNDERWORLD_TIER_6(Material.BEACON,  ChatColor.DARK_RED),
    SLOTBOT(Material.PAPER,  ChatColor.AQUA),
    //ENVOY(Material.CHEST,  ChatColor.YELLOW),
    //EVENT(Material.WATCH, ChatColor.GOLD),
    //VOYAGE_TIER_1(Material.ENDER_PORTAL_FRAME,  ChatColor.GRAY),
    //VOYAGE_TIER_2(Material.ENDER_PORTAL_FRAME,  ChatColor.GREEN),
    //VOYAGE_TIER_3(Material.ENDER_PORTAL_FRAME,  ChatColor.AQUA),
    //VOYAGE_TIER_4(Material.ENDER_PORTAL_FRAME,  ChatColor.YELLOW),
    //VOYAGE_TIER_5(Material.ENDER_PORTAL_FRAME,  ChatColor.RED),
    //VOYAGE_TIER_6(Material.ENDER_PORTAL_FRAME,  ChatColor.DARK_RED),
    WARZONE_CHEST(Material.CHEST,  ChatColor.AQUA),
    ;

    public String getFancy() {
        return StringUtils.getProperCase(this.name().replace("_", " "));
    }
    private final Material material;
    private final ChatColor color;


}
