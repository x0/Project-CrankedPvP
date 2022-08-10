package net.crankedpvp.gambling.coinflip.struct;


import com.google.common.collect.Lists;
import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.crankedpvp.crankedutils.utils.EconomyUtils;
import net.crankedpvp.crankedutils.utils.FactionUtils;
import net.crankedpvp.crankedutils.utils.SlotUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.SkullUtils;
import net.crankedpvp.gambling.GamblingPlugin;
import net.crankedpvp.gambling.coinflip.listeners.PlayerListener;
import net.minecraft.server.v1_8_R3.NBTTagCompound;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftItemStack;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.io.*;
import java.text.DecimalFormat;
import java.util.*;

public class CoinFlipManager {
    private final Set<CoinFlipMatch> coinFlipMatches = new HashSet<>();
    private Map<UUID, WinLossStats> winLossStats = new HashMap<>();
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();
    private File flipRecords;
    private final DecimalFormat format = new DecimalFormat("#,###");
    private final List<UUID> toggledNotifications = Lists.newArrayList();
    private final Map<UUID, UUID> previousOpponent = new HashMap<UUID, UUID>();
    private int alertAmount = 1000000;
    private double taxCollected = 0.0;
    private final DecimalFormat decimalFormat = new DecimalFormat("#.##");

    public void loadToggles() {
        List<String> toggles = GamblingPlugin.getInstance().getConfig().getStringList("toggles");
        for (String string : toggles) {
            try {
                this.toggledNotifications.add(UUID.fromString(string));
            }
            catch (Exception e) {
                Bukkit.getLogger().info("unable to load uuid in toggles: " + string);
                e.printStackTrace();
            }
        }
    }

    public void clearStats() throws IOException {
        this.winLossStats.clear();
        this.saveCoinFlipRecords();
        Bukkit.getLogger().info("Clearing all CoinFlip stats...");
    }

    public void saveToggles() {
        List<String> toggles = Lists.newArrayList();
        this.toggledNotifications.forEach(id -> toggles.add(id.toString()));
        GamblingPlugin.getInstance().getConfig().set("toggles", toggles);
        GamblingPlugin.getInstance().saveConfig();
    }

    public Inventory getLobbyInventory(Player player) {
        Inventory inventory = Bukkit.createInventory(null, SlotUtils.fitSlots((int)this.coinFlipMatches.stream().filter(match -> match.getMatchState() == CoinFlipMatch.MatchState.WAITING).count() + 2), "Coin Flip Matches");
        this.updateInventory(player, inventory);
        return inventory;
    }

