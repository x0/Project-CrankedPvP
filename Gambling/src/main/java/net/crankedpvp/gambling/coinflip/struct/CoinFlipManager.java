package net.crankedpvp.gambling.coinflip.struct;


import lombok.Getter;
import net.crankedpvp.crankedutils.utils.EconomyUtils;
import net.crankedpvp.crankedutils.utils.FactionUtils;
import net.crankedpvp.crankedutils.utils.SlotUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.SkullUtils;
import net.crankedpvp.gambling.GamblingPlugin;
import net.crankedpvp.gambling.data.GambleUser;
import net.minecraft.server.v1_8_R3.NBTTagCompound;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftItemStack;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.text.DecimalFormat;
import java.util.*;

@Getter
public class CoinFlipManager {
    private final Set<CoinFlipMatch> coinFlipMatches = new HashSet<>();
    private final Map<UUID, UUID> previousOpponent = new HashMap<UUID, UUID>();
    private int alertAmount = 10000;
    private final DecimalFormat decimalFormat = new DecimalFormat("#.##");
    private final DecimalFormat format = new DecimalFormat("#,###");

    public CoinFlipMatch getMatch(Player player) {
        for (CoinFlipMatch match : this.coinFlipMatches) {
            if (!match.getStarterPlayer().equals(player) && (match.getSecondPlayer() == null || !match.getSecondPlayer().equals(player))) continue;
            return match;
        }
        return null;
    }

    public void addWin(UUID uuid, double winnings, double tax) {
        GambleUser gambleUser = GamblingPlugin.getInstance().getGambleManager().getGambleUser(uuid);
        gambleUser.addCoinflipTax(tax);
        gambleUser.addCoinflipWin(winnings);
    }

    public void addLoss(UUID uuid, double lost) {
        GambleUser gambleUser = GamblingPlugin.getInstance().getGambleManager().getGambleUser(uuid);
        gambleUser.addCoinflipLoss(lost);
    }

    public Inventory getLobbyInventory(Player player) {
        Inventory inventory = Bukkit.createInventory(null, SlotUtils.fitSlots((int)this.coinFlipMatches.stream().filter(match -> match.getMatchState() == CoinFlipMatch.MatchState.WAITING).count() + 2), "Coin Flip Matches");
        this.updateInventory(player, inventory);
        return inventory;
    }

    public void updateInventory(Player player, Inventory inventory) {
        inventory.clear();
        this.coinFlipMatches.forEach(match -> {
            if (match.getMatchState() != CoinFlipMatch.MatchState.WAITING) {
                return;
            }
            double balance = EconomyUtils.getBalance(player);
            GambleUser gambleUser = GamblingPlugin.getInstance().getGambleManager().getGambleUser(match.getStarterPlayer().getUniqueId());
            String winLoss = gambleUser == null ? "0 (0:0)" : (gambleUser.getCoinflipLosses() == 0 ? Integer.valueOf(gambleUser.getCoinflipWins()) : this.decimalFormat.format((double) gambleUser.getCoinflipWins() / (double) gambleUser.getCoinflipLosses())) + " (" + gambleUser.getCoinflipWins() + ":" + gambleUser.getCoinflipLosses() + ")";
            ItemStack stack = new ItemBuilder(SkullUtils.getSkullFromPlayer(match.getStarterPlayer()))
                    .setName(FactionUtils.getFactionTag(player, match.getStarterPlayer()) + " " + ChatColor.BOLD.toString() + match.getStarterPlayer().getDisplayName())
                    .setLore("", ChatColor.YELLOW + ChatColor.BOLD.toString() + "Wager", ChatColor.GRAY + " " + ChatColor.GRAY + ChatColor.BOLD + "$" + ChatColor.GRAY + this.format.format(match.getWager()), ChatColor.GRAY + ChatColor.ITALIC.toString() + " -5% Tax " + ChatColor.GRAY + "($" + this.format.format(match.getTax()) + ")", "", ChatColor.YELLOW + ChatColor.BOLD.toString() + "Color Chosen", match.getFirstColor().getName(), "", ChatColor.YELLOW + ChatColor.BOLD.toString() + "Total Win/Loss Ratio", ChatColor.GRAY + " " + winLoss, "", balance >= match.getWager() ? ChatColor.GRAY + "Click to accept this coin flip wager" : ChatColor.GRAY + "You can " + ChatColor.RED + ChatColor.BOLD + "NOT" + ChatColor.GRAY + " afford this wager!")
                    .build();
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

    public void onDisable() {
        for (CoinFlipMatch active : getCoinFlipMatches()) {
            if (active.getMatchState() == CoinFlipMatch.MatchState.WAITING) {
                if (active.getStarterPlayer() == null) continue;
                EconomyUtils.depositBalance(active.getStarterPlayer(), active.getWager());
                Bukkit.getLogger().info("Depositing $" + active.getWager() + " to " + active.getStarterPlayer().getName() + " due to reload...");
                continue;
            }
            if (active.getMatchState() == CoinFlipMatch.MatchState.DONE) continue;
            if (active.getStarterPlayer() != null) {
                EconomyUtils.depositBalance(active.getStarterPlayer(), active.getWager());
                Bukkit.getLogger().info("Depositing $" + active.getWager() + " to " + active.getStarterPlayer().getName() + " due to reload...");
            }
            if (active.getSecondPlayer() == null) continue;
            EconomyUtils.depositBalance(active.getSecondPlayer(), active.getWager());
            Bukkit.getLogger().info("Depositing $" + active.getWager() + " to " + active.getSecondPlayer().getName() + " due to reload...");
        }
        getCoinFlipMatches().clear();
    }
}

