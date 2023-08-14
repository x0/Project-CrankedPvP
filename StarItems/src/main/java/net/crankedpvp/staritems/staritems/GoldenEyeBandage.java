package net.crankedpvp.staritems.staritems;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import net.crankedpvp.staritems.cooldowns.EyeBandageHealCooldown;
import net.crankedpvp.staritems.struct.ArmorType;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.Arrays;
import java.util.List;

public class GoldenEyeBandage extends StarItem {

    @Override
    public String getName() {
        return "Golden Eye Bandage";
    }

    @Override
    public Material getHeldMaterial() {
        return Material.GOLD_PLATE;
    }

    @Override
    public Material getVisualMaterial() {
        return Material.GOLD_PLATE;
    }

    @Override
    public short getData() {
        return 0;
    }

    @Override
    public String getDisplayName() {
        return "&6&lGolden Eye Bandage";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&fWhat is preventing your eye from healing?",
                "&fThis will speed up it's process.",
                ""
        );
    }

    @Override
    public List<String> getAbilities() {
        return Arrays.asList(
                "15% Chance to negate enemy holy white scrolls",
                "Chance to heal +4HP when hit"
        );
    }

    @Override
    public ArmorType getArmorType() {
        return ArmorType.HELMET;
    }

    @Override
    public void onIncomingDamage(Player victim, Entity attacker, EntityDamageByEntityEvent event) {
        if(attacker instanceof Player) {
            if(Math.random() > 0.02) return;
            if (event.isCancelled()) return;
            if(CooldownUtils.isCooldownActive(victim, "eyebandagehealcooldown")) return;
            CooldownUtils.registerCooldown(victim, new EyeBandageHealCooldown("eyebandagehealcooldown", 20));
            super.getDamageHandler().healEntity(victim, 4, "Golden Eye Bandage");
            victim.sendMessage(CC.translate("&6&lEye Bandage &8➥ &eYou have been healed by your eye bandage &7(&a+4HP&7)"));
        }
    }
}
