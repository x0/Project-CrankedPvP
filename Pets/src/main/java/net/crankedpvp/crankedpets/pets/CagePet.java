package net.crankedpvp.crankedpets.pets;

import com.avaje.ebean.validation.NotNull;
import com.massivecraft.factions.Faction;
import com.massivecraft.factions.perms.Relation;
import net.crankedpvp.crankedpets.CrankedPets;
import net.crankedpvp.crankedpets.CrankedPetsAPI;
import net.crankedpvp.crankedpets.struct.Pet;
import net.crankedpvp.crankedpets.struct.annotations.ConfigValue;
import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.DamageHandler;
import net.crankedpvp.crankedutils.utils.FactionUtils;
import net.crankedpvp.crankedutils.utils.WorldGuardUtils;
import org.bukkit.*;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitScheduler;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CagePet extends Pet {

    private final  List<Location> locations = new ArrayList<>();
    private final DamageHandler damageHandler = CrankedUtils.getInstance().getDamageHandler();
    @ConfigValue
    private final int cageDuration = 7;

    @ConfigValue
    private final int cooldown = 900;


    @Override
    public String getName() {
        return "Cage";
    }

    @Override
    public String getDisplayName() {
        return "&e&lCage Pet";
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDhlNjUyNTM4NWY3NDgzMjJlZWNjNDE2ODliNjkwYWExZWJiYjIxNzJlYzJjNGEyZWFjMTRmMjJkOTRlZTNiYSJ9fX0=";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&7Summons a dimensional",
                "&7cage for 7 seconds."
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&7&oA dangerous pet created",
                "&7&oby prisoners that",
                "&7&oescaped from the metal cages."
        );
    }

    @Override
    public boolean isActivePet() {
        return true;
    }


    @Override
    public int getCooldownInSeconds() {
        return cooldown;
    }

    @Override
    public void procAbility(Player player) {
        CrankedPetsAPI.enterCooldown(player);
        Faction faction = FactionUtils.getFaction(player);
        Player target = null;
        for (Entity other : player.getNearbyEntities(6.0D, 6.0D, 6.0D)) {
            if (other instanceof Player) {
                Player nearPlayer = (Player) other;
                if (!WorldGuardUtils.canPvPInRegion(nearPlayer.getLocation())) {
                    continue;
                }
                if (!player.canSee(nearPlayer)) {
                    continue;
                }
                if (nearPlayer.getGameMode() == GameMode.CREATIVE) {
                    continue;
                }
                Faction nearFac = FactionUtils.getFaction(nearPlayer);
                Relation rel = nearFac.getRelationTo( faction);
                if (rel.isAlly() || rel.isTruce()) {
                    continue;
                }
                if (rel.isMember()) {
                    continue;
                }
                double distance = 6.9D;
                if (player.getLocation().distance(other.getLocation()) < distance) {
                    target = nearPlayer;
                    break;
                }
            }
        }

        if (target == null) {
            player.sendMessage(CC.translate("&c&lPET: &cNo nearby target found!"));
            return;
        }

        player.playSound(player.getLocation(), Sound.DIG_SNOW, 1.1F, 3.0F);
        player.playSound(player.getLocation(), Sound.WITHER_SHOOT, 1.1F, 3.0F);

        player.sendMessage("");
        player.sendMessage(CC.translate("&a&l*** CAGE PET [&f" + target.getName() + "&a&l] - CAGED! **"));
        player.sendMessage("");

        target.sendMessage("");
        target.sendMessage(CC.translate("&a&l*** " + player.getName() + "&a&l's CAGE PET [&f" + cageDuration + "s&a&l] - CAGE! **"));
        target.sendMessage("");

        cagePlayer(target);
    }

    @Override
    public void passiveAbility(Player player) {

    }

    public void cagePlayer(Player affected) {
        final List<Location> list = new ArrayList<Location>();
        final BukkitScheduler scheduler = Bukkit.getScheduler();
        final Location baseLocation = affected.getLocation();
        list.addAll(setInside(baseLocation.clone().add(0.0, -1.0, 0.0), Material.OBSIDIAN));
        list.addAll(setInside(baseLocation.clone().add(0.0, 3.0, 0.0), Material.OBSIDIAN));
        list.addAll(setOutside(baseLocation.clone().add(0.0, -1.0, 0.0), Material.OBSIDIAN));
        list.addAll(setOutside(baseLocation.clone().add(0.0, 3.0, 0.0), Material.OBSIDIAN));
        list.addAll(setOutside(baseLocation.clone().add(0.0, 0.0, 0.0), Material.IRON_FENCE));
        list.addAll(setOutside(baseLocation.clone().add(0.0, 1.0, 0.0), Material.IRON_FENCE));
        list.addAll(setOutside(baseLocation.clone().add(0.0, 2.0, 0.0), Material.IRON_FENCE));
        locations.addAll(list);
        scheduler.scheduleSyncDelayedTask(CrankedPets.getInstance(), (Runnable)new BukkitRunnable() {
            int count = 0;
            public void run() {
                if (this.count >= 6) {
                    removeBlocks(list);
                    this.cancel();
                }
                if (!affected.isDead() && WorldGuardUtils.canPvPInRegion(affected.getLocation())) {
                    final int dmg = 2;
                    damageHandler.damage(affected, dmg, "CagePetTicks");
                }
                if (affected.getHealth() <= 0.0 || affected.isDead()) {
                    removeBlocks(list);
                    this.cancel();
                }
                ++this.count;
            }
        }.runTaskTimer(CrankedPets.getInstance(), 20L, 20L));
    }

    private static List<Location> setInside(Location baseLocation, Material material) {
        List<Location> locs = new ArrayList<>(Arrays.asList(baseLocation, baseLocation

                .clone().add(-1.0D, 0.0D, 0.0D), baseLocation
                .clone().add(0.0D, 0.0D, 1.0D), baseLocation
                .clone().add(-1.0D, 0.0D, 1.0D)));
        return setWithLocations(material, locs);
    }

    private List<Location> setOutside(Location baseLocation, Material material) {
        List<Location> locs = new ArrayList<>(Arrays.asList(baseLocation
                        .clone().add(0.0D, 0.0D, -1.0D), baseLocation
                        .clone().add(1.0D, 0.0D, 0.0D), baseLocation
                        .clone().add(1.0D, 0.0D, -1.0D), baseLocation
                        .clone().add(1.0D, 0.0D, 1.0D), baseLocation
                        .clone().add(1.0D, 0.0D, 2.0D), baseLocation
                        .clone().add(0.0D, 0.0D, 2.0D), baseLocation
                        .clone().add(-1.0D, 0.0D, 2.0D), baseLocation
                        .clone().add(-2.0D, 0.0D, 2.0D), baseLocation
                        .clone().add(-2.0D, 0.0D, 0.0D), baseLocation
                        .clone().add(-2.0D, 0.0D, 1.0D),
                baseLocation
                        .clone().add(-2.0D, 0.0D, -1.0D), baseLocation
                        .clone().add(-1.0D, 0.0D, -1.0D)));
        return setWithLocations(material, locs);
    }

    public  void removeBlocks(List<Location> list) {
        for (Location location : list) {
            Block block = location.getBlock();
            if (block != null) {
                block.setType(Material.AIR);
                locations.remove(location);
                location.getBlock().removeMetadata("cage", CrankedPets.getInstance());
            }
        }
    }

    @NotNull
    private static List<Location> setWithLocations(Material material, List<Location> locs) {
        List<Location> filteredLocations = new ArrayList<>();
        for (Location loc : locs) {
            if (loc.getBlock().getType() == Material.AIR) {
                filteredLocations.add(loc);
                loc.getBlock().setType(material);
                loc.getBlock().setMetadata("cage", new FixedMetadataValue(CrankedPets.getInstance(), "cage"));
            }
        }
        return filteredLocations;
    }

    @Override
    public void disablePassiveAbility(Player player) {
    }
}
