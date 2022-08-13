package net.crankedpvp.adminitems.items;

import net.crankedpvp.adminitems.struct.AdminItem;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffectType;

import java.util.*;

public class ValentinePet extends AdminItem {

    @Override
    public String getName() {
        return "Valentine";
    }

    @Override
    public String getDisplayName() {
        return "&c&lValentine Pet";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&7Gain temporary",
                "&7regeneration effect."
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&7&oA pet that is not scared",
                "&7&oto to spread it's positive",
                "&7&ovibes among it's owners."
        );
    }

    @Override
    public Material getMaterial() {
        return Material.STICK;
    }

    @Override
    public void procAbility(Player player) {
        PotionEffectUtils.addPotionEffectToPlayer(player, PotionEffectType.REGENERATION, 5, 10);

    }
}
