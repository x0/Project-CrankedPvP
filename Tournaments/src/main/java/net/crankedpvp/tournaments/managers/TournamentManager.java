package net.crankedpvp.tournaments.managers;

import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.adminweapons.AdminWeaponsPlugin;
import net.crankedpvp.adminweapons.struct.AdminWeapon;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.ArmorSetRegister;
import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedenchants.struct.items.SoulGemBuilder;
import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedmasks.struct.MasksRegister;
import net.crankedpvp.crankedutils.enums.ArmorType;
import net.crankedpvp.crankedutils.events.ArmorEquipEvent;
import net.crankedpvp.crankedutils.utils.*;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.lootboxes.CrankedLootboxes;
import net.crankedpvp.staritems.StarItemsPlugin;
import net.crankedpvp.staritems.struct.StarItem;
import net.crankedpvp.teams.TeamsAPI;
import net.crankedpvp.teams.struct.Team;
import net.crankedpvp.tournaments.CrankedTournaments;
import net.crankedpvp.tournaments.api.TournamentAPI;
import net.crankedpvp.tournaments.objects.TournamentMatch;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.Potion;
import org.bukkit.potion.PotionType;

import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;

@Getter
public class TournamentManager {

    private final CrankedTournaments plugin;
    public TournamentManager(CrankedTournaments plugin) {
        this.plugin = plugin;
    }

    @Setter
    private StarItem starItem;
    @Setter
    private Mask mask;
    @Setter
    private AdminWeapon adminWeapon;
    @Setter
    private ArmorSet armorSet;

    @Setter
    private boolean active;
    @Setter
    private boolean joinable;
    @Setter
    private int tournamentTeamSize;
    @Setter
    public Queue<Team> teamQueue;
    @Setter
    private Location waitingRoomLocation;

    private final List<Player> tournamentParticipants = new ArrayList<>();
    private final List<Team> teamParticipants = new ArrayList<>();
    private final List<TournamentMatch> tournamentMatchList = new ArrayList<>();

    public void setupQueue() {
        teamParticipants.forEach(team -> teamQueue.enqueue(team));
    }

    public String getTournamentTeamSizeFixedString() {
        return tournamentTeamSize + "v" + tournamentTeamSize;
    }



