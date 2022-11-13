package net.crankedpvp.staritems.staritems;

import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.Arrays;
import java.util.List;

public class DeterioratedGolem extends StarItem {
    @Override
    public String getName() {
        return "Deteriorated Golem";
    }

    @Override
    public Material getMaterial() {
        return Material.IRON_BLOCK;
    }

    @Override
    public short getData() {
        return 0;
    }

    @Override
    public String getDisplayName() {
        return "&7&lDeteriorated Golem";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&fThe golem is a piece of art.",
                "&fHowever its strengths are never",
                "&fto be undermined..",
                ""
        );
    }

    @Override
    public List<String> getAbilities() {
        return Arrays.asList(
                "-15% Incoming damage from enemy players",
                "Negative potion effects have a chance to heal you"
        );
    }

    @Override
    public void onIncomingDamage(Player victim, Entity attacker, EntityDamageByEntityEvent event) {
        if(attacker instanceof Player) {
            super.getDamageHandler().reduceDamage(15, event, this.getName());
        }
    }
}
