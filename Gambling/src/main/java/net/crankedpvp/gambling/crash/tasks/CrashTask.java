package net.crankedpvp.gambling.crash.tasks;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.gambling.GamblingPlugin;
import net.crankedpvp.gambling.crash.manager.CrashManager;
import net.crankedpvp.gambling.crash.struct.CrashGame;
import net.crankedpvp.gambling.crash.struct.CrashGraph;
import net.crankedpvp.gambling.crash.struct.CrashPlayer;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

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
        crashManager.setCurrentCrashX(1.0D);
        plugin.getServer().getScheduler().cancelTask(this.crashTaskID);
        this.startSlowCounter();
        this.crashManager.setActive(true);
    }


    private void startSlowCounter() {
        this.crashTaskID = plugin.getServer().getScheduler().scheduleAsyncRepeatingTask(plugin, () -> {
            if(crashManager.getCurrentCrashX() >= crashManager.getFinalCrashX()) {
                setGameFinished();
                return;
            }
            if(crashManager.getCurrentCrashX() >= 2D) {
                plugin.getServer().getScheduler().cancelTask(this.crashTaskID);
                startMediumCounter();
                return;
            }

            finalizeCounter();
        }, 4L, 0L);
    }

    private void startMediumCounter() {
        this.crashTaskID = GamblingPlugin.getInstance().getServer().getScheduler().scheduleAsyncRepeatingTask(GamblingPlugin.getInstance(), () -> {
            if(crashManager.getCurrentCrashX() >= crashManager.getFinalCrashX()) {
                setGameFinished();
                return;
            }
            if(crashManager.getCurrentCrashX() >= 4.4D) {
                plugin.getServer().getScheduler().cancelTask(this.crashTaskID);
                startFastCounter();
                return;
            }

            finalizeCounter();
        }, 2L, 0L);
    }

    private void startFastCounter() {
        this.crashTaskID = GamblingPlugin.getInstance().getServer().getScheduler().scheduleAsyncRepeatingTask(GamblingPlugin.getInstance(), () -> {
            if(crashManager.getCurrentCrashX() >= crashManager.getFinalCrashX()) {
                setGameFinished();
                return;
            }
            if(crashManager.getCurrentCrashX() >= 8.5D) {
                plugin.getServer().getScheduler().cancelTask(this.crashTaskID);
                startUltraCounter();
                return;
            }

            finalizeCounter();
        }, 1L, 0L);
    }

    private void startUltraCounter() {
        this.crashTaskID = GamblingPlugin.getInstance().getServer().getScheduler().scheduleAsyncRepeatingTask(GamblingPlugin.getInstance(), () -> {
            if(crashManager.getCurrentCrashX() >= crashManager.getFinalCrashX()) {
                setGameFinished();
                return;
            }

            finalizeCounter();
        }, 1L / 3, 0L);
    }

    private void finalizeCounter() {
        double multiplier = 0.01D;
        crashManager.setCurrentCrashX(crashManager.getCurrentCrashX() + multiplier);

        String crashStarName = crashManager.getCurrentCrashX() < 1.98
                ? "&cCashout: &f" + decimalFormat.format(crashManager.getCurrentCrashX()) + "x"
                : "&aCashout: &f" + decimalFormat.format(crashManager.getCurrentCrashX()) + "x";

        ItemBuilder itemBuilder = new ItemBuilder(Material.NETHER_STAR,
                crashStarName);

        crashManager.getPlayersWithCrashInventoryGUIOpen().forEach(player -> {
            if(crashManager.hasBetted(player))
                itemBuilder.setLore(Arrays.asList("&aProfit: $" + decimalFormat.format(((crashManager.getCurrentCrashX() * crashManager.getBets().get(player)) - crashManager.getBets().get(player)))));
            player.getOpenInventory().setItem(49, itemBuilder.colorize().build());
            player.updateInventory();
        });
    }

    private void setGameFinished() {

        plugin.getServer().getScheduler().cancelTask(this.crashTaskID);
        plugin.getServer().getScheduler().runTaskLater(plugin, this::initializeGame, 100L);
        setupCrashGame();

        crashManager.getBets().keySet().forEach(player -> player.sendMessage(CC.translate("&cCrashed at " + crashManager.getFinalCrashX() + "x")));
        crashManager.getBets().clear();
        crashManager.getCashedAt().clear();

        crashManager.getRecentCrashes().add(crashManager.getFinalCrashX());
        if(crashManager.getRecentCrashes().size() >= 11) crashManager.getRecentCrashes().remove(crashManager.getRecentCrashes().size() - 1);

        this.crashManager.setActive(false);
        String crashStarName = "&cA new crash game will start soon...";

        ItemStack crashStar = new ItemBuilder(Material.BARRIER,
                crashStarName).colorize().build();

        crashManager.getPlayersWithCrashInventoryGUIOpen().forEach(player -> {
            player.getOpenInventory().setItem(49, crashStar);
            player.updateInventory();
        });
    }

    private void setupCrashGame() {
        List<CrashPlayer> crashPlayers = new ArrayList<>();
        crashManager.getCashedAt().forEach(((player, pair) -> {
            crashPlayers.add(new CrashPlayer(
                    player.getUniqueId(),
                    pair.getRight(),
                    pair.getLeft()
            ));
        }));
        crashManager.getBets().forEach((player, aDouble) -> {
            crashPlayers.add(new CrashPlayer(player.getUniqueId(), aDouble, null));
        });

        CrashGame crashGame = new CrashGame(crashPlayers, crashManager.getFinalCrashX());
        List<CrashGame> crashGames = new ArrayList<>();
        crashGames.add(crashGame);

        crashPlayers.stream()
                .map(crashPlayer -> Bukkit.getPlayer(crashPlayer.getPlayerUUID()))
                .forEach(player -> {

                    if(crashManager.getPlayerCrashGraphMap().containsKey(player)) {
                        if(!crashManager.getPlayerCrashGraphMap().get(player).getCrashGames().isEmpty()) {
                            crashManager.getPlayerCrashGraphMap().get(player).getCrashGames().add(crashGame);
                            return;
                        }
                        crashManager.getPlayerCrashGraphMap().get(player).setCrashGames(crashGames);
                        return;
                    }
                    crashManager.getPlayerCrashGraphMap().put(player, new CrashGraph(player.getUniqueId(), crashGames));
                });
    }


}
