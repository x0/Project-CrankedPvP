package net.crankedpvp.adminitems.items;

import com.gmail.filoghost.holographicdisplays.api.Hologram;
import com.gmail.filoghost.holographicdisplays.api.HologramsAPI;
import net.crankedpvp.adminitems.AdminItemsPlugin;
import net.crankedpvp.adminitems.CrankedAdminItemsAPI;
import net.crankedpvp.adminitems.cooldowns.AbilityCooldown;
import net.crankedpvp.adminitems.language.Language;
import net.crankedpvp.adminitems.managers.AdminItemAbilityManager;
import net.crankedpvp.adminitems.struct.AdminItem;
import net.crankedpvp.adminitems.struct.Interactable;
import net.crankedpvp.adminitems.struct.annotations.ConfigValue;
import net.crankedpvp.adminitems.tasks.TimeTravelerTask;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import org.bukkit.*;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerInteractEvent;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class TimeTraveler extends AdminItem implements Interactable {

    private AdminItemAbilityManager abilityManager = AdminItemsPlugin.getInstance().getAbilityManager();

    @ConfigValue()
    private int time = 30;

    @ConfigValue()
    private int cooldown = 120;


    @Override
    public String getName() {
        return "TimeTraveler";
    }

    @Override
    public String getDisplayName() {
        return "&5&lTime Traveler";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&7Upon use, your current location will be",
                "&7saved and after &f" + time +  "&7 seconds you will",
                "&7be teleported back to that location."
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&7&oMany people claim they have seen the",
                "&7&othe past but never seen the future.",
                "&7&oTime Travelers are everywhere and nowhere."
        );
    }

    @Override
    public int getUses() {
        return 1;
    }

    @Override
    public ChatColor getColor() {
        return ChatColor.DARK_PURPLE;
    }

    @Override
    public Material getMaterial() {
        return Material.WATCH;
    }


    @EventHandler
    public void onPlayerInteractWithAdminItem(PlayerInteractEvent event) {
        if (!CrankedAdminItemsAPI.isAdminItem(event.getItem())) return;
        if (CrankedAdminItemsAPI.getAdminItemFromItem(event.getItem()) != AdminItemsPlugin.getInstance().getAdminItemRegister().getAdminItemFromID("TimeTraveler")) return;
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


    public boolean procOnClickAbility(Player player) {
        if (CooldownUtils.isCooldownActive(player, "timeTraveler")) {
            player.sendMessage(CC.translate(Language.ADMIN_ITEM_ABILITY_COOLDOWN.getMessage().replace("%time%", CooldownUtils.getFormattedCooldown(player, "timeTraveler"))));
            return false;
        }

        final Location spawnLocation = player.getLocation();
        CooldownUtils.registerCooldown(player, new AbilityCooldown("timeTraveler", cooldown));
        Hologram hologram = HologramsAPI.createHologram(AdminItemsPlugin.getInstance(), spawnLocation.clone().add(0,0.5,0));
        hologram.appendTextLine(CC.translate("&d&l✰ &5&lTime Travelling &d&l✰"));
        hologram.appendTextLine(CC.translate("&d&l * &fTime: &d" + 0 + "s &fleft"));
        hologram.appendTextLine(CC.translate("&d&l * &fTraveler: &d" + player.getName()));
        player.sendMessage(CC.translate(Language.TIME_TRAVEL_USED.getMessage().replace("%time%", String.valueOf(time))));

        TimeTravelerTask timeTravelerTask = new TimeTravelerTask(this.time, hologram, player, spawnLocation);
        timeTravelerTask.runTaskTimer(AdminItemsPlugin.getInstance(), 0L, 20L);

        abilityManager.getTimeTravellers().put(player.getUniqueId(), timeTravelerTask);


        return true;

    }

    @EventHandler
    public void onDeath(PlayerDeathEvent event) {
        if (abilityManager.getTimeTravellers().containsKey(event.getEntity().getUniqueId())) {
            TimeTravelerTask timeTravelerTask = (TimeTravelerTask) abilityManager.getTimeTravellers().get(event.getEntity().getUniqueId());
            Language.TIME_TRAVEL_DIED.send(event.getEntity());
            timeTravelerTask.getHologram().delete();
            timeTravelerTask.cancel();
            abilityManager.getTimeTravellers().remove(event.getEntity().getUniqueId());
        }
    }

}