    public void putNextPlayersInArenas() {

        Queue<Team> teamsInTournament = getTeamQueue();

        this.plugin.getArenaRegister().getArenas().values().forEach(arena -> {

            if(plugin.getTournamentManager().getTournamentParticipants().size() == plugin.getTournamentManager().getTournamentTeamSize()) {
                Team winningTeam = plugin.getTournamentManager().getTeamParticipants().get(0);
                List<Player> winners = TeamsAPI.getAllPlayersInTeam(winningTeam);
                Player winner = plugin.getTournamentManager().getTeamParticipants().get(0).getLeader();
                StringJoiner stringJoiner = new StringJoiner(", ");
                winners.forEach(member -> stringJoiner.add(member.getName()));
                Bukkit.broadcastMessage("");
                Bukkit.broadcastMessage(CC.translate("&c&lCranked&f&lPvP &8| &c&lTournaments"));
                Bukkit.broadcastMessage(CC.translate(" &f&l* &fWinning Team: &c" + winner.getName()));
                if(plugin.getTournamentManager().getTournamentTeamSize() != 1) {
                    Bukkit.broadcastMessage(CC.translate(" &f* Team Members: &c" + stringJoiner));
                }
                Bukkit.broadcastMessage("");
                winners.forEach(winningPlayer -> winningPlayer.getInventory().addItem(CrankedLootboxes.getInstance().getLootboxRegister().getLootbox(TournamentAPI.TOURNAMENT_LOOTBOX).createLootbox(1)));
                plugin.getTournamentManager().getTournamentMatchList().clear();
                plugin.getTournamentManager().getTeamQueue().clear();
                plugin.getTournamentManager().getTournamentParticipants().clear();
                plugin.getTournamentManager().setJoinable(false);
                plugin.getTournamentManager().setActive(false);
                winner.teleport(Bukkit.getWorld("world").getSpawnLocation());
                return;
            }

            if(!arena.isInUse() && teamsInTournament.size() >= 2) {
                if(plugin.getTournamentManager().getTournamentTeamSize() == 1) {

                    Player player1 = teamsInTournament.dequeue().getLeader();
                    Player player2 = teamsInTournament.dequeue().getLeader();

                    setupPlayer(player1, arena.getLocations().getLeft());
                    setupPlayer(player2, arena.getLocations().getRight());

                    arena.setCurrentlyFighting(new Pair<>(TeamsAPI.getTeamFromPlayer(player1), TeamsAPI.getTeamFromPlayer(player2)));
                    arena.setInUse(true);

                    this.plugin.getTournamentManager().getTournamentMatchList().add(new TournamentMatch(TeamsAPI.getTeamFromPlayer(player1), TeamsAPI.getTeamFromPlayer(player2), arena, plugin.getTournamentManager().getTournamentTeamSize(), plugin.getTournamentManager().getTournamentTeamSize()));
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

                this.plugin.getTournamentManager().getTournamentMatchList().add(new TournamentMatch(teamOne, teamTwo, arena, plugin.getTournamentManager().getTournamentTeamSize(), plugin.getTournamentManager().getTournamentTeamSize()));
           }


        });

    }

    private void setupPlayer(Player player, Location location) {
        player.teleport(location);
        giveLoot(player);
        player.setHealth(player.getMaxHealth());
    }

    private void giveLoot(Player player) {
        ArmorSet armorSet = this.armorSet == null ? ArmorSetRegister.getInstance().getArmorSetFromID("lucid") : this.armorSet;
        StarItem starItem = this.starItem == null ? StarItemsPlugin.getInstance().getStarItemManager().getStarItemFromID("blurredsoaker") : this.starItem;
        AdminWeapon adminWeapon = this.adminWeapon == null ? AdminWeaponsPlugin.getInstance().getAdminWeaponRegister().getAdminWeaponFromID("hofund") : this.adminWeapon;
        Mask mask = this.mask == null ? MasksRegister.getInstance().getMaskFromID("reindeer") : this.mask;

        List<ItemStack> finalItems = new ArrayList<>();
        List<ItemStack> items = armorSet.getSetItemsWithData();
        for(ItemStack itemStack : items) {
            ItemBuilder itemBuilder = new ItemBuilder(itemStack);
            itemBuilder.setName("&6&lTournament " + StringUtils.getProperCase(itemStack.getType().name().split("_")[1]));
            ItemStack finalItemStack = itemBuilder.colorize().build();
            EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(finalItemStack);
            for(String enchantName : GodsetUtils.enchantments.get(finalItemStack.getType().name().split("_")[1].toLowerCase())) {
                net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment enchantment = EnchantRegister.getInstance().getEnchantmentFromID(enchantName);
                enchantedItemBuilder.addEnchantment(enchantment, enchantment.getMax());
            }
            enchantedItemBuilder.sortEnchantLore();
            enchantedItemBuilder.setProtected(true);
            if(enchantedItemBuilder.hasEnchantment("gears")) enchantedItemBuilder.removeEnchantment("gears");

            ItemStack finalItem = enchantedItemBuilder.build();
            if(itemStack.getType() == Material.DIAMOND_HELMET) {
                ItemBuilder itemBuilder1 = new ItemBuilder(finalItem);
                itemBuilder1.addLore("&f&lSTAR ITEM: " + starItem.getDisplayName());
                itemBuilder1.addLore("&7&lATTACHED: " + mask.getDisplayName());
                NBTItem nbtItem = new NBTItem(itemBuilder1.colorize().build());
                nbtItem.setString("starItem", starItem.getID());
                NBTCompound cosmicData = nbtItem.getOrCreateCompound("cosmicData");
                cosmicData.setString("maskType", mask.getID());
                finalItem = nbtItem.getItem();
            }

            finalItems.add(finalItem);
        }
        player.getInventory().addItem(adminWeapon.buildItem());
        player.getInventory().setHelmet(finalItems.get(0));
        player.getInventory().setChestplate(finalItems.get(1));
        player.getInventory().setLeggings(finalItems.get(2));
        player.getInventory().setBoots(finalItems.get(3));
        player.getInventory().setItem(1, new ItemStack(Material.ENDER_PEARL, 16));
        player.getInventory().setItem(2, new SoulGemBuilder(25000).build());
        Potion splash = new Potion(PotionType.INSTANT_HEAL, 2);
        splash.setSplash(true);
        while(InventoryUtils.hasAvailableSlot(player)) {
            player.getInventory().addItem(splash.toItemStack(1));
        }
        ArmorEquipEvent armorEquipEvent1 = new ArmorEquipEvent(player, ArmorEquipEvent.EquipMethod.SHIFT_CLICK, ArmorType.BOOTS, new ItemStack(Material.AIR), finalItems.get(0));
        Bukkit.getServer().getPluginManager().callEvent(armorEquipEvent1);
        ArmorEquipEvent armorEquipEvent2 = new ArmorEquipEvent(player, ArmorEquipEvent.EquipMethod.SHIFT_CLICK, ArmorType.LEGGINGS, new ItemStack(Material.AIR), finalItems.get(1));
        Bukkit.getServer().getPluginManager().callEvent(armorEquipEvent2);
        ArmorEquipEvent armorEquipEvent3 = new ArmorEquipEvent(player, ArmorEquipEvent.EquipMethod.SHIFT_CLICK, ArmorType.CHESTPLATE, new ItemStack(Material.AIR), finalItems.get(2));
        Bukkit.getServer().getPluginManager().callEvent(armorEquipEvent3);
        ArmorEquipEvent armorEquipEvent4 = new ArmorEquipEvent(player, ArmorEquipEvent.EquipMethod.SHIFT_CLICK, ArmorType.HELMET, new ItemStack(Material.AIR), finalItems.get(3));
        Bukkit.getServer().getPluginManager().callEvent(armorEquipEvent4);

        Bukkit.getServer().getScheduler().runTaskLater(this.plugin, () -> PotionEffectUtils.bless(player), 1L);
    }



}
