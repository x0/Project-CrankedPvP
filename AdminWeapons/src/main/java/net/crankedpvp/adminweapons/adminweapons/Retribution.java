package net.crankedpvp.adminweapons.adminweapons;

import net.crankedpvp.adminweapons.struct.AdminWeapon;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.Arrays;
import java.util.List;

public class Retribution extends AdminWeapon {

    @Override
    public String getName() {
        return "Retribution";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_SWORD;
    }

    @Override
    public String getDisplayName() {
        return "&f&ki&r&4✦&f&ki&r &c&lR&e&le&c&lt&e&lr&c&li&e&lb&c&lu&e&lt&c&li&e&lo&c&ln &f&ki&r&4✦&f&ki&r";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "",
                "&cAbilities:",
                " &f• +5% Outgoing damage to enemy players",
                " &f• +10% Chance to negate enemy holy white scrolls",
                " &f• Tribute Ability",
                "",
                "&cThe punishment you receive from this",
                "&csword is significant. It's vengeance",
                "&cbrings you fear. Be aware.."
        );
    }

    @Override
    public void onOutgoingDamage(Player attacker, Entity victim, EntityDamageByEntityEvent event) {
        if (victim instanceof Player) {
            super.getDamageHandler().increaseDamage(10, event, this.getName());
        }
    }

}
