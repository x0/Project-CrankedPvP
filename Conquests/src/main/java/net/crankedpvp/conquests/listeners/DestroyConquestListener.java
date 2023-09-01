package net.crankedpvp.conquests.listeners;

import com.massivecraft.factions.Faction;
import net.crankedpvp.conquests.ConquestsPlugin;
import net.crankedpvp.conquests.manager.ConquestManager;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.FactionUtils;
import net.crankedpvp.crankedutils.utils.WorldGuardUtils;
import org.bukkit.*;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Firework;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.meta.FireworkMeta;

public class DestroyConquestListener implements Listener {

    private final ConquestsPlugin plugin;
    private final ConquestManager manager;
    public DestroyConquestListener(ConquestsPlugin plugin) {
        this.plugin = plugin;
        this.manager = plugin.getConquestManager();
    }

    @EventHandler
    public void attemptToAttackConquest(PlayerInteractEvent event) {
        if(event.getPlayer() == null) return;
        if(event.getClickedBlock() == null) return;
        final Location location = event.getClickedBlock().getLocation();
        if(this.manager.getCurrentLocation() == null) return;
        if(!locationEquals(location, this.manager.getCurrentLocation())) return;
        event.setCancelled(true);
        Player player = event.getPlayer();
        if(this.manager.getCooldownToHit().contains(player)) return;

        if(!isPlayerInRequiredRegion(player)) return;
        Faction faction = FactionUtils.getFaction(player);
        if(!faction.isNormal()) return;
        player.playSound(player.getLocation(), Sound.GLASS, 4.0F, 2.0F);

        for(Entity nearbyEntity : player.getNearbyEntities(20, 20, 20)) {
            if(!(nearbyEntity instanceof Player)) continue;
            Player nearbyPlayer = (Player) nearbyEntity;
            if(!isPlayerInRequiredRegion(nearbyPlayer)) continue;

            Faction nearbyPlayersFaction = FactionUtils.getFaction(nearbyPlayer);
            if(nearbyPlayersFaction != faction) {
                this.manager.getCooldownToHit().add(player);
                player.sendMessage(CC.translate(ConquestsPlugin.PREFIX + "You cannot attack the conquest while another faction is in the capture zone"));
                player.playSound(player.getLocation(), Sound.FIZZ, 2.0f, 1.0f);
                this.resetCooldownForPlayer(player);
                return;
            }
        }

        if(this.incrementHitsFor(faction)) {
            this.sendFirework();
            this.manager.stop();
            this.sendMessage(faction);
            this.manager.getCooldownToHit().remove(player);
            this.manager.setLastFactionWon(faction);
            return;
        }

        int hitsForFaction = this.manager.getHitsPerFaction().get(faction);
        for(Player onlinePlayer : faction.getOnlinePlayers()) {
            onlinePlayer.sendMessage(CC.translate(ConquestsPlugin.PREFIX + "&fYour faction member &d" + player.getName() + " &fis attacking the conquest &d(&7" + hitsForFaction + "/" + ConquestManager.HEALTH + "&d)"));
        }

        this.manager.getCooldownToHit().add(player);
        this.resetCooldownForPlayer(player);
    }

    private void resetCooldownForPlayer(Player player) {
        this.plugin.getServer().getScheduler().runTaskLater(this.plugin, () -> this.manager.getCooldownToHit().remove(player), 20L);
    }

    private boolean isPlayerInRequiredRegion(Player player) {
        System.out.println(WorldGuardUtils.getRegionName(player.getLocation()));
        return WorldGuardUtils.getRegionName(player.getLocation()).equals(this.plugin.getConfig().get("CAPTURE_ZONE"));
    }

    private void sendMessage(Faction faction) {
        for(Player onlinePlayer : Bukkit.getOnlinePlayers()) {
            onlinePlayer.sendMessage("");
            onlinePlayer.sendMessage(CC.translate("&d&lCranked Conquest Finished"));
            onlinePlayer.sendMessage(CC.translate(" &5• &dWon By: &f" + faction.getTag()));
            onlinePlayer.sendMessage(CC.translate(" &5• &dRewards: &f$100 Store Voucher + Lootbags"));
            onlinePlayer.sendMessage("");
        }
    }

    private boolean incrementHitsFor(Faction faction) {
        if(this.manager.getHitsPerFaction().containsKey(faction)) {
            int amount = this.manager.getHitsPerFaction().get(faction) + 1;
            this.manager.getHitsPerFaction().put(faction, amount);
            return amount >= ConquestManager.HEALTH;
        }
        this.manager.getHitsPerFaction().put(faction, 1);
        return false;
    }

    private void sendFirework() {
        Location location = this.plugin.getConquestManager().getCurrentLocation();
        Firework firework = location.getWorld().spawn(location.clone().add(0.5D, 0.0D, 0.5D), Firework.class);
        FireworkMeta fireworkMeta = firework.getFireworkMeta();
        fireworkMeta.addEffect(FireworkEffect.builder().withColor(Color.YELLOW).withFade(Color.ORANGE)
                .with(FireworkEffect.Type.BURST).flicker(true).withTrail().build());
        firework.setFireworkMeta(fireworkMeta);
        fireworkMeta.setPower(6);
        Bukkit.getScheduler().runTaskLater(this.plugin, firework::detonate, 25L);
    }

    private boolean locationEquals(Location location1, Location location2) {
        if(location1.getWorld() != location2.getWorld()) return false;
        if(location1.getX() != location2.getX()) return false;
        if(location1.getY() != location2.getY()) return false;
        return location1.getZ() == location2.getZ();
    }
}
