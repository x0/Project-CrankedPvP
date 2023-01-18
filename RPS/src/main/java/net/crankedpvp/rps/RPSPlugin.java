// =============================================== //
// Recompile disabled. Please run Recaf with a JDK //
// =============================================== //

// Decompiled with: CFR 0.152
// Class Version: 8
package net.crankedpvp.rps;

import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.rps.commands.RPSCommand;
import net.crankedpvp.rps.listeners.ChooseEvents;
import net.crankedpvp.rps.listeners.InventoryCloseListener;
import net.crankedpvp.rps.listeners.RPSEvents;
import net.crankedpvp.rps.listeners.TopGuiListener;
import net.crankedpvp.rps.players.PlayerData;
import net.crankedpvp.rps.players.PlayerDataManager;
import net.crankedpvp.rps.players.wages.InventoryEnum;
import net.crankedpvp.rps.players.wages.RPS;
import net.crankedpvp.rps.players.wages.WageManager;
import net.crankedpvp.rps.rpsutilities.RpsUtilities;
import net.crankedpvp.rps.utilities.CFG;
import net.crankedpvp.rps.utilities.MessagesX;
import net.crankedpvp.rps.utilities.VaultAPI;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

public class RPSPlugin extends JavaPlugin {
    private final WageManager wageManager = new WageManager(this);
    private final PlayerDataManager playerDataManager = new PlayerDataManager(this);
    private final RpsUtilities rpsUtilities = new RpsUtilities(this);
    private final CFG options = new CFG(this, "options", true);
    private final CFG rps = new CFG(this, "rps", true);
    private final CFG playerBase = new CFG(this, "playerbase", true);
    private final CFG messages = new CFG(this, "messages", false);
    private final VaultAPI vault = new VaultAPI(this);
    private CommandManager commandManager;

    public void onEnable() {
        if (!this.vault.setupEconomy()) {
            Bukkit.getPluginManager().disablePlugin(this);
            return;
        }
        this.commandManager = new CommandManager(this);
        this.commandManager.register(new RPSCommand(this));
        MessagesX.repairPaths(this.messages);
        this.playerDataManager.loadFrom();
        this.rps.getFile().getConfigurationSection("Bets").getKeys(false).forEach(name -> {
            if (!this.rps.getFile().isSet("Bets." + name + ".rps")) {
                this.rps.getFile().set("Bets." + name, null);
                this.rps.saveFile();
                return;
            }
            RPS rps = RPS.valueOf(this.rps.getFile().getString("Bets." + name + ".rps"));
            int money = this.rps.getFile().getInt("Bets." + name + ".money");
            PlayerData data = this.playerDataManager.getData(name);
            data.setMoney(money);
            data.setWageRps(rps);
        });
        PluginManager pm = Bukkit.getPluginManager();
        pm.registerEvents(this.playerDataManager, this);
        pm.registerEvents(new RPSEvents(this), this);
        pm.registerEvents(new TopGuiListener(this), this);
        pm.registerEvents(new InventoryCloseListener(this), this);
        pm.registerEvents(new ChooseEvents(this), this);
        Bukkit.getScheduler().runTaskTimerAsynchronously(this, () -> {
            FileConfiguration playerBase = this.playerBase.getFile();
            this.playerDataManager.getPlayerData().forEach((key, data) -> {
                playerBase.set("Players." + key + ".wins", data.getWins());
                playerBase.set("Players." + key + ".losses", data.getLosses());
                playerBase.set("Players." + key + ".uuid", data.getPlayer().getUniqueId().toString());
            });
            this.playerBase.saveFile();
            this.playerDataManager.getPlayerData().values().forEach(value -> {
                this.rps.getFile().set("Bets", null);
                this.rps.getFile().createSection("Bets");
                if (value.getMoney() != -1L) {
                    this.rps.getFile().set("Bets." + value.getName() + ".money", value.getMoney());
                    this.rps.getFile().set("Bets." + value.getName() + ".rps", value.getWageRps().toString());
                } else {
                    this.rps.getFile().set("Bets." + value.getName(), null);
                }
            });
            this.rps.saveFile();
        }, 100L, 20L);
    }

    public void onDisable() {
        this.playerDataManager.loadTo();
        this.playerDataManager.getPlayerData().values().forEach(value -> {
            if (value.getInventoryEnum() != InventoryEnum.NONE) {
                Bukkit.getPlayer(value.getName()).closeInventory();
            }
            if (value.getMoney() != -1L) {
                this.rps.getFile().set("Bets." + value.getName() + ".money", value.getMoney());
                this.rps.getFile().set("Bets." + value.getName() + ".rps", value.getWageRps().toString());
            } else {
                this.rps.getFile().set("Bets." + value.getName(), null);
            }
        });
        this.rps.saveFile();
    }

    public CFG getOptions() {
        return this.options;
    }

    public CFG getRps() {
        return this.rps;
    }

    public CFG getMessages() {
        return this.messages;
    }

    public WageManager getWageManager() {
        return this.wageManager;
    }

    public PlayerDataManager getPlayerDataManager() {
        return this.playerDataManager;
    }

    public CFG getPlayerBase() {
        return this.playerBase;
    }

    public VaultAPI getVault() {
        return this.vault;
    }

    public RpsUtilities getRpsUtilities() {
        return this.rpsUtilities;
    }
}
 