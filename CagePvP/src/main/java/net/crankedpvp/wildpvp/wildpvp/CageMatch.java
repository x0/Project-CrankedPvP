package net.crankedpvp.wildpvp.wildpvp;

import net.crankedpvp.wildpvp.CagePvPPlugin;
import net.crankedpvp.wildpvp.utils.TitleManager;
import org.bukkit.*;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.Random;


public class CageMatch {
   private final CagePvPPlugin instance;
   private final Player creator;
   private Player joined;
   private final Location location;
   private Location joinLocation;
   private boolean grace = true;
   private boolean ended = false;

   public CageMatch(CagePvPPlugin instance, Player creator, Location location) {
      this.instance = instance;
      this.creator = creator;
      this.location = location;
   }

   public Player getCreator() {
      return this.creator;
   }

   public boolean isCreator(Player player) {
      return this.creator.getUniqueId().equals(player.getUniqueId());
   }

   public void setJoined(Player joined) {
      this.joined = joined;
   }

   public Player getJoined() {
      return this.joined;
   }

   public boolean isJoined(Player player) {
      return this.joined != null && this.joined.getUniqueId().equals(player.getUniqueId());
   }

   public boolean hasJoined() {
      return this.joined != null;
   }

   public boolean isParticipant(Player player) {
      return this.creator.getUniqueId().equals(player.getUniqueId()) || this.joined != null && this.joined.getUniqueId().equals(player.getUniqueId());
   }

   public Location getLocation() {
      return this.location;
   }

   public void setJoinLocation(Location joinLocation) {
      this.joinLocation = joinLocation;
   }

   public Location getJoinLocation() {
      return this.joinLocation;
   }

   public void teleportToJoinLocation(Player player) {
      Location location = this.joinLocation.clone();
      if (location.getBlock().getType().isSolid() || location.clone().add(0.0D, 1.0D, 0.0D).getBlock().getType().isSolid()) {
         location.setY(location.getWorld().getHighestBlockYAt(location));
      }

      player.teleport(location, TeleportCause.UNKNOWN);
   }

   public Chunk getChunk() {
      return this.location.getChunk();
   }

   public boolean isGrace() {
      return this.grace;
   }

   public void setEnded(boolean ended) {
      this.ended = ended;
   }

   public boolean hasEnded() {
      return this.ended;
   }

   public boolean hasStarted() {
      return this.creator != null && this.joined != null;
   }

   public void showBorder(Player player) {
      Chunk chunk = this.getChunk();
      Location corner1 = chunk.getBlock(0, 0, 0).getLocation();
      Location corner2 = chunk.getBlock(15, 0, 0).getLocation();
      Location corner3 = chunk.getBlock(0, 0, 15).getLocation();
      Location corner4 = chunk.getBlock(15, 0, 15).getLocation();

      for(int y = 0; y < 130; ++y) {
         for(int xz = 0; xz < 15; ++xz) {
            corner1 = chunk.getBlock(xz, y, 0).getLocation();
            corner2 = chunk.getBlock(15, y, xz).getLocation();
            corner3 = chunk.getBlock(15 - xz, y, 15).getLocation();
            corner4 = chunk.getBlock(0, y, 15 - xz).getLocation();
            if (corner1.getBlock().getType() == Material.AIR) {
               //player.sendBlockChange(corner1, Material.STAINED_GLASS, (byte)14);
               player.sendBlockChange(corner1, Material.IRON_FENCE, (byte)0);

            }

            if (corner2.getBlock().getType() == Material.AIR) {
               //player.sendBlockChange(corner2, Material.STAINED_GLASS, (byte)14);
               player.sendBlockChange(corner2, Material.IRON_FENCE, (byte)0);

            }

            if (corner3.getBlock().getType() == Material.AIR) {
               //player.sendBlockChange(corner3, Material.STAINED_GLASS, (byte)14);
               player.sendBlockChange(corner3, Material.IRON_FENCE, (byte)0);

            }

            if (corner4.getBlock().getType() == Material.AIR) {
               //player.sendBlockChange(corner4, Material.STAINED_GLASS, (byte)14);
               player.sendBlockChange(corner4, Material.IRON_FENCE, (byte)0);

            }
         }
      }

   }

   public void hideBorder(Player player) {
      Chunk chunk = this.getChunk();
      Location corner1 = chunk.getBlock(0, 0, 0).getLocation();
      Location corner2 = chunk.getBlock(15, 0, 0).getLocation();
      Location corner3 = chunk.getBlock(0, 0, 15).getLocation();
      Location corner4 = chunk.getBlock(15, 0, 15).getLocation();

      for(int y = 0; y < 130; ++y) {
         for(int xz = 0; xz < 15; ++xz) {
            corner1 = chunk.getBlock(xz, y, 0).getLocation();
            corner2 = chunk.getBlock(15, y, xz).getLocation();
            corner3 = chunk.getBlock(15 - xz, y, 15).getLocation();
            corner4 = chunk.getBlock(0, y, 15 - xz).getLocation();
            if (corner1.getBlock().getType() == Material.AIR) {
               player.sendBlockChange(corner1, Material.AIR, (byte)0);
            }

            if (corner2.getBlock().getType() == Material.AIR) {
               player.sendBlockChange(corner2, Material.AIR, (byte)0);
            }

            if (corner3.getBlock().getType() == Material.AIR) {
               player.sendBlockChange(corner3, Material.AIR, (byte)0);
            }

            if (corner4.getBlock().getType() == Material.AIR) {
               player.sendBlockChange(corner4, Material.AIR, (byte)0);
            }
         }
      }

   }

