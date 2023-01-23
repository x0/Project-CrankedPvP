package net.crankedpvp.staritems.staritems;

import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.staritems.struct.ArmorType;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffectType;

import java.util.Arrays;
import java.util.List;

public class ShackledBoots extends StarItem {
    @Override
    public String getName() {
        return "Shackled Boots";
    }

    @Override
    public Material getMaterial() {
        return Material.CHAINMAIL_BOOTS;
    }

    @Override
    public short getData() {
        return 0;
    }

    @Override
    public String getDisplayName() {
        return "&7&lShackled Boots";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&fA pair of prisoners boots which",
                "&fkeeps them from escaping the matrix",
                ""
        );
    }

    @Override
    public List<String> getAbilities() {
        return Arrays.asList("Permanent Speed IV Effect", "Immune to natures wrath", "-6.5% Incoming Damage");
    }

    @Override
    public ArmorType getArmorType() {
        return ArmorType.BOOTS;
    }

    public void onEquip(Player player) {
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.SPEED, 4, "Shackled Boots");
        PotionEffectUtils.bless(player);
    }

    public void onUnequip(Player player) {
        PotionEffectUtils.removePotionEffect(player, "Shackled Boots");
    }

    @Override
    public void onIncomingDamage(Player victim, Entity attacker, EntityDamageByEntityEvent event) {
        if(attacker instanceof Player) {
            super.getDamageHandler().reduceDamage(6.5, event, "Angel Boots");
        }
    }
}
