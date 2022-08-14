package net.crankedpvp.gambling.crash.tasks;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.TitleUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.gambling.GamblingPlugin;
import net.crankedpvp.gambling.crash.manager.CrashManager;
import net.crankedpvp.gambling.crash.struct.CrashGame;
import net.crankedpvp.gambling.crash.struct.CrashGraph;
import net.crankedpvp.gambling.crash.struct.CrashPlayer;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Sound;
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
            if(crashManager.getCurrentCrashX() >= 8.8D) {
                plugin.getServer().getScheduler().cancelTask(this.crashTaskID);
                startMegaCounter();
                return;
            }
            finalizeCounter(0.03D);
        }, 0, 1L);
    }

    private void startMegaCounter() {
        this.crashTaskID = GamblingPlugin.getInstance().getServer().getScheduler().scheduleAsyncRepeatingTask(GamblingPlugin.getInstance(), () -> {
            if(crashManager.getCurrentCrashX() >= crashManager.getFinalCrashX()) {
                setGameFinished();
                return;
            }

            if(crashManager.getCurrentCrashX() >= 15D) {
                plugin.getServer().getScheduler().cancelTask(this.crashTaskID);
                startInsaneCounter();
                return;
            }

            finalizeCounter(0.04D);
        }, 0, 1L);
    }

    private void startInsaneCounter() {
        this.crashTaskID = GamblingPlugin.getInstance().getServer().getScheduler().scheduleAsyncRepeatingTask(GamblingPlugin.getInstance(), () -> {
            if(crashManager.getCurrentCrashX() >= crashManager.getFinalCrashX()) {
                setGameFinished();
                return;
            }

            finalizeCounter(0.05D);
        }, 0, 1L);
    }

    private void finalizeCounter(double multiplier) {
        crashManager.setCurrentCrashX(crashManager.getCurrentCrashX() + multiplier);

        String crashStarName = crashManager.getCurrentCrashX() < 1.98
                ? "&cCashout: &f" + decimalFormat.format(crashManager.getCurrentCrashX()) + "x"
                : "&aCashout: &f" + decimalFormat.format(crashManager.getCurrentCrashX()) + "x";

        ItemBuilder itemBuilder = new ItemBuilder(Material.NETHER_STAR,
                crashStarName);

        crashManager.getPlayersWithCrashInventoryGUIOpen().forEach(player -> {
            if(crashManager.hasBetted(player))
                itemBuilder.setLore(Arrays.asList("&aCashout: $" + decimalFormat.format(crashManager.getCurrentCrashX() * crashManager.getBets().get(player))));
            player.getOpenInventory().setItem(49, itemBuilder.colorize().build());
            player.updateInventory();
        });
    }

    private void setGameFinished() {

        if(crashManager.getFinalCrashX() >= 100) Bukkit.broadcastMessage("&6Crash &8| &eThe crash game just crashed at &6" + crashManager.getFinalCrashX());


        plugin.getServer().getScheduler().cancelTask(this.crashTaskID);
        plugin.getServer().getScheduler().runTaskLater(plugin, this::initializeGame, 20 * 7L); // 7 seconds
        setupCrashGame();

        crashManager.getRecentCrashes().add(crashManager.getFinalCrashX());
        if(crashManager.getRecentCrashes().size() >= 12) crashManager.getRecentCrashes().remove(0);

        this.crashManager.setActive(false);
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
            player.getOpenInventory().setItem(49, crashStar);
            player.getOpenInventory().setItem(26, itemBuilder.colorize().build());
            int[] test = new int[] {10, 11, 12, 13, 14, 15, 16,
            19, 20, 21, 22, 23, 24, 25, 28, 29, 30, 31, 32, 33, 34, 37, 38, 39, 40, 41, 42, 43};
            for(int test2 : test) {
                player.getOpenInventory().setItem(test2, null);
            }
            player.updateInventory();
        });

    }

    private void setupCrashGame() {
        List<CrashPlayer> crashPlayers = new ArrayList<>();
        crashManager.getCashedAt().forEach(((player, pair) -> crashPlayers.add(new CrashPlayer(
                player.getUniqueId(),
                pair.getRight(),
                pair.getLeft(),
                crashManager.getFinalCrashX()
        ))));
        crashManager.getBets().forEach((player, aDouble) -> crashPlayers.add(new CrashPlayer(player.getUniqueId(), aDouble, null, crashManager.getFinalCrashX())));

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
            crashManager.getPlayersWithCrashInventoryGUIOpen().remove(player);
            player.closeInventory();
            player.playSound(player.getLocation(), Sound.ITEM_BREAK, 4.0F, 4.0F);
            TitleUtils.sendTitle(player, CC.translate("&c&lCRASHED @ " + decimalFormat.format(crashManager.getFinalCrashX()) + "x"), CC.translate("&7&oBetter luck next time..."), 1, 3, 1);
        });
        crashManager.getBets().clear();
        crashManager.getCashedAt().clear();
    }


}
