package net.crankedpvp.gambling.crash.tasks;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.EconomyUtils;
import net.crankedpvp.crankedutils.utils.Pair;
import net.crankedpvp.crankedutils.utils.TitleUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.gambling.GamblingPlugin;
import net.crankedpvp.gambling.crash.CrashAPI;
import net.crankedpvp.gambling.crash.inventory.CrashInventory;
import net.crankedpvp.gambling.crash.manager.CrashManager;
import net.crankedpvp.gambling.crash.struct.CrashGame;
import net.crankedpvp.gambling.crash.struct.CrashGraph;
import net.crankedpvp.gambling.crash.struct.CrashPlayer;
import net.crankedpvp.gambling.data.GambleUser;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.text.DecimalFormat;
import java.util.*;

public class CrashTask {

    private final GamblingPlugin plugin;
    private final CrashManager crashManager;

    public CrashTask(GamblingPlugin plugin) {
        this.plugin = plugin;
        this.crashManager = plugin.getCrashManager();
    }

    private static final DecimalFormat decimalFormat = new DecimalFormat("#.##");
    private static final DecimalFormat moneyFormat = new DecimalFormat("#,###");

    private int crashTaskID;

    public void initializeGame() {
        this.crashManager.setActive(true);
        this.crashManager.randomizeFinalCrashX();
        crashManager.setCurrentCrashX(1.0D);
        plugin.getServer().getScheduler().cancelTask(this.crashTaskID);
        this.startSlowCounter();
    }


    private void startSlowCounter() {
        this.crashTaskID = plugin.getServer().getScheduler().scheduleAsyncRepeatingTask(plugin, () -> {
            if(crashManager.getCurrentCrashX() >= crashManager.getFinalCrashX()) {
                setGameFinished();
                return;
            }
            if(crashManager.getCurrentCrashX() >= 1.35D) {
                plugin.getServer().getScheduler().cancelTask(this.crashTaskID);
                startMediumCounter();
                return;
            }

            finalizeCounter(0.01D);
        }, 0L, 3L);
    }

    private void startMediumCounter() {
        this.crashTaskID = GamblingPlugin.getInstance().getServer().getScheduler().scheduleAsyncRepeatingTask(GamblingPlugin.getInstance(), () -> {
            if(crashManager.getCurrentCrashX() >= crashManager.getFinalCrashX()) {
                setGameFinished();
                return;
            }
            if(crashManager.getCurrentCrashX() >= 2.5D) {
                plugin.getServer().getScheduler().cancelTask(this.crashTaskID);
                startFastCounter();
                return;
            }

            finalizeCounter(0.01D);
        }, 0L, 2L);
    }

    private void startFastCounter() {
        this.crashTaskID = GamblingPlugin.getInstance().getServer().getScheduler().scheduleAsyncRepeatingTask(GamblingPlugin.getInstance(), () -> {
            if(crashManager.getCurrentCrashX() >= crashManager.getFinalCrashX()) {
                setGameFinished();
                return;
            }
            if(crashManager.getCurrentCrashX() >= 5.2D) {
                plugin.getServer().getScheduler().cancelTask(this.crashTaskID);
                startUltraCounter();
                return;
            }

            finalizeCounter(0.02D);
        }, 0L, 2L);
    }

    private void startUltraCounter() {
        this.crashTaskID = GamblingPlugin.getInstance().getServer().getScheduler().scheduleAsyncRepeatingTask(GamblingPlugin.getInstance(), () -> {
            if(crashManager.getCurrentCrashX() >= crashManager.getFinalCrashX()) {
                setGameFinished();
                return;
            }
            if(crashManager.getCurrentCrashX() >= 7.8D) {
                plugin.getServer().getScheduler().cancelTask(this.crashTaskID);
                startMegaCounter();
                return;
            }
            finalizeCounter(0.02D);
        }, 0L, 1L);
    }

    private void startMegaCounter() {
        this.crashTaskID = GamblingPlugin.getInstance().getServer().getScheduler().scheduleAsyncRepeatingTask(GamblingPlugin.getInstance(), () -> {
            if(crashManager.getCurrentCrashX() >= crashManager.getFinalCrashX()) {
                setGameFinished();
                return;
            }

            if(crashManager.getCurrentCrashX() >= 13D) {
                plugin.getServer().getScheduler().cancelTask(this.crashTaskID);
                startInsaneCounter();
                return;
            }

            finalizeCounter(0.04D);
        }, 0L, 1L);
    }

