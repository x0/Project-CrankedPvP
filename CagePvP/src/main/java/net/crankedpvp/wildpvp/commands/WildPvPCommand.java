package net.crankedpvp.wildpvp.commands;


import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.SubCommand;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.wildpvp.CagePvPPlugin;
import net.crankedpvp.wildpvp.combattag.CombatTagManager;
import net.crankedpvp.wildpvp.menus.Matches;
import net.crankedpvp.wildpvp.utils.TitleManager;
import net.crankedpvp.wildpvp.wildpvp.WildPvP;
import net.crankedpvp.wildpvp.wildpvp.WildPvPManager;
import org.bukkit.ChatColor;
import org.bukkit.Sound;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;

@Command("1v1")
public class WildPvPCommand extends CommandBase {

   private final CagePvPPlugin plugin;
   private final CombatTagManager combatTagManager;
   private final WildPvPManager wildPvPManager;
   private final FileConfiguration configLoad;

   public WildPvPCommand(CagePvPPlugin plugin) {
      this.plugin = plugin;
      this.combatTagManager = this.plugin.getCombatTagManager();
      this.wildPvPManager = this.plugin.getWildPvPManager();
      this.configLoad = this.plugin.getConfig();
   }

   @Default
   public void defaultCommand(Player player) {
      this.plugin.getPlayerDataManager().getPlayerData(player).setPage(1);
      Matches.getInstance().open(player);
      player.playSound(player.getLocation(), Sound.CHEST_OPEN, 1.0F, 1.0F);
   }

   @SubCommand("leave")
   public void leaveCommand(Player player) {
      if (!wildPvPManager.hasWildPvP(player)) {
         player.sendMessage(ChatColor.translateAlternateColorCodes('&', configLoad.getString("Commands.WildPvP.Leave.Match.Message")));
         player.playSound(player.getLocation(), Sound.ANVIL_LAND, 1.0F, 1.0F);
      } else {
         if (combatTagManager.isTagged(player)) {
            player.sendMessage(ChatColor.translateAlternateColorCodes('&', configLoad.getString("Commands.WildPvP.Leave.CombatTag.Message")));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 1.0F, 1.0F);
         } else {
            WildPvP wildPvP = wildPvPManager.getWildPvP(player);
            wildPvP.setEnded(true);
            if (configLoad.getBoolean("WildPvP.Match.Title")) {
               TitleManager.sendTitle(player, ChatColor.translateAlternateColorCodes('&', configLoad.getString("Commands.WildPvP.Leave.Left.Title.Title")), ChatColor.translateAlternateColorCodes('&', configLoad.getString("Commands.WildPvP.Leave.Left.Title.SubTitle")), 0, 30, 10);
            }

            if (wildPvP.hasJoined()) {
               Player creator;
               if (wildPvP.isJoined(player)) {
                  creator = wildPvP.getCreator();


                  wildPvP.teleportToJoinLocation(player);

                  wildPvP.hideBorder(player);
                  wildPvP.hideBorder(creator);
                  player.sendMessage(ChatColor.translateAlternateColorCodes('&', configLoad.getString("Commands.WildPvP.Leave.Left.Player.Participant.Message").replace("%player", creator.getName())));
                  player.sendMessage(ChatColor.translateAlternateColorCodes('&', configLoad.getString("Commands.WildPvP.Leave.Teleported.Message")));
                  player.playSound(player.getLocation(), Sound.ENDERMAN_TELEPORT, 1.0F, 1.0F);
                  creator.sendMessage(ChatColor.translateAlternateColorCodes('&', configLoad.getString("Commands.WildPvP.Leave.Left.Participant.Message").replace("%player", player.getName())));
                  creator.playSound(creator.getLocation(), Sound.IRONGOLEM_HIT, 1.0F, 1.0F);
               } else {
                  creator = wildPvP.getJoined();
                  wildPvP.teleportToJoinLocation(creator);
                  wildPvP.hideBorder(player);
                  wildPvP.hideBorder(creator);
                  player.sendMessage(ChatColor.translateAlternateColorCodes('&', configLoad.getString("Commands.WildPvP.Leave.Left.Player.Participant.Message").replace("%player", creator.getName())));
                  player.playSound(player.getLocation(), Sound.IRONGOLEM_HIT, 1.0F, 1.0F);
                  creator.sendMessage(ChatColor.translateAlternateColorCodes('&', configLoad.getString("Commands.WildPvP.Leave.Left.Participant.Message").replace("%player", player.getName())));

                  creator.sendMessage(ChatColor.translateAlternateColorCodes('&', configLoad.getString("Commands.WildPvP.Leave.Teleported.Message")));

                  creator.playSound(creator.getLocation(), Sound.ENDERMAN_TELEPORT, 1.0F, 1.0F);
               }
               if (configLoad.getBoolean("WildPvP.Match.Title")) {
                  TitleManager.sendTitle(creator, ChatColor.translateAlternateColorCodes('&', configLoad.getString("Commands.WildPvP.Leave.Left.Title.Title")), ChatColor.translateAlternateColorCodes('&', configLoad.getString("Commands.WildPvP.Leave.Left.Title.SubTitle")), 0, 30, 10);
               }
            } else {
               wildPvP.hideBorder(player);
               player.sendMessage(ChatColor.translateAlternateColorCodes('&', configLoad.getString("Commands.WildPvP.Leave.Left.Player.Alone.Message")));
               player.playSound(player.getLocation(), Sound.IRONGOLEM_HIT, 1.0F, 1.0F);
               if (configLoad.getBoolean("WildPvP.Match.Title")) {
                  TitleManager.sendTitle(player, ChatColor.translateAlternateColorCodes('&', configLoad.getString("Commands.WildPvP.Leave.Left.Title.Title")), ChatColor.translateAlternateColorCodes('&', configLoad.getString("Commands.WildPvP.Leave.Left.Title.SubTitle")), 0, 30, 10);
               }
            }

            if (combatTagManager.isTagged(wildPvP.getCreator())) {
               combatTagManager.removeTag(wildPvP.getCreator());
            }

            if (wildPvP.hasJoined() && combatTagManager.isTagged(wildPvP.getJoined())) {
               combatTagManager.removeTag(wildPvP.getJoined());
            }

            wildPvPManager.removeWildPvP(wildPvP);
         }
      }

   }
}
