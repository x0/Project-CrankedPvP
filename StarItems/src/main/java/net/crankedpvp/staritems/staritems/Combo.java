package net.crankedpvp.staritems.staritems;

import net.crankedpvp.staritems.struct.ArmorType;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.Arrays;
import java.util.List;

public class Combo extends StarItem {
    @Override
    public String getName() {
        return "Combo";
    }

    @Override
    public Material getHeldMaterial() {
        return Material.RAW_FISH;
    }

    @Override
    public Material getVisualMaterial() {
        return Material.GOLD_BLOCK;
    }

    @Override
    public short getData() {
        return 3;
    }

    @Override
    public String getDisplayName() {
        return "&e&lCombo";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&fWe used to like this.. now we do not.",
                "&fThe yellow pufferfish, it needs to go.",
                ""
        );
    }

    @Override
    public List<String> getAbilities() {
        return Arrays.asList(
                "Immune to Titan Pet",
                "Immune to Spider Pet",
                "Rage Enchantment deals +25% more damage",
                "Deal +7.5% more damage to enemies wielding hooks"
        );
    }

    @Override
    public ArmorType getArmorType() {
        return ArmorType.HELMET;
    }

    public void onOutgoingDamage(Player attacker, Entity victim, EntityDamageByEntityEvent event) {
        if (victim instanceof Player) {
            super.getDamageHandler().increaseDamage(7.5, event, "BlurredSoaker");
        }
    }

    public void onEquip(Player player) {
    }

}
