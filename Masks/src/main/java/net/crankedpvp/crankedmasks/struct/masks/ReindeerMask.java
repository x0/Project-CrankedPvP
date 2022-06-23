package net.crankedpvp.crankedmasks.struct.masks;

import net.crankedpvp.crankedmasks.struct.Mask;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class ReindeerMask extends Mask {
    @Override
    public void onEquip(Player player) {
        player.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, Integer.MAX_VALUE, 3));
    }
}
