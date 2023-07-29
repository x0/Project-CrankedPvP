package net.crankedpvp.crankedmasks.masks.cadia;

import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.Arrays;
import java.util.List;

public class PartyMask extends Mask {
    @Override
    public String getName() {
        return "Party";
    }

    @Override
    public String getDisplayName() {
        return CC.translate("&d&lParty Mask");
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZTJmNTYzOGMyMTNlYTJhNWE5NGU2NTk4MTY2YmM0N2VlZWI0MGY1ZGY4NGRhNzBjZDkyMzNjMTgxMmRmMTEwIn19fQ==";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&dAbilities:",
                "&f ● Deal an extra 2.5% more damage",
                "&f ● Enjoy a 5% damage reduction."

                );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&fThere is always time for",
                "&fa party but you should also",
                "&fcreate time for more parties.");
    }

    @Override
    public void onEquip(Player player) {

    }

    @Override
    public void onUnequip(Player player) {

    }

    @Override
    public void onAttacked(Player victim, Entity attacker, EntityDamageByEntityEvent event) {
        if(attacker instanceof Player) {
            super.getDamageHandler().reduceDamage(5, event, this.getName());
        }
    }

    @Override
    public void onAttack(Player attacker, Entity victim, EntityDamageByEntityEvent event) {
        if(victim instanceof Player) {
            super.getDamageHandler().increaseDamage(2.5, event, this.getName());
        }
    }
}