    private void startInsaneCounter() {
        this.crashTaskID = GamblingPlugin.getInstance().getServer().getScheduler().scheduleAsyncRepeatingTask(GamblingPlugin.getInstance(), () -> {
            if(crashManager.getCurrentCrashX() >= crashManager.getFinalCrashX()) {
                setGameFinished();
                return;
            }

            if(crashManager.getCurrentCrashX() >= 23D) {
                plugin.getServer().getScheduler().cancelTask(this.crashTaskID);
                startNutsCounter();
                return;
            }

            finalizeCounter(0.07D);
        }, 0L, 1L);
    }

    private void startNutsCounter() {
        this.crashTaskID = GamblingPlugin.getInstance().getServer().getScheduler().scheduleAsyncRepeatingTask(GamblingPlugin.getInstance(), () -> {
            if(crashManager.getCurrentCrashX() >= crashManager.getFinalCrashX()) {
                setGameFinished();
                return;
            }

            if(crashManager.getCurrentCrashX() >= 41D) {
                plugin.getServer().getScheduler().cancelTask(this.crashTaskID);
                startWTFCounter();
                return;
            }

            finalizeCounter(0.105D);
        }, 0L, 1L);
    }

    private void startWTFCounter() {
        this.crashTaskID = GamblingPlugin.getInstance().getServer().getScheduler().scheduleAsyncRepeatingTask(GamblingPlugin.getInstance(), () -> {
            if(crashManager.getCurrentCrashX() >= crashManager.getFinalCrashX()) {
                setGameFinished();
                return;
            }

            if(crashManager.getCurrentCrashX() >= 83D) {
                plugin.getServer().getScheduler().cancelTask(this.crashTaskID);
                startDemonCounter();
                return;
            }

            finalizeCounter(0.153D);
        }, 0L, 1L);
    }

    private void startDemonCounter() {
        this.crashTaskID = GamblingPlugin.getInstance().getServer().getScheduler().scheduleAsyncRepeatingTask(GamblingPlugin.getInstance(), () -> {
            if(crashManager.getCurrentCrashX() >= crashManager.getFinalCrashX()) {
                setGameFinished();
                return;
            }

            if(crashManager.getCurrentCrashX() >= 150D) {
                plugin.getServer().getScheduler().cancelTask(this.crashTaskID);
                startLastCounter();
                return;
            }

            finalizeCounter(0.312D);
        }, 0L, 1L);
    }

    private void startLastCounter() {
        this.crashTaskID = GamblingPlugin.getInstance().getServer().getScheduler().scheduleAsyncRepeatingTask(GamblingPlugin.getInstance(), () -> {
            if(crashManager.getCurrentCrashX() >= crashManager.getFinalCrashX()) {
                setGameFinished();
                return;
            }

            finalizeCounter(0.793D);
        }, 0L, 1L);
    }

    private void finalizeCounter(double multiplier) {
        crashManager.setCurrentCrashX(crashManager.getCurrentCrashX() + multiplier);

        String crashStarName = crashManager.getCurrentCrashX() < 1.98
                ? "&cCashout: &f" + decimalFormat.format(crashManager.getCurrentCrashX()) + "x"
                : "&aCashout: &f" + decimalFormat.format(crashManager.getCurrentCrashX()) + "x";

        ItemBuilder itemBuilder = new ItemBuilder(Material.NETHER_STAR,
                crashStarName);

        crashManager.getPlayersWithCrashInventoryGUIOpen().forEach(player -> {
            if(CrashAPI.playerHasCrashGUIOpen(player)) {
                if(crashManager.hasBetted(player))
                    itemBuilder.setLore(Collections.singletonList("&aCashout: $" + moneyFormat.format(crashManager.getCurrentCrashX() * crashManager.getBets().get(player))));
                player.getOpenInventory().setItem(49, itemBuilder.colorize().build());
                player.updateInventory();
            }
        });

        crashManager.getBets().entrySet().removeIf(this::checkIfPlayerIsAtAutoPayout);

    }

    private boolean checkIfPlayerIsAtAutoPayout(Map.Entry<Player, Double> playerDoubleEntry) {
        Player player = playerDoubleEntry.getKey();
        GambleUser gamblePlayer = plugin.getGambleManager().getGambleUser(player.getUniqueId());
        if(crashManager.getCurrentCrashX() >= gamblePlayer.getCrashAutoPayout()) {


            double moneyBetted = crashManager.getBets().get(player);
            double cashedOutAmount = moneyBetted * gamblePlayer.getCrashAutoPayout();
            EconomyUtils.depositBalance(player, cashedOutAmount);
            player.sendMessage(CC.translate("&6Crash &8| &eYou have cashed out for &a$" + moneyFormat.format(cashedOutAmount) + " &eusing auto payout"));
            player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 3.0F, 3.0F);
            crashManager.getCashedAt().put(player, new Pair<>(gamblePlayer.getCrashAutoPayout(), moneyBetted));

            List<String> lore = new ArrayList<>();
            lore.add("&fBet: &a$" + moneyFormat.format(moneyBetted));
            lore.add("&fCashed Out: &a" + decimalFormat.format(gamblePlayer.getCrashAutoPayout()) + "x");
            lore.add("&fCashed Amount: &a$" + moneyFormat.format(cashedOutAmount));
            ItemBuilder cashedOutBuilder = new ItemBuilder(Material.STAINED_GLASS_PANE, 1, (short) 5,
                    "&fPlayer: &a" + player.getName());
            cashedOutBuilder.setLore(lore);
            cashedOutBuilder.setGlowing();

            setPlayerCashedOutInGUI(player, cashedOutBuilder.colorize().build());

            return true;
        }

