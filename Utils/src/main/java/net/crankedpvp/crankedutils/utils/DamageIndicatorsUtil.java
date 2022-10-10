package net.crankedpvp.crankedutils.utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

import net.crankedpvp.crankedutils.CrankedUtils;
import net.minecraft.server.v1_8_R3.EntityArmorStand;
import net.minecraft.server.v1_8_R3.EntityLiving;
import net.minecraft.server.v1_8_R3.Packet;
import net.minecraft.server.v1_8_R3.PacketPlayOutEntityDestroy;
import net.minecraft.server.v1_8_R3.PacketPlayOutSpawnEntityLiving;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
public class DamageIndicatorsUtil {

    public static void showToNearbyPlayers(Entity target, double radius, String text) {
        List<Player> nearby = target.getNearbyEntities(radius, radius, radius).stream().filter(e -> e.getType() == EntityType.PLAYER).map(e -> (Player)e).filter(e -> e.getUniqueId() != target.getUniqueId()).collect(Collectors.toList());
        if (!nearby.isEmpty()) {
            DamageIndicatorsUtil.showToPlayers(target, nearby, text);
        }
    }

    public static void showToNearbyPlayers(Entity target, String text) {
        DamageIndicatorsUtil.showToNearbyPlayers(target, 35.0, text);
    }

    public static void showToPlayer(Entity target, Player toShow, String text) {
        DamageIndicatorsUtil.showToPlayers(target, new ArrayList<Player>(Collections.singletonList(toShow)), text);
    }

    public static void showToPlayers(final Entity target, List<Player> toShow, String text) {
        for (final Player p : toShow) {
            if (!WorldGuardUtils.canPvPInRegion(target.getLocation()) || !WorldGuardUtils.canPvPInRegion(p.getLocation())) continue;
            double xOffset = Math.random() * (Math.random() > 0.5 ? 0.5 : -0.5);
            double yOffset = 1.0 + Math.random() * (Math.random() > 0.5 ? 0.5 : -0.5);
            double zOffset = Math.random() * (Math.random() > 0.5 ? 0.2 : -0.2);
            final EntityArmorStand armorStand = new EntityArmorStand(((CraftEntity)target).getHandle().world, target.getLocation().getX() + xOffset, target.getLocation().getY() - yOffset, target.getLocation().getZ() + zOffset);
            armorStand.setGravity(false);
            armorStand.setCustomName(CC.translate(text));
            armorStand.setCustomNameVisible(true);
            armorStand.setInvisible(true);
            PacketPlayOutSpawnEntityLiving spawnPacket = new PacketPlayOutSpawnEntityLiving(armorStand);
            ((CraftPlayer)p).getHandle().playerConnection.sendPacket(spawnPacket);
            final int secondsToStay = new Random().nextInt(3) + 1;
            new BukkitRunnable(){
                int counter = 0;

                public void run() {
                    block5: {
                        block4: {
                            if (!p.isOnline()) {
                                this.cancel();
                                return;
                            }
                            if (this.counter >= secondsToStay) break block4;
                            Location location = new Location(target.getLocation().getWorld(), armorStand.locX, armorStand.locY, armorStand.locZ);
                            if (!(target.getLocation().distance(location) > 2.0)) break block5;
                        }
                        PacketPlayOutEntityDestroy destroyPacket = new PacketPlayOutEntityDestroy(armorStand.getId());
                        ((CraftPlayer)p).getHandle().playerConnection.sendPacket(destroyPacket);
                        this.cancel();
                    }
                    ++this.counter;
                }
            }.runTaskTimer(CrankedUtils.getInstance(), 0L, 15L);
        }
    }
}
