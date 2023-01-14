package net.crankedpvp.staritems.staritems;

import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.staritems.struct.ArmorType;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.Arrays;
import java.util.List;

public class BlurredSoaker extends StarItem {
    @Override
    public String getName() {
        return "Blurred Soaker";
    }

    @Override
    public Material getHeldMaterial() {
        return Material.SPONGE;
    }

    @Override
    public Material getVisualMaterial() {
        return Material.SPONGE;
    }

    @Override
    public short getData() {
        return 1;
    }

    @Override
    public String getDisplayName() {
        return "&b&lBlurred Soaker";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&fControl the power of this infinitely",
                "&fsoaking sponge and conquer with it.",
                ""
        );
    }

    @Override
    public List<String> getAbilities() {
        return Arrays.asList(
                "+15% Damage while in water",
                "Immune to new debuffs while in water"
        );
    }

    @Override
    public ArmorType getArmorType() {
        return ArmorType.HELMET;
    }

    public void onOutgoingDamage(Player attacker, Entity victim, EntityDamageByEntityEvent event) {
        if (victim instanceof Player) {
            if(attacker.getLocation().getBlock().isLiquid())
                super.getDamageHandler().increaseDamage(15, event, "BlurredSoaker");
        }
    }

    public void onEquip(Player player) {
        PotionEffectUtils.bless(player);
    }

}