        return false;
    }

    private void setPlayerCashedOutInGUI(Player player, ItemStack itemStack) {
        crashManager.getPlayersWithCrashInventoryGUIOpen().forEach(loopPlayer -> {
            if(CrashAPI.playerHasCrashGUIOpen(loopPlayer)) {
                Inventory inventory = loopPlayer.getOpenInventory().getTopInventory();
                for(int i = 0; i < 50; i++) {
                    if(inventory.getItem(i) == null || inventory.getItem(i).getType() == Material.AIR) continue;
                    String toLookIn = ChatColor.stripColor(inventory.getItem(i).getItemMeta().getDisplayName());
                    if(!toLookIn.contains(":")) continue;
                    toLookIn = toLookIn.split(": ")[1];
                    if(Objects.equals(toLookIn, player.getName())) {
                        inventory.setItem(i, itemStack);
                        loopPlayer.updateInventory();
                    }
                }
            }
        });
    }

    private void setGameFinished() {

        if(crashManager.getFinalCrashX() >= 10) {
            int playersEntered = 0;
            int playersCashedOut = 0;
            playersEntered += crashManager.getBets().size();
            playersEntered += crashManager.getCashedAt().size();
            playersCashedOut += crashManager.getCashedAt().size();

            Bukkit.broadcastMessage("");
            Bukkit.broadcastMessage(CC.translate("&cCranked Crash"));
            String lastCrash = crashManager.getFinalCrashX() > 100 ? " &fLast Crash: &4" : " &fLast Crash: &c";
            Bukkit.broadcastMessage(CC.translate( lastCrash + decimalFormat.format(crashManager.getFinalCrashX()) + "x"));
            Bukkit.broadcastMessage(CC.translate(" &fPlayers Entered: " + playersEntered));
            Bukkit.broadcastMessage(CC.translate(" &fPlayers Cashed Out: " + playersCashedOut));
            Bukkit.broadcastMessage("");
        }


        plugin.getServer().getScheduler().cancelTask(this.crashTaskID);
        plugin.getServer().getScheduler().runTaskLater(plugin, this::initializeGame, 20 * 7L); // 7 seconds
        setupCrashGame();

        crashManager.getRecentCrashes().add(crashManager.getFinalCrashX());
        if(crashManager.getRecentCrashes().size() >= 12) crashManager.getRecentCrashes().remove(0);

        this.crashManager.setActive(false);

        crashedGUI();

    }

    private void crashedGUI() {
        String crashStarName = "&c&lCRASH @ " + decimalFormat.format(crashManager.getFinalCrashX()) + "x";

        ItemStack crashStar = new ItemBuilder(Material.BARRIER,
                crashStarName,
                "&7&oA new game will be starting soon...").colorize().build();

        ItemBuilder itemBuilder = new ItemBuilder(Material.REDSTONE,
                "&cLast 10 Crashes");
        for (int crashNumber = this.crashManager.getRecentCrashes().size(); crashNumber > 1; crashNumber--) {
            double crash = this.crashManager.getRecentCrashes().get(crashNumber-1);
            String line = crash > 1.98 ? "&fCrash #" + (crashNumber-1) + ": &a" + decimalFormat.format(crash) + "x" : "&fCrash #" + (crashNumber-1) + ": &c" + decimalFormat.format(crash) + "x";
            itemBuilder.addLoreLine(line);
        }

        crashManager.getPlayersWithCrashInventoryGUIOpen().forEach(player -> {
            if(CrashAPI.playerHasCrashGUIOpen(player)) {
                player.getOpenInventory().setItem(49, crashStar);
                player.getOpenInventory().setItem(26, itemBuilder.colorize().build());
                int[] test = new int[]{10, 11, 12, 13, 14, 15, 16,
                        19, 20, 21, 22, 23, 24, 25, 28, 29, 30, 31, 32, 33, 34, 37, 38, 39, 40, 41, 42, 43};
                for(int test2 : test) {
                    player.getOpenInventory().setItem(test2, null);
                }
                player.updateInventory();
            }
        });
    }

    private void setupCrashGame() {
        List<CrashPlayer> crashPlayers = new ArrayList<>();
        crashManager.getCashedAt().forEach((player, pair) -> {
            CrashPlayer crashPlayer = new CrashPlayer(
                    player.getUniqueId(),
                    pair.getRight(),
                    pair.getLeft(),
                    crashManager.getFinalCrashX());
            crashPlayers.add(crashPlayer);

            GambleUser gambleUser = plugin.getGambleManager().getGambleUser(player.getUniqueId());
            gambleUser.addCrashWin(crashPlayer.getWinnings());
        });

        crashManager.getBets().forEach((player, bet) -> {
            CrashPlayer crashPlayer =  new CrashPlayer(player.getUniqueId(), bet, null, crashManager.getFinalCrashX());
            crashPlayers.add(crashPlayer);
            GambleUser gambleUser = plugin.getGambleManager().getGambleUser(player.getUniqueId());
            gambleUser.addCrashLoss(crashPlayer.getMoney());
        });

        List<CrashGame> crashGames = new ArrayList<>();
        CrashGame crashGame = new CrashGame(UUID.randomUUID(), crashPlayers, crashManager.getFinalCrashX());
        crashGames.add(crashGame);

        crashPlayers.stream()
                .filter(crashPlayer -> crashPlayer.getMoney() != null)
                .map(CrashPlayer::getPlayerUUID)
                .forEach(playerUUID -> {

                    if(crashManager.getPlayerCrashGraphMap().containsKey(playerUUID)) {
                        if(!crashManager.getPlayerCrashGraphMap().get(playerUUID).getCrashGames().isEmpty()) {
                            crashManager.getPlayerCrashGraphMap().get(playerUUID).getCrashGames().add(crashGame);
                            return;
                        }
                        crashManager.getPlayerCrashGraphMap().get(playerUUID).setCrashGames(crashGames);
                        return;
                    }
                    crashManager.getPlayerCrashGraphMap().put(playerUUID, new CrashGraph(playerUUID, crashGames));
                });

        crashManager.getBets().keySet().forEach(player -> {
            if(CrashAPI.playerHasCrashGUIOpen(player)) {
                crashManager.getPlayersWithCrashInventoryGUIOpen().remove(player);
                player.closeInventory();
            }

            GambleUser gambleUser = plugin.getGambleManager().getGambleUser(player.getUniqueId());
            if(gambleUser.isCrashSound()) player.playSound(player.getLocation(), Sound.ITEM_BREAK, 4.0F, 4.0F);
            TitleUtils.sendTitle(player, CC.translate("&c&lCRASHED @ " + decimalFormat.format(crashManager.getFinalCrashX()) + "x"), CC.translate("&7&oBetter luck next time..."), 1, 3, 1);

        });
        crashManager.getBets().clear();
        crashManager.getCashedAt().clear();

        crashManager.getWaitingToJoinCrash().forEach((player, bet) -> {
            if(player.isOnline()) {
                if(EconomyUtils.hasBalance(player, bet)) {

                    EconomyUtils.withdrawBalance(player, bet);
                    crashManager.getBets().put(player, bet);
                    crashManager.getLastBets().put(player, bet);

                    player.sendMessage(CC.translate("&aYou have joined the crash game with $" + moneyFormat.format(bet)));
                    player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);

                    plugin.getServer().getScheduler().runTaskLater(plugin, () -> {

                        List<Player> playersWithCrashGUIOpen = new ArrayList<>();
                        crashManager.getBets().keySet().forEach(bettedPlayer -> {
                            if(CrashAPI.playerHasCrashGUIOpen(bettedPlayer)) playersWithCrashGUIOpen.add(bettedPlayer);
                        });

                        playersWithCrashGUIOpen.remove(player);

                        if(!playersWithCrashGUIOpen.contains(player)) {
                            CrashInventory crashInventory = new CrashInventory(player);
                            crashInventory.getUI().open(player);
                        }

                        playersWithCrashGUIOpen.forEach(loopPlayer -> updateInventoryWithNewPlayer(loopPlayer, player, bet));
                    }, 1L);
                }
            }
        });
        crashManager.getWaitingToJoinCrash().clear();
    }

    private void updateInventoryWithNewPlayer(Player updateFor, Player toUpdateWith, double bet) {
        ItemBuilder itemBuilder = new ItemBuilder(Material.SKULL_ITEM, 1, (short) 3,
                "&fPlayer: &a" + toUpdateWith.getName(),
                "&fBet: &a$" + moneyFormat.format(bet)).setSkullOwner(toUpdateWith.getName());
        Inventory inventory = updateFor.getOpenInventory().getTopInventory();
        inventory.addItem(itemBuilder.colorize().build());

    }


}
