package net.crankedpvp.staritems.staritems;

import net.crankedpvp.crankedmasks.CrankedMasksAPI;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import net.crankedpvp.crankedutils.utils.PVPUtils;
import net.crankedpvp.crankedutils.utils.Pair;
import net.crankedpvp.staritems.cooldowns.DirtyBombCooldown;
import net.crankedpvp.staritems.struct.ArmorType;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Bukkit;
import org.bukkit.Effect;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityExplodeEvent;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

public class Nitro extends StarItem implements Listener {

    private List<Pair<UUID, Player>> allowedUUIDs = new ArrayList<>();

    private int radiusAffected = 5;

    private double chance = 0.02;

    private int cooldown = 90;

    @Override
    public String getName() {
        return "Nitro";
    }

    @Override
    public Material getHeldMaterial() {
        return Material.TNT;
    }

    @Override
    public Material getVisualMaterial() {
        return Material.TNT;
    }

    @Override
    public short getData() {
        return 0;
    }

    @Override
    public String getDisplayName() {
        return "&c&lN&4&lI&c&lT&4&lR&c&lO";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&fBecome one with the destruction and display",
                "&fsuperb amount of blasting powder.",
                ""
        );
    }

    @Override
    public List<String> getAbilities() {
        return Arrays.asList(
                "Immune to Divine Immolation cooldown",
                "Tactical Nuke ability",
                "-50% Soul Gem Usage"
        );
    }

    @Override
    public ArmorType getArmorType() {
        return ArmorType.HELMET;
    }

    @Override
    public void onOutgoingDamage(Player attacker, Entity victim, EntityDamageByEntityEvent event) {
        if(victim instanceof Player) {
            if(Math.random() > this.chance) return;
            if(CooldownUtils.isCooldownActive((Player) victim, "Nitro")) return;
            this.procAbility(attacker, (Player) victim);
            CooldownUtils.registerCooldown((Player) victim, new DirtyBombCooldown("Nitro", this.cooldown));
        }
    }

    public void procAbility(Player procer, Player victim) {
        Location playerLoc = victim.getLocation();
        for (int i = 0; i < 7; i++) {
            Location tntLoc = playerLoc.clone().add(Math.random() * 15 - 5, 15, Math.random() * 15 - 5);
            TNTPrimed tnt = playerLoc.getWorld().spawn(tntLoc, TNTPrimed.class);
            tnt.setFuseTicks(30);
            tnt.setIsIncendiary(true);
            tnt.getWorld().playEffect(tntLoc, Effect.STEP_SOUND, Material.TNT);
            this.allowedUUIDs.add(new Pair<>(tnt.getUniqueId(), procer));
        }
    }

    @EventHandler
    public void onExplosion(EntityExplodeEvent event) {
        if (!(event.getEntity() instanceof TNTPrimed)) return;
        for(Pair<UUID, Player> allowedUUID : new ArrayList<>(this.allowedUUIDs)) {
            if(allowedUUID.getLeft().equals(event.getEntity().getUniqueId())) {
                event.blockList().clear();
                for (Player player : event.getEntity().getWorld().getPlayers()) {
                    if(!PVPUtils.canPvPInRegion(player)) continue;
                    if(CrankedMasksAPI.hasMaskEquipped(player, "panther")) continue;
                    if (player.getLocation().distance(event.getEntity().getLocation()) > this.radiusAffected) continue;
                    if(player.getUniqueId().equals(allowedUUID.getRight().getUniqueId())) continue;
                    player.damage(5);
                }
            }
            this.allowedUUIDs.remove(allowedUUID);
        }
    }


}
