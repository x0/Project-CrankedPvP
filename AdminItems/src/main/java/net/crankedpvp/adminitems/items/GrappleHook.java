package net.crankedpvp.adminitems.items;

import net.crankedpvp.adminitems.cooldowns.AbilityCooldown;
import net.crankedpvp.adminitems.language.Language;
import net.crankedpvp.adminitems.struct.AdminItem;
import net.crankedpvp.adminitems.struct.Fishable;
import net.crankedpvp.adminitems.struct.annotations.ConfigValue;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import org.apache.commons.codec.language.bm.Lang;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerFishEvent;

import java.util.Arrays;
import java.util.List;

public class GrappleHook extends AdminItem implements Fishable {

    @ConfigValue()
    private int cooldown = 10;


    @Override
    public String getName() {
        return "GrappleHook";
    }

    @Override
    public String getDisplayName() {
        return "&b&lGrapple Hook";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&7Grapple yourself across the world",
                "&7and pull other enemies towards you.",
                "&7There is a " + cooldown + " seconds cooldown",
                "&7between every grapple use."
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&7&oEscape from all your problems with",
                "&7&othe grappler hook. Escape from reality.",
                "&7&oand start a new adventure on cranked."
        );
    }

    @Override
    public int getUses() {
        return 50;
    }

    @Override
    public ChatColor getColor() {
        return ChatColor.AQUA;
    }

    @Override
    public Material getMaterial() {
        return Material.FISHING_ROD;
    }

    @Override
    public boolean procOnFishAbility(Player player, PlayerFishEvent e) {
        if (CooldownUtils.isCooldownActive(player, "grappleHook")) {
            player.sendMessage(CC.translate(Language.ADMIN_ITEM_ABILITY_COOLDOWN.getMessage().replace("%time%", CooldownUtils.getFormattedCooldown(player, "grappleHook"))));
            return false;
        }

        if (e.getState() == PlayerFishEvent.State.CAUGHT_ENTITY && e.getCaught() instanceof Player) {
            final Location to = player.getLocation().subtract(e.getCaught().getLocation());
            final double yDiff = Math.abs(to.getY() - e.getCaught().getLocation().getY());
            double distance = player.getLocation().distance(e.getCaught().getLocation());
            distance /= 20.0 + yDiff * 2.0;
            to.getDirection().normalize().multiply(-1);
            to.multiply(distance * -1.0);
            e.getCaught().setVelocity(player.getLocation().toVector());
            CooldownUtils.registerCooldown(player, new AbilityCooldown("grappleHook", cooldown));
            player.sendMessage();
            e.getCaught().sendMessage(CC.translate(Language.GRAPPLED_BY_PLAYER.getMessage().replace("%player%", player.getName())));
            player.sendMessage(CC.translate(Language.GRAPPLED_ENEMY.getMessage().replace("%enemy%", e.getCaught().getName())));
            return true;
        }

        final Location to = player.getLocation().subtract(e.getHook().getLocation());
        final double yDiff = Math.abs(to.getY() - e.getHook().getLocation().getY());
        double distance = player.getLocation().distance(e.getHook().getLocation());
        distance /= 20.0 + yDiff * 2.0;
        to.getDirection().normalize().multiply(-1);
        to.multiply(distance * -1.0);
        player.setVelocity(to.toVector());
        Language.GRAPPLED.send(player);
        CooldownUtils.registerCooldown(player, new AbilityCooldown("grappleHook", cooldown));
        return true;

    }

}


