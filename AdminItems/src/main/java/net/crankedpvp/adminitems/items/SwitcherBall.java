package net.crankedpvp.adminitems.items;

import net.crankedpvp.adminitems.AdminItemsPlugin;
import net.crankedpvp.adminitems.CrankedAdminItemsAPI;
import net.crankedpvp.adminitems.cooldowns.AbilityCooldown;
import net.crankedpvp.adminitems.language.Language;
import net.crankedpvp.adminitems.struct.AdminItem;
import net.crankedpvp.adminitems.struct.annotations.ConfigValue;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

import java.util.*;
import java.util.concurrent.*;

import org.bukkit.inventory.*;
import org.bukkit.event.*;
import org.bukkit.event.entity.*;
import org.bukkit.entity.*;
import org.bukkit.*;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class SwitcherBall extends AdminItem {

    @ConfigValue()
    private int cooldown = 60;

    private List<Player> snowballPlayers = new ArrayList<Player>();


    @Override
    public String getName() {
        return "SwitcherBall";
    }

    @Override
    public String getDisplayName() {
        return "&d&lSwitcher Ball";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&7Upon hit, your location will be switched",
                "&7with the person you hit with the ball.",
                "&7There is a 60 seconds cooldown",
                "&7between every switcher ball use."
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&7&oEver wanted to know how it is",
                "&7&oto step in someone else's shoes?"
        );
    }

    @Override
    public int getUses() {
        return 1;
    }

    @Override
    public ChatColor getColor() {
        return ChatColor.LIGHT_PURPLE;
    }

    @Override
    public Material getMaterial() {
        return Material.SNOW_BALL;
    }


    @EventHandler
    public void onPlayerLaunchEgg(final ProjectileLaunchEvent e) {
        if (!(e.getEntity() instanceof Snowball)) {
            return;
        }
        if (!(e.getEntity().getShooter() instanceof Player)) {
            return;
        }
        final Player shooter = (Player) e.getEntity().getShooter();
        if (!CrankedAdminItemsAPI.isAdminItem(shooter.getItemInHand())) {
            return;
        }

        if (CrankedAdminItemsAPI.getAdminItemFromItem(shooter.getItemInHand()) != AdminItemsPlugin.getInstance().getAdminItemRegister().getAdminItemFromID("SwitcherBall")) {
            return;
        }
        if (CooldownUtils.isCooldownActive(shooter, "switcherBall")) {
            shooter.sendMessage(CC.translate(Language.ADMIN_ITEM_ABILITY_COOLDOWN.getMessage().replace("%time%", CooldownUtils.getFormattedCooldown(shooter, "switcherBall"))));
            e.setCancelled(true);
            return;
        }

        this.snowballPlayers.add(shooter);
        //TODO on cancel give back snowball
    }

    @EventHandler
    public void onPlayerHitBySnowball(EntityDamageByEntityEvent e) {
        if (!(e.getEntity() instanceof Player)) {
            return;
        }
        if (!(e.getDamager() instanceof Snowball)) {
            return;
        }
        final Player hit = (Player) e.getEntity();
        final Entity damager = e.getDamager();
        final Snowball snowball = (Snowball) damager;
        if (!(snowball.getShooter() instanceof Player)) {
            return;
        }
        final Player shooter = (Player) snowball.getShooter();
        if (!this.snowballPlayers.contains(shooter)) {
            return;
        }
        if (shooter == hit) {
            return;
        }
        this.snowballPlayers.remove(shooter);
        final Location loc = shooter.getLocation();
        shooter.teleport(hit);
        hit.teleport(loc);
        shooter.sendMessage(CC.translate(Language.SWITCHERED.getMessage().replace("%shot%", hit.getName())));
        hit.sendMessage(CC.translate(Language.SWITCHERED_BY_PLAYER.getMessage().replace("%player%", shooter.getName())));
        CooldownUtils.registerCooldown(shooter, new AbilityCooldown("switcherBall", cooldown));

    }


}