    public void updateInventory(Player player, Inventory inventory) {
        inventory.clear();
        this.coinFlipMatches.forEach(match -> {
            String winLoss = null;
            if (match.getMatchState() != CoinFlipMatch.MatchState.WAITING) {
                return;
            }
            double balance = EconomyUtils.getBalance(player);
            WinLossStats stats = GamblingPlugin.getInstance().getCoinFlipManager().getWinLossStats().get(match.getStarterPlayer().getUniqueId());
            String string = stats == null ? "0 (0:0)" : (winLoss = (stats.getLosses() == 0 ? Integer.valueOf(stats.getWins()) : this.decimalFormat.format((double) stats.getWins() / (double) stats.getLosses())) + " (" + stats.getWins() + ":" + stats.getLosses() + ")");
            String dailyWinLoss = stats == null ? "0 (0:0)" : (stats.getDailyLosses() == 0 ? Integer.valueOf(stats.getDailyWins()) : this.decimalFormat.format((double) stats.getDailyWins() / (double) stats.getDailyLosses())) + " (" + stats.getDailyWins() + ":" + stats.getDailyLosses() + ")";
            ItemStack stack = new ItemBuilder(SkullUtils.getSkullFromPlayer(match.getStarterPlayer())).setName(FactionUtils.getFactionTag(player, match.getStarterPlayer()) + " " + ChatColor.BOLD.toString() + match.getStarterPlayer().getDisplayName()).setLore("", ChatColor.YELLOW + ChatColor.BOLD.toString() + "Wager", ChatColor.GRAY + " " + ChatColor.GRAY + ChatColor.BOLD + "$" + ChatColor.GRAY + this.format.format(match.getWager()), ChatColor.GRAY + ChatColor.ITALIC.toString() + " -5% Tax " + ChatColor.GRAY + "($" + this.format.format(match.getTax()) + ")", "", ChatColor.YELLOW + ChatColor.BOLD.toString() + "Color Chosen", match.getFirstColor().getName(), "", ChatColor.YELLOW + ChatColor.BOLD.toString() + "Recent Win/Loss Ratio", ChatColor.GRAY + " " + dailyWinLoss, "", ChatColor.YELLOW + ChatColor.BOLD.toString() + "Total Win/Loss Ratio", ChatColor.GRAY + " " + winLoss, "", balance >= match.getWager() ? ChatColor.GRAY + "Click to accept this coin flip wager" : ChatColor.GRAY + "You can " + ChatColor.RED + ChatColor.BOLD + "NOT" + ChatColor.GRAY + " afford this wager!").build();
            net.minecraft.server.v1_8_R3.ItemStack item = CraftItemStack.asNMSCopy(stack);
            NBTTagCompound tag = item.getTag();
            if (tag == null) {
                tag = new NBTTagCompound();
                item.setTag(tag);
            }
            tag.setString("wager", match.getStarterPlayer().getName());
            inventory.addItem(CraftItemStack.asCraftMirror(item));
        });
        inventory.setItem(inventory.getSize() - 2, new ItemBuilder(Material.BOOK, ChatColor.GREEN.toString() + ChatColor.BOLD + "Coin Flip Help", "", ChatColor.YELLOW + "/coinflip", ChatColor.GRAY + "View all active Coin Flip matches.", "", ChatColor.YELLOW + "/coinflip <amount>", ChatColor.GRAY + "Start a Coin Flip match with the given wager.", "", ChatColor.YELLOW + "/coinflip cancel", ChatColor.GRAY + "Cancel the pending Coin Flip match.", "", ChatColor.YELLOW + "/coinflip toggle", ChatColor.GRAY + "Toggle Coin Flip win notifications.", "", ChatColor.YELLOW + "/coinflip stats", ChatColor.GRAY + "View your Coinflip stats with /coinflip stats").build());
        inventory.setItem(inventory.getSize() - 1, new ItemBuilder(Material.CHEST, ChatColor.GREEN + ChatColor.BOLD.toString() + "Refresh", ChatColor.GRAY + "Click to refresh coinflip matches.").build());
    }

    public Inventory getCoinFlipSelectMenu(double wage, CoinColor picked) {
        Inventory inventory = Bukkit.createInventory(null, SlotUtils.fitSlots(CoinColor.values().length), "Choose a Color");
        for (CoinColor color : CoinColor.values()) {
            if (color.equals(picked)) continue;
            inventory.addItem(new ItemBuilder(Material.WOOL, 1, color.getDyeColor().getWoolData(), color.getName(), ChatColor.GRAY + "Click to select this color", ChatColor.GRAY + "and start the coin clip for", ChatColor.GREEN + ChatColor.BOLD.toString() + "$" + ChatColor.GREEN + this.format.format(wage)).build());
        }
        return inventory;
    }

    public CoinFlipMatch getMatch(Player player) {
        for (CoinFlipMatch match : this.coinFlipMatches) {
            if (!match.getStarterPlayer().equals(player) && (match.getSecondPlayer() == null || !match.getSecondPlayer().equals(player))) continue;
            return match;
        }
        return null;
    }

    public String getWinLossRatio(UUID uuid, String delimeter) {
        WinLossStats stats = this.winLossStats.get(uuid);
        if (stats == null) {
            return "0" + delimeter + "0";
        }
        return stats.getDailyWins() + delimeter + stats.getDailyLosses();
    }

