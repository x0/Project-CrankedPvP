package net.crankedpvp.crankedmasks.masks.cadia;


import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.List;

public class SantaMask extends Mask {
    @Override
    public String getName() {
        return "Santa";
    }

    @Override
    public String getDisplayName() {
        return CC.translate("&c&lSanta Mask");
    }

    @Override
    public String getTexture() {
        return "eyJ0aW1lc3RhbXAiOjE1Mzk2ODUyNDc4MjgsInByb2ZpbGVJZCI6ImM3ZmRkYjlhYWRmZDRiZTNiMzI2ZDcwMGRmMjUyZTg4IiwicHJvZmlsZU5hbWUiOiJTYW50YSIsInRleHR1cmVzIjp7IlNLSU4iOnsidXJsIjoiaHR0cDovL3RleHR1cmVzLm1pbmVjcmFmdC5uZXQvdGV4dHVyZS8zZjg2NjgyMWJmYmY1MWMwNWZmNzk4YWYxMDk1NzVhZmZhMThjNzc5MTUxODEwYjUyZTk5YzU0N2MzMzc5ZWI3In19fQ==";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&cAbilities:",
                "&f ● +2 Max Hearts"
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&f\"Better get your milk and cookies out!",
                "&fHo ho ho!\"",
                " &7- &7&oSanta Claus");
    }

    @Override
    public void onEquip(Player player) {
        //PotionEffectUtils.addExtraPotionEffect(player, PotionEffectType.HEALTH_BOOST, 1, "SantaMask");
    }

    @Override
    public void onUnequip(Player player) {
        //PotionEffectUtils.removePotionEffect(player, "SantaMask");
    }
}
