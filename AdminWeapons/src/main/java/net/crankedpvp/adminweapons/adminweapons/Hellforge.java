package net.crankedpvp.adminweapons.adminweapons;

import net.crankedpvp.adminweapons.struct.AdminWeapon;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.Arrays;
import java.util.List;

public class Hellforge extends AdminWeapon {

    @Override
    public String getName() {
        return "Hellforge";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_AXE;
    }

    @Override
    public String getDisplayName() {
        return "&f&ki&r&4✦&f&ki&r &4&lH&c&lE&4&lL&c&lL&4&lF&c&lO&4&lR&c&lG&4&lE &f&ki&r&4✦&f&ki&r";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "",
                "&4Abilities:",
                " &f• +10% Outgoing damage while submerged in lava",
                " &f• +15% Chance to negate enemy holy white scrolls",
                " &f• Hellforge Erupt Ability",
                "",
                "&4The power of this axe deteriorates all",
                "&4of those around it. It's power is immense.",
                "&4It cannot, and will not, be stopped."
        );
    }

    @Override
    public void onOutgoingDamage(Player attacker, Entity victim, EntityDamageByEntityEvent event) {
        if (victim instanceof Player) {
            if(attacker.getLocation().getBlock().isLiquid())
                super.getDamageHandler().increaseDamage(10, event, this.getName() + " Lava");
        }
    }
}
