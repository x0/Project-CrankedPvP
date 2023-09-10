package net.crankedpvp.deadmanschest.listeners;

import com.massivecraft.factions.Faction;
import net.crankedpvp.crankedutils.utils.*;
import net.crankedpvp.deadmanschest.DeadmansChestPlugin;
import net.crankedpvp.deadmanschest.manager.DeadmansChestManager;
import net.crankedpvp.lootboxes.CrankedLootboxes;
import net.crankedpvp.pvptop.PvPTopAPI;
import net.crankedpvp.pvptop.data.FactionData;
import org.bukkit.*;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Firework;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.meta.FireworkMeta;

public class DestroyDeadmansChestListener implements Listener {

    private final DeadmansChestPlugin plugin;
    private final DeadmansChestManager manager;
    public DestroyDeadmansChestListener(DeadmansChestPlugin plugin) {
        this.plugin = plugin;
        this.manager = plugin.getDeadmansChestManager();
    }

    @EventHandler
    public void attemptToAttackChest(PlayerInteractEvent event) {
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
        if(!faction.isNormal()) {
            player.sendMessage(CC.translate(DeadmansChestPlugin.PREFIX + "You must be in a faction to attack the dead mans chest"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 1.0f, 1.0f);
            return;
        }
        player.playSound(player.getLocation(), Sound.ZOMBIE_WOODBREAK, 4.0F, 2.0F);

        for(Entity nearbyEntity : player.getNearbyEntities(20, 20, 20)) {
            if(!(nearbyEntity instanceof Player)) continue;
            Player nearbyPlayer = (Player) nearbyEntity;
            if(!isPlayerInRequiredRegion(nearbyPlayer)) continue;

            Faction nearbyPlayersFaction = FactionUtils.getFaction(nearbyPlayer);
            if(nearbyPlayersFaction != faction) {
                this.manager.getCooldownToHit().add(player);
                player.sendMessage(CC.translate(DeadmansChestPlugin.PREFIX + "You cannot attack the chest while another faction is in the capture zone"));
                player.playSound(player.getLocation(), Sound.FIZZ, 2.0f, 1.0f);
                this.resetCooldownForPlayer(player);
                return;
            }
        }

        if(this.incrementHitsFor(faction)) {
            PvPTopAPI.getFactionData(faction).addPoint(FactionData.Points.DEADMANS_CHEST);
            this.giveRewards(player);
            this.sendFirework();
            this.sendMessage(faction, player);
            this.manager.stop();
            this.manager.getCooldownToHit().clear();
            this.manager.setLastFactionWon(faction);
            return;
        }

        int hitsForFaction = this.manager.getHitsPerFaction().get(faction);
        for(Player onlinePlayer : faction.getOnlinePlayers()) {
            onlinePlayer.sendMessage(CC.translate(DeadmansChestPlugin.PREFIX + "&fYour faction member &d" + player.getName() + " &fis attacking the chest &d(&7" + hitsForFaction + "/" + DeadmansChestManager.HEALTH + "&d)"));
        }

        this.manager.getCooldownToHit().add(player);
        this.resetCooldownForPlayer(player);
    }

    private void giveRewards(Player player) {
        PlayerUtils.giveOrDropProtectedItem(player, CrankedLootboxes.getInstance().getLootboxRegister().getLootbox("DeadMansChestLootbox").createLootbox(3), 30);
    }

    private void resetCooldownForPlayer(Player player) {
        this.plugin.getServer().getScheduler().runTaskLater(this.plugin, () -> this.manager.getCooldownToHit().remove(player), 20L);
    }

    private boolean isPlayerInRequiredRegion(Player player) {
        return WorldGuardUtils.getRegionName(player.getLocation()).equals(this.plugin.getConfig().get("CAPTURE_ZONE"));
    }

    private void sendMessage(Faction faction, Player player) {
        for(Player onlinePlayer : Bukkit.getOnlinePlayers()) {
            onlinePlayer.sendMessage("");
            onlinePlayer.sendMessage(CC.translate("&d&lDead Mans Chest Captured"));
            onlinePlayer.sendMessage(CC.translate(" &5• &dCapturing Faction: &f" + faction.getTag()));
            onlinePlayer.sendMessage(CC.translate(" &5• &dCapturing Player: &f" + player.getName()));
            onlinePlayer.sendMessage(CC.translate(" &5• &dRewards: &f3x Dead Mans Chest Lootbags"));
            onlinePlayer.sendMessage(CC.translate(" &5• &dFaction Points: &f+" + FactionData.Points.DEADMANS_CHEST.getPoints() + " Gained"));
            onlinePlayer.sendMessage(CC.translate(" &5• &dRuntime: &f" + TimeUtils.formatMilliseconds(System.currentTimeMillis() - this.manager.getStartTime())));
            onlinePlayer.sendMessage("");
        }
    }

    private boolean incrementHitsFor(Faction faction) {
        if(this.manager.getHitsPerFaction().containsKey(faction)) {
            int amount = this.manager.getHitsPerFaction().get(faction) + 1;
            this.manager.getHitsPerFaction().put(faction, amount);
            return amount >= DeadmansChestManager.HEALTH;
        }
        this.manager.getHitsPerFaction().put(faction, 1);
        return false;
    }

    private void sendFirework() {
        Location location = this.plugin.getDeadmansChestManager().getCurrentLocation();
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
