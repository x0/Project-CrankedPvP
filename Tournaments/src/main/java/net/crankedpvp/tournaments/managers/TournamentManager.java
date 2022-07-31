package net.crankedpvp.tournaments.managers;

import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.InventoryUtils;
import net.crankedpvp.crankedutils.utils.Pair;
import net.crankedpvp.crankedutils.utils.Queue;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.teams.TeamsAPI;
import net.crankedpvp.teams.struct.Team;
import net.crankedpvp.tournaments.CrankedTournaments;
import net.crankedpvp.tournaments.enums.TournamentType;
import net.crankedpvp.tournaments.objects.TournamentMatch;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.Potion;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.potion.PotionType;

import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;

public class TournamentManager {

    private final CrankedTournaments plugin;
    public TournamentManager(CrankedTournaments plugin) {
        this.plugin = plugin;
    }

    @Getter @Setter
    private boolean active;

    @Getter @Setter
    private boolean joinable;

    @Getter @Setter
    private TournamentType tournamentType;


    @Getter @Setter
    public Queue<Team> teamQueue;

    @Getter
    private final List<Player> tournamentParticipants = new ArrayList<>();

    @Getter
    private final List<Team> teamParticipants = new ArrayList<>();

    @Getter
    private final List<TournamentMatch> tournamentMatchList = new ArrayList<>();

    @Getter @Setter
    private Location waitingRoomLocation;

    public void setupQueue() {
        teamParticipants.forEach(team -> {
            teamQueue.enqueue(team);
        });
    }



    public void putNextPlayersInArenas() {

        Queue<Team> teamsInTournament = getTeamQueue();

        this.plugin.getArenaRegister().getArenas().values().forEach(arena -> {

            if(plugin.getTournamentManager().getTournamentParticipants().size() == plugin.getTournamentManager().getTournamentType().getMaxPlayersInTeam()) {
                Team winningTeam = plugin.getTournamentManager().getTeamParticipants().get(0);
                Bukkit.broadcastMessage(String.valueOf(winningTeam.getLeader().getName()));
                List<Player> winners = TeamsAPI.getAllPlayersInTeam(winningTeam);
                Player winner = plugin.getTournamentManager().getTeamParticipants().get(0).getLeader();
                StringJoiner stringJoiner = new StringJoiner(", ");
                winners.forEach(member -> stringJoiner.add(member.getName()));
                Bukkit.broadcastMessage("");
                Bukkit.broadcastMessage(CC.translate("&c&lCranked&f&lPvP &8| &c&lTournaments"));
                Bukkit.broadcastMessage(CC.translate(" &f&l* &fWinning Team: &c" + winner.getName()));
                if(plugin.getTournamentManager().getTournamentType() != TournamentType.ONE_VS_ONE) {
                    Bukkit.broadcastMessage(CC.translate(" &f* Team Members: &c" + stringJoiner));
                }
                Bukkit.broadcastMessage("");
                winners.forEach(winningPlayer -> winningPlayer.getInventory().addItem(new ItemBuilder(Material.CHEST, "WINNER LOOT", "gg on winning", "the tourney")
                        .addUnsafeEnchantment(Enchantment.DURABILITY, 10).colorize().build()));

                plugin.getTournamentManager().getTournamentMatchList().clear();
                plugin.getTournamentManager().getTeamQueue().clear();
                plugin.getTournamentManager().getTournamentParticipants().clear();
                plugin.getTournamentManager().setJoinable(false);
                plugin.getTournamentManager().setActive(false);
                winner.teleport(plugin.getLocationFromString(plugin.getConfig().getString("Spawn")));
                return;
            }

            if(!arena.isInUse() && teamsInTournament.size() >= 2) {
                if(plugin.getTournamentManager().getTournamentType() == TournamentType.ONE_VS_ONE) {

                    Player player1 = teamsInTournament.dequeue().getLeader();
                    Player player2 = teamsInTournament.dequeue().getLeader();

                    setupPlayer(player1, arena.getLocations().getLeft());
                    setupPlayer(player2, arena.getLocations().getRight());

                    arena.setCurrentlyFighting(new Pair<>(TeamsAPI.getTeamFromPlayer(player1), TeamsAPI.getTeamFromPlayer(player2)));
                    arena.setInUse(true);

                    this.plugin.getTournamentManager().getTournamentMatchList().add(new TournamentMatch(TeamsAPI.getTeamFromPlayer(player1), TeamsAPI.getTeamFromPlayer(player2), arena, plugin.getTournamentManager().getTournamentType().getMaxPlayersInTeam(),  plugin.getTournamentManager().getTournamentType().getMaxPlayersInTeam()));
                    return;
                }

                Team teamOne = teamsInTournament.dequeue();
                TeamsAPI.getAllPlayersInTeam(teamOne).forEach(teamPlayer -> {
                    setupPlayer(teamPlayer, arena.getLocations().getLeft());
                });

                Team teamTwo = teamsInTournament.dequeue();
                TeamsAPI.getAllPlayersInTeam(teamTwo).forEach(teamPlayer -> {
                    setupPlayer(teamPlayer, arena.getLocations().getRight());
                });

                arena.setCurrentlyFighting(new Pair<>(teamOne, teamTwo));
                arena.setInUse(true);

                this.plugin.getTournamentManager().getTournamentMatchList().add(new TournamentMatch(teamOne, teamTwo, arena, plugin.getTournamentManager().getTournamentType().getMaxPlayersInTeam(), plugin.getTournamentManager().getTournamentType().getMaxPlayersInTeam()));
                return;
            }


        });

    }

    private void setupPlayer(Player player, Location location) {
        player.teleport(location);
        player.setMaxHealth(20);
        player.setHealth(20);
        giveLoot(player);
        player.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, Integer.MAX_VALUE, 1));
    }

    private void giveLoot(Player player) {
        player.getInventory().setBoots(new ItemBuilder(Material.DIAMOND_BOOTS, "&6Tournament Armor").addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 2).setUnbreakable(true).build());
        player.getInventory().setLeggings(new ItemBuilder(Material.DIAMOND_LEGGINGS, "&6Tournament Armor").addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 2).setUnbreakable(true).build());
        player.getInventory().setChestplate(new ItemBuilder(Material.DIAMOND_CHESTPLATE, "&6Tournament Armor").addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 2).setUnbreakable(true).build());
        player.getInventory().setHelmet(new ItemBuilder(Material.DIAMOND_HELMET, "&6Tournament Armor").addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 2).setUnbreakable(true).build());
        player.getInventory().setItem(0, new ItemBuilder(Material.DIAMOND_SWORD, "&6Tournament Weapon").addEnchantment(Enchantment.DAMAGE_ALL, 3).build());
        player.getInventory().setItem(1, new ItemStack(Material.ENDER_PEARL, 16));
        Potion splash = new Potion(PotionType.INSTANT_HEAL, 2);
        splash.setSplash(true);
        while(InventoryUtils.hasAvailableSlot(player)) {
            player.getInventory().addItem(splash.toItemStack(1));
        }
    }



}
