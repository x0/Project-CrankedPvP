package net.crankedpvp.adminitems.items;

import net.crankedpvp.adminitems.AdminItemsPlugin;
import net.crankedpvp.adminitems.cooldowns.AbilityCooldown;
import net.crankedpvp.adminitems.language.Language;
import net.crankedpvp.adminitems.managers.AdminItemAbilityManager;
import net.crankedpvp.adminitems.struct.AdminItem;
import net.crankedpvp.adminitems.struct.Interactable;
import net.crankedpvp.adminitems.struct.Throwable;
import net.crankedpvp.adminitems.struct.annotations.ConfigValue;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import net.crankedpvp.crankedutils.utils.PVPUtils;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.player.PlayerFishEvent;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

public class SwitcherBall extends AdminItem implements Throwable {

    @ConfigValue()
    private int cooldown = 60;


    @Override
    public String getName() {
        return "TrapBlocker";
    }

    @Override
    public String getDisplayName() {
        return "&c&lTrap Blocker";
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

    @Override
    public boolean procOnProjectileHitAbility(Player player, ProjectileHitEvent e) {
        if (CooldownUtils.isCooldownActive(player, "switcherBall")) {
            player.sendMessage(CC.translate(Language.ADMIN_ITEM_ABILITY_COOLDOWN.getMessage().replace("%time%", CooldownUtils.getFormattedCooldown(player, "switcherBall"))));
            return false;
        }

        Player shooter = (Player) e.getEntity().getShooter();
        Entity shot = e.getEntity();

        if (shot instanceof Player) {
            shot.sendMessage(Language.SWITCHERED_PLAYER.getMessage().replace("%player%", shooter.getName()));
        }

        shooter.teleport(shot.getLocation());
        shooter.sendMessage(Language.SWITCHERED.getMessage().replace("%shot%", shot.getName()));

        CooldownUtils.registerCooldown(player, new AbilityCooldown("switcherBall", cooldown));
        return true;
    }
}
