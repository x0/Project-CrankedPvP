package net.crankedpvp.duels;

import com.google.common.collect.Maps;
import net.crankedpvp.crankedutils.utils.InventoryUtils;
import net.crankedpvp.crankedutils.utils.MiscUtils;
import net.crankedpvp.crankedutils.utils.SoundUtils;
import net.crankedpvp.duels.struct.*;
import net.crankedpvp.teams.TeamsAPI;
import net.crankedpvp.teams.struct.Team;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.*;
import java.util.stream.Collectors;

public class DuelsAPI {

    private static DuelManager duelManager = DuelsPlugin.getInstance().getDuelManager();

    private static DuelTeam createDuelTeamFromPlayer(Player sender) {
        Team team = TeamsAPI.hasTeam(sender) ? TeamsAPI.getTeamFromPlayer(sender) : TeamsAPI.createTeam(sender);
        List<DuelPlayer> duelPlayerList = new ArrayList<>();
        if(team.getMembers() != null && team.getMembers().size() > 0)
            team.getMembers().stream()
                .map(DuelsAPI::createDuelPlayer)
                .forEach(duelPlayerList::add);

        Player player = team.getLeader().getPlayer();
        return new DuelTeam(createDuelPlayer(player), duelPlayerList);
    }

    private static DuelPlayer createDuelPlayer(Player player) {
        return new DuelPlayer(player.getUniqueId(),
                Arrays.stream(player.getInventory().getContents())
                        .filter(Objects::nonNull)
                        .map(ItemStack::clone)
                        .toArray(ItemStack[]::new),
                MiscUtils.defaultIfNull(player.getInventory().getHelmet(), new ItemStack(Material.AIR)).clone(),
                MiscUtils.defaultIfNull(player.getInventory().getChestplate(), new ItemStack(Material.AIR)).clone(),
                MiscUtils.defaultIfNull(player.getInventory().getLeggings(), new ItemStack(Material.AIR)).clone(),
                MiscUtils.defaultIfNull(player.getInventory().getBoots(), new ItemStack(Material.AIR)).clone());
    }

    public static DuelTeam getDuelTeamByPlayer(Player player) {
        for(DuelMatch duelMatch : duelManager.getDuelMatches()) {
            if(duelMatch.getTeamTwo().getDuelPlayersAsPlayers().contains(player)) return duelMatch.getTeamTwo();
            if(duelMatch.getTeamOne().getDuelPlayersAsPlayers().contains(player)) return duelMatch.getTeamOne();
        }
        return createDuelTeamFromPlayer(player);
    }

    public static DuelPlayer getDuelPlayerByPlayer(Player player) {
        for(DuelMatch duelMatch : duelManager.getDuelMatches()) {
            for(DuelPlayer duelPlayer : duelMatch.getTeamTwo().getDuelPlayersAsDuelPlayers()) {
                if(duelPlayer.getPlayerUUID().equals(player.getUniqueId())) return duelPlayer;
            }
            for(DuelPlayer duelPlayer : duelMatch.getTeamOne().getDuelPlayersAsDuelPlayers()) {
                if(duelPlayer.getPlayerUUID().equals(player.getUniqueId())) return duelPlayer;
            }
        }
        System.out.println("not a player?");
        return null;
    }

    public static DuelMatch getDuelMatchByPlayer(Player player) {
        return duelManager.getDuelMatchFromTeam(getDuelTeamByPlayer(player));
    }

    public static EnumMap<DuelSetting, Boolean> getDefaultSettings() {
        EnumMap<DuelSetting, Boolean> settings = Maps.newEnumMap(DuelSetting.class);
        for(DuelSetting value : DuelSetting.values()) {
            settings.put(value, value.isDefaultSetting());
        }
        return settings;
    }

    public static boolean isPlayerInDuel(Player player) {
        for(DuelMatch duelMatch : duelManager.getDuelMatches()) {
            if(duelMatch.getTeamTwo().getDuelPlayersAsPlayers().contains(player)) return true;
            if(duelMatch.getTeamOne().getDuelPlayersAsPlayers().contains(player)) return true;
        }
        return false;
    }

    public static void setPlayerDeadInDuel(Player player) {
        for(DuelMatch duelMatch : duelManager.getDuelMatches()) {
            if(duelMatch.getTeamTwo().getDuelPlayersAsPlayers().contains(player)) {
                for(DuelPlayer duelPlayersAsDuelPlayer : duelMatch.getTeamTwo().getDuelPlayersAsDuelPlayers()) {
                    if(!duelPlayersAsDuelPlayer.isDead() && duelPlayersAsDuelPlayer.getPlayerUUID() == player.getUniqueId()) {
                        duelPlayersAsDuelPlayer.setDead(true);}}}
            if(duelMatch.getTeamOne().getDuelPlayersAsPlayers().contains(player)) {
                for(DuelPlayer duelPlayersAsDuelPlayer : duelMatch.getTeamOne().getDuelPlayersAsDuelPlayers()) {
                    if(!duelPlayersAsDuelPlayer.isDead() && duelPlayersAsDuelPlayer.getPlayerUUID() == player.getUniqueId()) {
                        duelPlayersAsDuelPlayer.setDead(true);}}}
        }
    }

    public static void setPlayerDeadAndCheckForWin(Player player) {
        InventoryUtils.clearInventory(player);
        player.teleport(Bukkit.getWorld("world").getSpawnLocation());
        SoundUtils.tryPlayErrorSound(player);
        setPlayerDeadInDuel(player);
    }

    public static List<ItemStack> getItemsFromTeam(DuelTeam duelTeam) {
        List<ItemStack> itemStacks = new ArrayList<>();
        duelTeam.getDuelPlayersAsDuelPlayers().forEach(duelPlayer -> {
            itemStacks.addAll(Arrays.asList(duelPlayer.getInitialInventory()));
            itemStacks.add(duelPlayer.getHelmet());
            itemStacks.add(duelPlayer.getChestplate());
            itemStacks.add(duelPlayer.getLeggings());
            itemStacks.add(duelPlayer.getBoots());
        });
        return itemStacks.stream().filter(Objects::nonNull).filter(itemStack -> itemStack.getType() != Material.AIR).collect(Collectors.toList());
    }

    public static List<ItemStack> getItemsFromPlayer(DuelPlayer duelPlayer) {
        List<ItemStack> itemStacks = new ArrayList<>(Arrays.asList(duelPlayer.getInitialInventory()));
        itemStacks.add(duelPlayer.getHelmet());
        itemStacks.add(duelPlayer.getChestplate());
        itemStacks.add(duelPlayer.getLeggings());
        itemStacks.add(duelPlayer.getBoots());
        return itemStacks.stream().filter(Objects::nonNull).filter(itemStack -> itemStack.getType() != Material.AIR).collect(Collectors.toList());
    }

    public static DuelArena findOpenArena() {
        List<DuelArena> duelArenas = new ArrayList<>(DuelsPlugin.getInstance().getArenaRegister().getCacheValues());
        Collections.shuffle(duelArenas);
        for(DuelArena duelArena : duelArenas) {
            if(!duelArena.isActive()) return duelArena;
        }
        return null;
    }

    public static boolean isParticipant(Player player) {
        if(player == null || !player.isOnline()) return false;
        for(DuelMatch duelMatch : DuelsPlugin.getInstance().getDuelManager().getDuelMatches()) {
            if(duelMatch.getAllPlayers().contains(player)) return true;
        }
        return false;
    }
}
