package net.crankedpvp.staritems.staritems;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import net.crankedpvp.crankedutils.utils.Pair;
import net.crankedpvp.staritems.cooldowns.PhoenixAbilityCooldown;
import net.crankedpvp.staritems.struct.ArmorType;
import net.crankedpvp.staritems.struct.Rotating;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.Arrays;
import java.util.List;

public class Chroma extends StarItem implements Rotating {
    @Override
    public String getName() {
        return "Chroma";
    }

    @Override
    public Material getHeldMaterial() {
        return Material.NETHER_STAR;
    }

    @Override
    public Material getVisualMaterial() {
        return Material.STAINED_GLASS;
    }

    @Override
    public short getData() {
        return 0;
    }

    @Override
    public String getDisplayName() {
        return "&c&lC&6&lH&e&lR&a&lO&b&lM&d&lA";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&fTurns your helmet into a Gaming Helmet",
                ""
        );
    }

    @Override
    public List<String> getAbilities() {
        return Arrays.asList(
                "Phoenix Ability",
                "100% Holy White Scroll Negation"
        );
    }

    @Override
    public ArmorType getArmorType() {
        return ArmorType.HELMET;
    }

    @Override
    public void onIncomingDamage(Player victim, Entity attacker, EntityDamageByEntityEvent event) {
        if(attacker instanceof Player) {
            if(victim.getHealth() < 5) {
                if(CooldownUtils.isCooldownActive(victim, "PhoenixAbility")) return;
                CooldownUtils.registerCooldown(victim, new PhoenixAbilityCooldown("PhoenixAbility", 120));
                victim.setHealth(victim.getMaxHealth());
                victim.sendMessage(CC.translate("&c&lC&6&lH&e&lR&a&lO&b&lM&d&lA &8➥ &eYour phoenix ability has &a&lHEALED &eyou to full health"));
                victim.playSound(victim.getLocation(), Sound.GHAST_DEATH, 1.0F, 1.0F);
            }
        }
    }

    @Override
    public List<Pair<Material, Short>> getMaterials() {
        return Arrays.asList(
                new Pair<>(Material.STAINED_GLASS, (short) 11),
                new Pair<>(Material.STAINED_GLASS, (short) 2),
                new Pair<>(Material.STAINED_GLASS, (short) 6),
                new Pair<>(Material.STAINED_GLASS, (short) 14),
                new Pair<>(Material.STAINED_GLASS, (short) 1),
                new Pair<>(Material.STAINED_GLASS, (short) 4),
                new Pair<>(Material.STAINED_GLASS, (short) 5),
                new Pair<>(Material.STAINED_GLASS, (short) 3),
                new Pair<>(Material.STAINED_GLASS, (short) 9)
        );
    }
}
