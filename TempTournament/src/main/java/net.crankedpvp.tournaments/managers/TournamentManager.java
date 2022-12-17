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
import net.crankedpvp.storageutils.StorageUtils;
import net.crankedpvp.storageutils.utils.SaveLoadManager;
import net.crankedpvp.tournaments.CrankedTournaments;
import net.crankedpvp.tournaments.objects.TournamentMatch;
import net.crankedpvp.tournaments.objects.TournamentPlayer;
import net.crankedpvp.tournaments.utils.*;

import net.crankedpvp.tournaments.utils.Queue;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.Potion;
import org.bukkit.potion.PotionType;
import net.crankedpvp.tournaments.utils.Pair;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class TournamentManager extends SaveLoadManager<TournamentPlayer> {

    private final CrankedTournaments astroTournamentsPlugin;

    private final List<TournamentPlayer> tournamentParticipants;
    private final List<TournamentMatch> tournamentMatchList;
    public Queue<TournamentPlayer> playerQueue;


    private StarItem starItem;
    private Mask mask;
    private AdminWeapon adminWeapon;
    private ArmorSet armorSet;

    private boolean active;
    private boolean joinable;
    private Location waitingRoomLocation;

    public TournamentManager(CrankedTournaments astroTournamentsPlugin) {
        super(astroTournamentsPlugin, StorageUtils.getInstance().getGson(), "data/", TournamentPlayer.class);
        this.astroTournamentsPlugin = astroTournamentsPlugin;
        this.tournamentMatchList = new ArrayList<>();
        this.tournamentParticipants = new ArrayList<>();
    }


    public void setupQueue() {
        tournamentParticipants.forEach(player -> {
            playerQueue.enqueue(player);
        });
    }

    public TournamentPlayer getTournamentPlayer(UUID uuid) {
        if (!containsKey(uuid.toString())) {
            TournamentPlayer tournamentPlayer = new TournamentPlayer(uuid);
            addToCache(tournamentPlayer);
        }
        return getFromCache(uuid.toString());
    }


    public void putNextPlayersInArenas() {

        Queue<TournamentPlayer> playersInTournament = getPlayerQueue();

        this.astroTournamentsPlugin.getArenaRegister().getArenas().values().forEach(arena -> {

            if (astroTournamentsPlugin.getTournamentManager().getTournamentParticipants().size() == 1) {
                TournamentPlayer winnerTournamentPlayer = astroTournamentsPlugin.getTournamentManager().getTournamentParticipants().get(0);
                Player winner = winnerTournamentPlayer.getPlayer();
                Bukkit.broadcastMessage("");
                Bukkit.broadcastMessage(Utils.fixColor("&c&lCranked&f&lPvP &c&lTournaments"));
                Bukkit.broadcastMessage(Utils.fixColor(" &f&l* &fTournament Winner: &e" + winner.getName()));
                Bukkit.broadcastMessage("");
                astroTournamentsPlugin.getTournamentManager().getTournamentMatchList().clear();
                astroTournamentsPlugin.getTournamentManager().getPlayerQueue().clear();
                astroTournamentsPlugin.getTournamentManager().getTournamentParticipants().clear();
                astroTournamentsPlugin.getTournamentManager().setJoinable(false);
                astroTournamentsPlugin.getTournamentManager().setActive(false);
                winner.teleport(Bukkit.getWorld("world").getSpawnLocation(), PlayerTeleportEvent.TeleportCause.UNKNOWN);
                winner.getInventory().addItem(CrankedLootboxes.getInstance().getLootboxRegister().getLootbox("tournament_lootbox").createLootbox(1));
                winnerTournamentPlayer.increaseWins();
                winnerTournamentPlayer.setInTournament(false);
                return;
            }

            if (!arena.isInUse() && playersInTournament.size() >= 2) {

                TournamentPlayer player1 = playersInTournament.dequeue();
                TournamentPlayer player2 = playersInTournament.dequeue();
                arena.setCurrentlyFighting(new Pair<>(player1, player2));
                arena.setInUse(true);
                this.astroTournamentsPlugin.getTournamentManager().getTournamentMatchList().add(new TournamentMatch(player1, player2, arena));
                Bukkit.getScheduler().runTaskLater(astroTournamentsPlugin, ()-> {
                    setupPlayer(player1, arena.getLocations().getLeft());
                    setupPlayer(player2, arena.getLocations().getRight());
                }, 40L);
            }
        });

    }

    private void setupPlayer(TournamentPlayer tournamentPlayer, Location location) {
        Player player = tournamentPlayer.getPlayer();
        player.closeInventory();
        player.teleport(location, PlayerTeleportEvent.TeleportCause.UNKNOWN);
        player.setHealth(20);
        player.setFlying(false);
        player.setAllowFlight(false);
        giveItems(tournamentPlayer);
        Bukkit.getScheduler().runTaskLater(astroTournamentsPlugin, () -> {
            PotionEffectUtils.bless(player);
        }, 100L);
    }

    private void giveItems(TournamentPlayer tmPlayer) {
        ArmorSet armorSet = this.armorSet == null ? ArmorSetRegister.getInstance().getArmorSetFromID("lucid") : this.armorSet;
        StarItem starItem = this.starItem == null ? StarItemsPlugin.getInstance().getStarItemManager().getStarItemFromID("blurredsoaker") : this.starItem;
        AdminWeapon adminWeapon = this.adminWeapon == null ? AdminWeaponsPlugin.getInstance().getAdminWeaponRegister().getAdminWeaponFromID("hofund") : this.adminWeapon;
        Mask mask = this.mask == null ? MasksRegister.getInstance().getMaskFromID("reindeer") : this.mask;

        List<ItemStack> finalItems = new ArrayList<>();
        List<ItemStack> items = armorSet.getSetItemsWithData();
        for(ItemStack itemStack : items) {
            net.crankedpvp.crankedutils.utils.items.ItemBuilder itemBuilder = new net.crankedpvp.crankedutils.utils.items.ItemBuilder(itemStack);
            itemBuilder.setName("&c&lTournament " + StringUtils.getProperCase(itemStack.getType().name().split("_")[1]));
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
                net.crankedpvp.crankedutils.utils.items.ItemBuilder itemBuilder1 = new ItemBuilder(finalItem);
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

        Player player = tmPlayer.getPlayer();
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

        Bukkit.getServer().getScheduler().runTaskLater(CrankedTournaments.instance, () -> PotionEffectUtils.bless(player), 1L);
    }

    public void end() {
        for (TournamentPlayer tournamentPlayer : getTournamentParticipants()) {
            Utils.emptyInventory(tournamentPlayer.getPlayer());
            tournamentPlayer.setInTournament(false);
            tournamentPlayer.getPlayer().teleport(Bukkit.getWorld("world").getSpawnLocation(), PlayerTeleportEvent.TeleportCause.UNKNOWN);
            tournamentPlayer.getPlayer().sendMessage(CC.translate("&c&l(!)&c The tournament has been force ended and you have been teleported to spawn!"));
        }
        astroTournamentsPlugin.getTournamentManager().getTournamentParticipants().clear();
        astroTournamentsPlugin.getTournamentManager().getTournamentMatchList().clear();
        astroTournamentsPlugin.getTournamentManager().getPlayerQueue().clear();


        astroTournamentsPlugin.getTournamentManager().setActive(false);
        astroTournamentsPlugin.getTournamentManager().setJoinable(false);
    }


}
