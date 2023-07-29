package net.crankedpvp.crankedmasks.masks.cadia;

import net.crankedpvp.crankedarmor.CrankedArmorAPI;
import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.Arrays;
import java.util.List;

public class MidasMask extends Mask {
    @Override
    public String getName() {
        return "Midas";
    }

    @Override
    public String getDisplayName() {
        return CC.translate("&6&lMidas Mask");
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvODE4Mzg2YjBlZmE2ZjhjY2Q0OGZjZTg5ZTdkYzU2NGU2YTQ2OTc0YzNhZTU3MjdhYWRmODM3ZDNmZGE2NTk2NCJ9fX0=";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&6Abilities:",
                "&f ● +5% outgoing damage to opponents using heroic weapons",
                "&f ● Ignores Sharpness VI damage from oponents"
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&f\"Shall we turn the Earth to gold? The",
                "&frivers, the mountains, the stars, the",
                "&fmoon, the sky... a universe of gold! - ",
                "&fKing Midas\"",
                " &7- &7&oMidas");
    }

    @Override
    public void onAttack(Player attacker, Entity victim, EntityDamageByEntityEvent event) {
        if(victim instanceof Player) {
            if(CrankedArmorAPI.isWeaponHeroic(((Player) victim).getItemInHand())) {
                super.getDamageHandler().increaseDamage(5, event, this.getName());
            }
        }
    }

    @Override
    public void onEquip(Player player) {

    }

    @Override
    public void onUnequip(Player player) {

    }
}
