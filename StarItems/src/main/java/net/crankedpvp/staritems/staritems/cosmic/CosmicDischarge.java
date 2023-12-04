package net.crankedpvp.staritems.staritems.cosmic;

import com.massivecraft.factions.FPlayer;
import com.massivecraft.factions.FPlayers;
import com.massivecraft.factions.perms.Relation;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import net.crankedpvp.crankedutils.utils.PVPUtils;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.staritems.StarItemsPlugin;
import net.crankedpvp.staritems.cooldowns.DirtyBombCooldown;
import net.crankedpvp.staritems.cooldowns.HotPotatoCooldown;
import net.crankedpvp.staritems.struct.ArmorType;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.potion.PotionEffectType;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class CosmicDischarge extends StarItem implements Listener {

    private final List<Player> hotPotatoPlayers = new ArrayList<>();

    @Override
    public String getName() {
        return "Discharge";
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
        return "&4&lD&c&lI&4&lS&c&lC&4&lH&c&lA&4&lR&c&lG&4&lE";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&fA piece of fragile equipment which",
                "&fmay detonate at any given moment.",
                ""
        );
    }

    @Override
    public List<String> getAbilities() {
        return Arrays.asList("Permanent Speed IV effect", "+5% Outgoing Damage", "Hot Potato Ability", "Dirty Bomb Ability");
    }

    @Override
    public ArmorType getArmorType() {
        return ArmorType.HELMET;
    }

    public void onEquip(Player player) {
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.SPEED, 4, "Discharge");
    }

    public void onUnequip(Player player) {
        PotionEffectUtils.removePotionEffect(player, "Discharge");
    }

    @Override
    public void onOutgoingDamage(Player attacker, Entity victim, EntityDamageByEntityEvent event) {
        if(victim instanceof Player) {
            super.getDamageHandler().increaseDamage(5, event, "Discharge");
            if(this.hotPotatoPlayers.contains(attacker)) super.getDamageHandler().increaseDamage(10, event, "HotPotato");
        }
    }

    @Override
    public void onIncomingDamage(Player victim, Entity attacker, EntityDamageByEntityEvent event) {
        if(attacker instanceof Player) {
            if(event.isCancelled() || event.getFinalDamage() <= 0) return;
            tryProcDirtyBombAbility(victim);
            tryProcHotPotatoAbility(victim);
        }
    }

    private void tryProcHotPotatoAbility(Player victim) {
        if(Math.random() > 0.02) return;
        if (CooldownUtils.isCooldownActive(victim, "hotPotatoAbility")) return;
        CooldownUtils.registerCooldown(victim, new HotPotatoCooldown("hotPotatoAbility", 90));
        PotionEffectUtils.addPotionEffect(victim, PotionEffectType.SPEED, 5, "hotPotatoAbility", 5);
        this.hotPotatoPlayers.add(victim);
        Bukkit.getScheduler().runTaskLater(super.getStarItemsPlugin(), () -> this.hotPotatoPlayers.remove(victim), 5 * 20L);
        victim.sendMessage(CC.translate("&c&lDischarge &8➥ &eYour have became a &cHot Potato&e, strike while it lasts."));
    }

    public void tryProcDirtyBombAbility(Player player) {
        if(Math.random() > 0.02) return;
        if (CooldownUtils.isCooldownActive(player, "dirtyBombAbility")) return;
        CooldownUtils.registerCooldown(player, new DirtyBombCooldown("dirtyBombAbility", 120));
        for(int i = 0; i < ThreadLocalRandom.current().nextInt(3, 6); i++) {
            this.spawnExplosion(player, this.getNearbyLocation(player.getLocation(), 10, 8), 2*20);
            //super.getStarItemsPlugin().getServer().getScheduler().runTaskLater(super.getStarItemsPlugin(), () -> this.spawnExplosion(player, this.getNearbyLocation(player.getLocation(), 10, 8), 6), 25L);
        }
    }



    @EventHandler(priority= EventPriority.LOWEST)
    public void onBlockExplode(EntityExplodeEvent event) {
        if (event.getEntity() != null && event.getEntity().hasMetadata("DirtyBombTNT")) {
            event.setYield(0.0f);
            event.blockList().clear();
            if (!PVPUtils.canPvPInRegion(event.getLocation())) return;
            Location loc = event.getLocation();
            loc.getWorld().playSound(loc, Sound.EXPLODE, 1.0f, 1.0f);

            String exploder = event.getEntity().getMetadata("DirtyBombTNT").get(0).asString();
            Player pExploder = Bukkit.getPlayer(exploder);
            FPlayer fp = pExploder != null ? FPlayers.getInstance().getByPlayer(pExploder) : null;
            for (Entity ent : event.getEntity().getNearbyEntities(6, 6, 6)) {
                if(!(ent instanceof Player)) continue;
                if(fp == null) continue;
                if(!fp.getRelationTo(FPlayers.getInstance().getByPlayer((Player) ent)).isAtLeast(Relation.TRUCE)) continue;
                if(!PVPUtils.canPvPInRegion(ent.getLocation())) continue;
                Player loopPlayer = (Player)ent;
                loopPlayer.sendMessage(CC.translate("&c&lDischarge &8➥ &eYou have been struck by a &cDirty Bomb"));
                loopPlayer.setFireTicks(40);
                loopPlayer.damage(8.0);
                loopPlayer.playSound(loopPlayer.getLocation(), Sound.EXPLODE, 1.0F, 1.0F);
                PotionEffectUtils.addPotionEffect(loopPlayer, PotionEffectType.SLOW, 4, "DirtyBomb", 3);
            }
            event.getEntity().remove();
        }
    }

    private void spawnExplosion(Player exploder, Location location, int fuseTicks) {
        if (location.getBlock().getType().isSolid()) {
            return;
        }
        TNTPrimed tnt = (TNTPrimed)location.getWorld().spawnEntity(location, EntityType.PRIMED_TNT);
        tnt.setFuseTicks(fuseTicks);
        tnt.setMetadata("DirtyBombTNT", new FixedMetadataValue(StarItemsPlugin.getInstance(), exploder.getName()));
    }

    private Location getNearbyLocation(Location location, int radius, int y_boost) {
        Random rand = new Random();
        Location rand_loc = location.clone();
        rand_loc.add((rand.nextBoolean() ? 1 : -1) * (rand.nextInt(radius) + 1), 0.0, (rand.nextBoolean() ? 1 : -1) * (rand.nextInt(radius) + 1));
        rand_loc.add(0.5, y_boost, 0.5);
        while ((rand_loc.getBlock().getType() != Material.AIR || rand_loc.getBlock().getLocation().subtract(0.0, 1.0, 0.0).getBlock().getType() != Material.AIR) && rand_loc.getY() < 255.0) {
            rand_loc = rand_loc.add(0.0, 1.0, 0.0);
        }
        return rand_loc;
    }

}