    public void addWin(UUID uuid, UUID loser, double winnings, double tax) {
        WinLossStats stats = this.winLossStats.computeIfAbsent(uuid, k -> new WinLossStats());
        stats.setWins(stats.getWins() + 1);
        stats.setWinnings((long)((double)stats.getWinnings() + (winnings /= 2.0)));
        stats.setDailyWinnings((long)((double)stats.getDailyWinnings() + winnings));
        stats.setDailyWins(stats.getDailyWins() + 1);
        stats.setTaxesPaid((long)((double)stats.getTaxesPaid() + tax));
        this.taxCollected += tax;
        GamblingPlugin.getInstance().getConfig().set("taxCollected", this.taxCollected);
        GamblingPlugin.getInstance().saveConfig();
        UUID lastOppon = this.previousOpponent.get(uuid);
        if (lastOppon != null && lastOppon.equals(loser)) {
            return;
        }
        if (PlayerListener.hasSameIP(uuid, loser)) {
            Bukkit.getLogger().info("Skipping coinflip WIN contest tracking for " + uuid + " vs " + loser + " due to same IP Address.");
            return;
        }
        this.previousOpponent.put(uuid, loser);
        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "contest add " + uuid.toString() + " cfWon 1");
        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "contest add " + uuid.toString() + " cfMoneyWon " + Math.round(winnings));
    }

    public void addLoss(UUID uuid, UUID winner, double lost) {
        WinLossStats stats = this.winLossStats.computeIfAbsent(uuid, k -> new WinLossStats());
        stats.setLosses(stats.getLosses() + 1);
        stats.setLosings((long)((double)stats.getLosings() + lost));
        stats.setDailyLosings((long)((double)stats.getDailyLosings() + lost));
        stats.setDailyLosses(stats.getDailyLosses() + 1);
        stats.setTaxesPaid((long)((double)stats.getTaxesPaid() + lost * CoinFlipMatch.TAX));
        Player loserPlayer = Bukkit.getPlayer(uuid);
        /*if (loserPlayer != null) {
            Bukkit.getPluginManager().callEvent((Event)new CustomCosmicPlayerEvent(loserPlayer, "CF_LOSE", new Object[]{lost, winner}));
        } else {
            Bukkit.getPluginManager().callEvent((Event)new CustomCosmicPlayerEvent(uuid, "CF_LOSE", new Object[]{lost, winner}));
        }*/
        UUID lastOppon = this.previousOpponent.get(uuid);
        if (lastOppon != null && lastOppon.equals(winner)) {
            return;
        }
        if (PlayerListener.hasSameIP(uuid, winner)) {
            Bukkit.getLogger().info("Skipping coinflip loss contest tracking for " + uuid + " due to same IP Address.");
            return;
        }
        this.previousOpponent.put(uuid, winner);
        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "contest add " + uuid.toString() + " cfMoneyLoss " + Math.round(lost));
    }

    public void loadCoinFlips() throws IOException {
        String line;
        this.flipRecords = new File(GamblingPlugin.getInstance().getDataFolder(), "flipRecords.json");
        if (!this.flipRecords.exists()) {
            this.flipRecords.createNewFile();
        }
        StringBuilder jsonString = new StringBuilder();
        BufferedReader reader = new BufferedReader(new FileReader(this.flipRecords));
        while ((line = reader.readLine()) != null) {
            jsonString.append(line);
        }
        this.winLossStats = this.gson.fromJson(jsonString.toString(), new TypeToken<HashMap<UUID, WinLossStats>>(){}.getType());
        if (this.winLossStats == null) {
            this.winLossStats = new HashMap<UUID, WinLossStats>();
        }
        this.winLossStats.values().forEach(WinLossStats::clearDailyStats);
        this.alertAmount = GamblingPlugin.getInstance().getConfig().getInt("alertAmount");
        if (this.alertAmount == 0) {
            this.alertAmount = 1000000;
        }
        this.taxCollected = GamblingPlugin.getInstance().getConfig().getDouble("taxCollected");
    }

    public void saveCoinFlipRecords() throws IOException {
        String map = this.gson.toJson(this.winLossStats);
        FileWriter writer = new FileWriter(this.flipRecords);
        try {
            writer.write(map);
            writer.flush();
        }
        finally {
            if (Collections.singletonList(writer).get(0) != null) {
                writer.close();
            }
        }
    }

    public Set<CoinFlipMatch> getCoinFlipMatches() {
        return this.coinFlipMatches;
    }

    public Map<UUID, WinLossStats> getWinLossStats() {
        return this.winLossStats;
    }

    public List<UUID> getToggledNotifications() {
        return this.toggledNotifications;
    }

    public void setAlertAmount(int alertAmount) {
        this.alertAmount = alertAmount;
    }

    public int getAlertAmount() {
        return this.alertAmount;
    }

    public double getTaxCollected() {
        return this.taxCollected;
    }

    public void setTaxCollected(double taxCollected) {
        this.taxCollected = taxCollected;
    }
}

