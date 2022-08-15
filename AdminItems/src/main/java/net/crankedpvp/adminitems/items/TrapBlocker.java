package net.crankedpvp.adminitems.items;

import net.crankedpvp.adminitems.AdminItemsPlugin;
import net.crankedpvp.adminitems.CrankedAdminItemsAPI;
import net.crankedpvp.adminitems.cooldowns.AbilityCooldown;
import net.crankedpvp.adminitems.language.Language;
import net.crankedpvp.adminitems.managers.AdminItemAbilityManager;
import net.crankedpvp.adminitems.struct.AdminItem;
import net.crankedpvp.adminitems.struct.Interactable;
import net.crankedpvp.adminitems.struct.annotations.ConfigValue;
import net.crankedpvp.crankedutils.utils.*;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.player.PlayerInteractEvent;

import java.util.*;

public class TrapBlocker extends AdminItem implements Interactable {

    private AdminItemAbilityManager abilityManager = AdminItemsPlugin.getInstance().getAbilityManager();


    @ConfigValue()
    private int radius = 16;

    @ConfigValue()
    private int time = 10;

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
                "&7Upon use, people in a &f" + radius + "x" + radius + "&7 radius",
                "&7will no longer be able to:",
                "&7open doors, place or break blocks",
                "&7for a duration of &f" + time + "&7 seconds."
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&7&oThose who have been trapped",
                "&7&oin life know how it is to escape",
                "&7&ofrom it's darkest dreams."
        );
    }

    @Override
    public int getUses() {
        return 1;
    }

    @Override
    public ChatColor getColor() {
        return ChatColor.RED;
    }

    @Override
    public Material getMaterial() {
        return Material.STICK;
    }

    public boolean procOnClickAbility(Player player) {
        List<Player> nearbyPlayers = PVPUtils.getNearbyEnemyPlayersExceptPlayer(player, radius);
        List<UUID> trapBlocked = new ArrayList<>();
        for (Player enemy : nearbyPlayers) {
            if (CooldownUtils.isCooldownActive(enemy, "trapBlocker")) {
                String cd = CooldownUtils.getFormattedCooldown(enemy, "trapBlocker");
                String msg = Language.TRAP_BLOCKER_ENEMY_ON_COOLDOWN.getMessage().replace("%time%", cd);
                msg = msg.replace("%enemy%", enemy.getName());
                player.sendMessage(CC.translate(msg));
            } else {
                trapBlocked.add(enemy.getUniqueId());
            }
        }
        if (trapBlocked.isEmpty()) {
            Language.TRAP_BLOCKER_NO_NEARBY.send(player);
            return false;
        }

        StringBuilder listFormatted = new StringBuilder(new StringBuilder());
        for (UUID uuid : trapBlocked) {
            Player enemy = Bukkit.getPlayer(uuid);
            abilityManager.trapBlock(enemy.getUniqueId());
            CooldownUtils.registerCooldown(enemy, new AbilityCooldown("trapBlocker", cooldown));
            String msg = Language.TRAP_BLOCKED_BY.getMessage().replace("%time%", Integer.toString(this.time));
            msg = msg.replace("%enemy%", player.getName());
            enemy.sendMessage(CC.translate(msg));
            listFormatted.append(enemy.getName()).append(", ");
            listFormatted = new StringBuilder(listFormatted.substring(0, listFormatted.length() - 2));

        }

        String msgPlayer = Language.TRAP_BLOCKED.getMessage().replace("%blockedList%", listFormatted.toString());
        msgPlayer = msgPlayer.replace("%amount%", Integer.toString(trapBlocked.size()));
        player.sendMessage(CC.translate(msgPlayer));
        return true;

    }

    @EventHandler
    public void onPlayerInteractWithAdminItem(PlayerInteractEvent event) {
        if (!CrankedAdminItemsAPI.isAdminItem(event.getItem())) return;
        if (CrankedAdminItemsAPI.getAdminItemFromItem(event.getItem()) != AdminItemsPlugin.getInstance().getAdminItemRegister().getAdminItemFromID("TrapBlocker")) return;

        if (event.getItem().getAmount() != 1) {
            Language.USE_STACKED_ADMIN_ITEM.send(event.getPlayer());
            event.getPlayer().playSound(event.getPlayer().getLocation(), Sound.VILLAGER_NO, 10f, 1.1f);
            return;
        }
            if (procOnClickAbility(event.getPlayer())) {
                int uses = CrankedAdminItemsAPI.getUsesFromFromItem(event.getItem());
                if (uses != -1) {
                    if (uses - 1 == 0) {
                        event.getPlayer().setItemInHand(null);
                    } else {
                        event.getPlayer().setItemInHand(CrankedAdminItemsAPI.decreaseUsesFromFromItem(event.getItem()));
                    }
                }
            } else {
                event.getPlayer().playSound(event.getPlayer().getLocation(), Sound.VILLAGER_NO, 10f, 1.1f);
            }
    }

    @EventHandler
    public void onBuild(BlockPlaceEvent event) {
        if (abilityManager.isTrapBlockered(event.getPlayer().getUniqueId())) {
            Language.TRAP_BLOCKER_CANNOT_INTERACT.send(event.getPlayer());
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onBreak(BlockBreakEvent event) {
        if (abilityManager.isTrapBlockered(event.getPlayer().getUniqueId())) {
            Language.TRAP_BLOCKER_CANNOT_INTERACT.send(event.getPlayer());

            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        if (event.getClickedBlock() == null) return;
        if (!event.getClickedBlock().getType().name().endsWith("_DOOR")) return;
        if (abilityManager.isTrapBlockered(event.getPlayer().getUniqueId())) {
            Language.TRAP_BLOCKER_CANNOT_INTERACT.send(event.getPlayer());
            event.setCancelled(true);
        }
    }
}