   public void teleport(Player player) {
      Random random = new Random();
      Location location = this.getChunk().getBlock(random.nextInt(14) + 1, 0, random.nextInt(14) + 1).getLocation().clone();
      location.setY(location.getWorld().getHighestBlockYAt(location));
      player.teleport(location, TeleportCause.UNKNOWN);
   }

   public void startMatch() {
      if (this.joined != null) {
         final FileConfiguration configLoad = this.instance.getConfig();
         this.creator.sendMessage(ChatColor.translateAlternateColorCodes('&', configLoad.getString("WildPvP.Joined.Creator.Message").replace("%player", this.joined.getName())));
         this.creator.playSound(this.creator.getLocation(), Sound.ENDERMAN_TELEPORT, 1.0F, 5.0F);
         if (configLoad.getBoolean("WildPvP.Match.Title")) {
            TitleManager.sendTitle(this.creator, ChatColor.translateAlternateColorCodes('&', configLoad.getString("WildPvP.Joined.Creator.Title.Title").replace("%player", this.joined.getName())), ChatColor.translateAlternateColorCodes('&', configLoad.getString("WildPvP.Joined.Creator.Title.SubTitle").replace("%player", this.joined.getName())), 0, 30, 10);
         }

         this.joined.sendMessage(ChatColor.translateAlternateColorCodes('&', configLoad.getString("WildPvP.Joined.Joiner.Message").replace("%player", this.creator.getName())));
         this.joined.playSound(this.joined.getLocation(), Sound.ENDERMAN_TELEPORT, 1.0F, 5.0F);
         (new BukkitRunnable() {
            int countdown = 10;

            public void run() {
               if (!CageMatch.this.ended && this.countdown >= 0) {
                  if (this.countdown == 8) {
                     TitleManager.sendTitle(CageMatch.this.creator, ChatColor.translateAlternateColorCodes('&', configLoad.getString("WildPvP.Countdown.Versus.Title.Title").replace("%creator", CageMatch.this.creator.getName()).replace("%joined", CageMatch.this.joined.getName())), ChatColor.translateAlternateColorCodes('&', configLoad.getString("WildPvP.Countdown.Versus.Title.SubTitle").replace("%creator", CageMatch.this.creator.getName()).replace("%joined", CageMatch.this.joined.getName())), 10, 30, 10);
                     TitleManager.sendTitle(CageMatch.this.joined, ChatColor.translateAlternateColorCodes('&', configLoad.getString("WildPvP.Countdown.Versus.Title.Title").replace("%creator", CageMatch.this.creator.getName()).replace("%joined", CageMatch.this.joined.getName())), ChatColor.translateAlternateColorCodes('&', configLoad.getString("WildPvP.Countdown.Versus.Title.SubTitle").replace("%creator", CageMatch.this.creator.getName()).replace("%joined", CageMatch.this.joined.getName())), 10, 30, 10);
                     CageMatch.this.creator.playSound(CageMatch.this.creator.getLocation(), Sound.VILLAGER_YES, 0.5F, 1.0F);
                     CageMatch.this.joined.playSound(CageMatch.this.joined.getLocation(), Sound.VILLAGER_YES, 0.5F, 1.0F);
                  } else if (this.countdown > 0 && this.countdown <= 5) {
                     CageMatch.this.creator.sendMessage(ChatColor.translateAlternateColorCodes('&', configLoad.getString("WildPvP.Countdown.Grace.Ending.Message").replace("%countdown", String.valueOf(this.countdown)).replace("%creator", CageMatch.this.creator.getName()).replace("%joined", CageMatch.this.joined.getName()).replace("%versus", CageMatch.this.joined.getName())));
                     CageMatch.this.joined.sendMessage(ChatColor.translateAlternateColorCodes('&', configLoad.getString("WildPvP.Countdown.Grace.Ending.Message").replace("%countdown", String.valueOf(this.countdown)).replace("%creator", CageMatch.this.creator.getName()).replace("%joined", CageMatch.this.joined.getName()).replace("%versus", CageMatch.this.creator.getName())));
                     TitleManager.sendTitle(CageMatch.this.creator, ChatColor.translateAlternateColorCodes('&', configLoad.getString("WildPvP.Countdown.Grace.Ending.Title.Title").replace("%countdown", String.valueOf(this.countdown)).replace("%creator", CageMatch.this.creator.getName()).replace("%joined", CageMatch.this.joined.getName()).replace("%versus", CageMatch.this.joined.getName())), ChatColor.translateAlternateColorCodes('&', configLoad.getString("WildPvP.Countdown.Grace.Ending.Title.SubTitle").replace("%countdown", String.valueOf(this.countdown)).replace("%creator", CageMatch.this.creator.getName()).replace("%joined", CageMatch.this.joined.getName()).replace("%versus", CageMatch.this.joined.getName())), 0, 30, 0);
                     TitleManager.sendTitle(CageMatch.this.joined, ChatColor.translateAlternateColorCodes('&', configLoad.getString("WildPvP.Countdown.Grace.Ending.Title.Title").replace("%countdown", String.valueOf(this.countdown)).replace("%creator", CageMatch.this.creator.getName()).replace("%joined", CageMatch.this.joined.getName()).replace("%versus", CageMatch.this.creator.getName())), ChatColor.translateAlternateColorCodes('&', configLoad.getString("WildPvP.Countdown.Grace.Ending.Title.SubTitle").replace("%countdown", String.valueOf(this.countdown)).replace("%creator", CageMatch.this.creator.getName()).replace("%joined", CageMatch.this.joined.getName()).replace("%versus", CageMatch.this.creator.getName())), 0, 30, 0);
                     CageMatch.this.creator.playSound(CageMatch.this.creator.getLocation(), Sound.NOTE_STICKS, 1.0F, 1.0F);
                     CageMatch.this.joined.playSound(CageMatch.this.joined.getLocation(), Sound.NOTE_STICKS, 1.0F, 1.0F);
                  } else if (this.countdown == 0) {
                     CageMatch.this.grace = false;
                     this.cancel();
                     CageMatch.this.creator.sendMessage(ChatColor.translateAlternateColorCodes('&', configLoad.getString("WildPvP.Countdown.Grace.Ended.Message").replace("%countdown", String.valueOf(this.countdown)).replace("%creator", CageMatch.this.creator.getName()).replace("%joined", CageMatch.this.joined.getName()).replace("%versus", CageMatch.this.joined.getName())));
                     CageMatch.this.joined.sendMessage(ChatColor.translateAlternateColorCodes('&', configLoad.getString("WildPvP.Countdown.Grace.Ended.Message").replace("%countdown", String.valueOf(this.countdown)).replace("%creator", CageMatch.this.creator.getName()).replace("%joined", CageMatch.this.joined.getName()).replace("%versus", CageMatch.this.creator.getName())));
                     TitleManager.sendTitle(CageMatch.this.creator, ChatColor.translateAlternateColorCodes('&', configLoad.getString("WildPvP.Countdown.Grace.Ended.Title.Title").replace("%countdown", String.valueOf(this.countdown)).replace("%creator", CageMatch.this.creator.getName()).replace("%joined", CageMatch.this.joined.getName()).replace("%versus", CageMatch.this.joined.getName())), ChatColor.translateAlternateColorCodes('&', configLoad.getString("WildPvP.Countdown.Grace.Ended.Title.SubTitle").replace("%countdown", String.valueOf(this.countdown)).replace("%creator", CageMatch.this.creator.getName()).replace("%joined", CageMatch.this.joined.getName()).replace("%versus", CageMatch.this.joined.getName()).replace("%versus", CageMatch.this.joined.getName())), 0, 30, 10);
                     TitleManager.sendTitle(CageMatch.this.joined, ChatColor.translateAlternateColorCodes('&', configLoad.getString("WildPvP.Countdown.Grace.Ended.Title.Title").replace("%countdown", String.valueOf(this.countdown)).replace("%creator", CageMatch.this.creator.getName()).replace("%joined", CageMatch.this.joined.getName()).replace("%versus", CageMatch.this.creator.getName())), ChatColor.translateAlternateColorCodes('&', configLoad.getString("WildPvP.Countdown.Grace.Ended.Title.SubTitle").replace("%countdown", String.valueOf(this.countdown)).replace("%creator", CageMatch.this.creator.getName()).replace("%joined", CageMatch.this.joined.getName()).replace("%versus", CageMatch.this.creator.getName())), 0, 30, 10);
                     CageMatch.this.creator.playSound(CageMatch.this.creator.getLocation(), Sound.WITHER_SHOOT, 1.0F, 10.0F);
                     CageMatch.this.joined.playSound(CageMatch.this.joined.getLocation(), Sound.WITHER_SHOOT, 1.0F, 10.0F);
                     instance.getCombatTagManager().giveTag(CageMatch.this.creator);
                     instance.getCombatTagManager().giveTag(CageMatch.this.joined);

                  }

                  --this.countdown;
               } else {
                  this.cancel();
               }
            }
         }).runTaskTimerAsynchronously(this.instance, 0L, 20L);
      }
   }
}
