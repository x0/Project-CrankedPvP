package net.crankedpvp.crankedmasks.masks;


import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SantaMask extends Mask {
    @Override
    public String getName() {
        return "Santa Mask";
    }

    @Override
    public String getDisplayName() {
        return CC.translate("&cSanta Mask");
    }

    @Override
    public String getTexture() {
        return "eyJ0aW1lc3RhbXAiOjE1Mzk2ODUyNDc4MjgsInByb2ZpbGVJZCI6ImM3ZmRkYjlhYWRmZDRiZTNiMzI2ZDcwMGRmMjUyZTg4IiwicHJvZmlsZU5hbWUiOiJTYW50YSIsInRleHR1cmVzIjp7IlNLSU4iOnsidXJsIjoiaHR0cDovL3RleHR1cmVzLm1pbmVjcmFmdC5uZXQvdGV4dHVyZS8zZjg2NjgyMWJmYmY1MWMwNWZmNzk4YWYxMDk1NzVhZmZhMThjNzc5MTUxODEwYjUyZTk5YzU0N2MzMzc5ZWI3In19fQ==";
    }

    @Override
    public List<String> getPerks() {
        return Collections.singletonList("&c+2 Max Hearts");
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList("&7An eerie mask imbued with", "&7Christmas Joy that knows", "&7who is naughty or nice.");
    }

    @Override
    public void onEquip(Player player) {
        if (player.hasPotionEffect(PotionEffectType.HEALTH_BOOST)) {
            player.addPotionEffect(new PotionEffect(PotionEffectType.HEALTH_BOOST, Integer.MAX_VALUE, 0), true);
        }
    }

    @Override
    public void onUnequip(Player player) {
        if (player.hasPotionEffect(PotionEffectType.HEALTH_BOOST)) {
            int amplifier = 0;
            for (PotionEffect effect : player.getActivePotionEffects()) {
                if (effect.getType() == PotionEffectType.HEALTH_BOOST) {
                    amplifier = effect.getAmplifier();
                }
            }
            player.removePotionEffect(PotionEffectType.HEALTH_BOOST);
            if (amplifier != 0) {
                player.addPotionEffect(new PotionEffect(PotionEffectType.HEALTH_BOOST, Integer.MAX_VALUE, amplifier - 1), true);
            }
        }
    }
}
