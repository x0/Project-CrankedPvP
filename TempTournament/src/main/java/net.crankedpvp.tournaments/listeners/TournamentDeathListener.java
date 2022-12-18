package net.crankedpvp.tournaments.listeners;

import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.enums.ArmorType;
import net.crankedpvp.crankedutils.events.ArmorEquipEvent;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.tournaments.CrankedTournaments;
import net.crankedpvp.tournaments.managers.TournamentManager;
import net.crankedpvp.tournaments.objects.TournamentMatch;
import net.crankedpvp.tournaments.objects.TournamentPlayer;
import net.crankedpvp.tournaments.utils.Utils;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.inventory.ItemStack;

public class TournamentDeathListener implements Listener {

    private final CrankedTournaments astroTournamentsPlugin;
    private final TournamentManager tournamentManager;

    public TournamentDeathListener(CrankedTournaments astroTournamentsPlugin) {
        this.astroTournamentsPlugin = astroTournamentsPlugin;
        this.tournamentManager = astroTournamentsPlugin.getTournamentManager();
    }

    @EventHandler
    public void tournamentDeathListener(PlayerDeathEvent event) {
        if(event.getEntity() == null || event.getEntity().getKiller() == null) return;
        TournamentPlayer victim = tournamentManager.getTournamentPlayer(event.getEntity().getUniqueId());
        TournamentPlayer attacker;

        if(astroTournamentsPlugin.getTournamentManager().getTournamentMatchList().size() < 1) return;
        for (int i = 0; i < astroTournamentsPlugin.getTournamentManager().getTournamentMatchList().size(); i++) {


            TournamentMatch tournamentMatch = astroTournamentsPlugin.getTournamentManager().getTournamentMatchList().get(i);
            if(tournamentMatch.getPlayerOne() == victim || tournamentMatch.getPlayerTwo() == victim) {


                event.getDrops().clear();

                if(tournamentMatch.getPlayerOne() == victim) {
                    attacker = tournamentMatch.getPlayerTwo();
                } else {
                    victim = tournamentMatch.getPlayerTwo();
                    attacker = tournamentMatch.getPlayerOne();
                }

                for(TournamentPlayer player : astroTournamentsPlugin.getTournamentManager().getTournamentParticipants()) {
                    player.getPlayer().sendMessage(Utils.fixColor("&cTournaments &8| &7" + attacker.getPlayer().getName() + " &ehas beaten the player &7" + victim.getPlayer().getName() + " &ein a tournament match"));
                };


                tournamentMatch.getArena().reset();
                astroTournamentsPlugin.getTournamentManager().getTournamentMatchList().remove(tournamentMatch);

                if(astroTournamentsPlugin.getTournamentManager().getPlayerQueue().contains(tournamentManager.getTournamentPlayer(victim.getUuid()))) {
                    astroTournamentsPlugin.getTournamentManager().getPlayerQueue().removeFromQueue(victim);
                }
                astroTournamentsPlugin.getTournamentManager().getTournamentParticipants().remove(victim);
                victim.setInTournament(false);
                victim.getPlayer().sendMessage(Utils.fixColor("&cYou have been eliminated from the tournament"));

                attacker.getPlayer().teleport(astroTournamentsPlugin.getTournamentManager().getWaitingRoomLocation(), PlayerTeleportEvent.TeleportCause.UNKNOWN);

                if(astroTournamentsPlugin.getTournamentManager().getPlayerQueue().contains(attacker)) {
                    astroTournamentsPlugin.getTournamentManager().getPlayerQueue().removeFromQueue(attacker);
                }
                astroTournamentsPlugin.getTournamentManager().getPlayerQueue().enqueue(attacker);

                astroTournamentsPlugin.getServer().getScheduler().runTaskLater(astroTournamentsPlugin, () -> {
                    astroTournamentsPlugin.getTournamentManager().putNextPlayersInArenas();
                }, 20L);

                attacker.increaseKills();
                victim.increaseDeaths();
                victim.increaseLosses();


                victim.getPlayer().setHealth(victim.getPlayer().getMaxHealth());
                attacker.getPlayer().setHealth(attacker.getPlayer().getMaxHealth());
                attacker.getPlayer().setFireTicks(0);
                victim.getPlayer().setFireTicks(0);

                TournamentPlayer finalVictim = victim;
                TournamentPlayer finalAttacker = attacker;
                Bukkit.getScheduler().runTaskLater(astroTournamentsPlugin, ()-> {
                    clearInventory(finalVictim.getPlayer());
                    clearInventory(finalAttacker.getPlayer());
                }, 5L);


            }
        }
    }

    private void clearInventory(Player player) {

        if (!ItemUtils.isAirOrNull(player.getInventory().getBoots())) {
            ArmorEquipEvent bootsArmorUnEquipEvent = new ArmorEquipEvent(player, ArmorEquipEvent.EquipMethod.SHIFT_CLICK, ArmorType.BOOTS, player.getInventory().getBoots(), new ItemStack(Material.AIR));
            Bukkit.getServer().getPluginManager().callEvent(bootsArmorUnEquipEvent);
        }

        if (!ItemUtils.isAirOrNull(player.getInventory().getLeggings())) {
            ArmorEquipEvent leggingsArmorUnEquipEvent = new ArmorEquipEvent(player, ArmorEquipEvent.EquipMethod.SHIFT_CLICK, ArmorType.LEGGINGS, player.getInventory().getLeggings(), new ItemStack(Material.AIR));
            Bukkit.getServer().getPluginManager().callEvent(leggingsArmorUnEquipEvent);
        }

        if (!ItemUtils.isAirOrNull(player.getInventory().getChestplate())) {
            ArmorEquipEvent chestplateArmorUnEquipEvent = new ArmorEquipEvent(player, ArmorEquipEvent.EquipMethod.SHIFT_CLICK, ArmorType.CHESTPLATE, player.getInventory().getChestplate(), new ItemStack(Material.AIR));
            Bukkit.getServer().getPluginManager().callEvent(chestplateArmorUnEquipEvent);
        }

        if (!ItemUtils.isAirOrNull(player.getInventory().getHelmet())) {
            ArmorEquipEvent helmetArmorUnEquipEvent = new ArmorEquipEvent(player, ArmorEquipEvent.EquipMethod.SHIFT_CLICK, ArmorType.HELMET, player.getInventory().getHelmet(), new ItemStack(Material.AIR));
            Bukkit.getServer().getPluginManager().callEvent(helmetArmorUnEquipEvent);
        }

        player.getInventory().clear();
        player.getInventory().setArmorContents(new ItemStack[4]);

        PotionEffectUtils.clearPlayerEffects(player);
        CrankedUtils.getInstance().getPotionManager().getCrankedPotionPlayer(player.getUniqueId()).getPotionCacheMap().clear();
        player.getActivePotionEffects().clear();
        CrankedEnchantsAPI.clearEnchantsFromCache(player);

    }




}
