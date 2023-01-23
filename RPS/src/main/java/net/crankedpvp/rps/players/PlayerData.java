// =============================================== //
// Recompile disabled. Please run Recaf with a JDK //
// =============================================== //

// Decompiled with: CFR 0.152
// Class Version: 8
package net.crankedpvp.rps.players;

import net.crankedpvp.rps.RPSPlugin;
import net.crankedpvp.rps.players.wages.InventoryEnum;
import net.crankedpvp.rps.players.wages.RPS;
import net.crankedpvp.rps.utilities.Utils;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.inventory.Inventory;

import java.util.UUID;

public class PlayerData {
    private int wins;
    private int losses;
    private final String name;
    private Inventory inventory;
    private RPS wageRps = null;
    private RPS chooseRps = null;
    private long money = -1L;
    private PlayerData choosePlayer = null;
    private InventoryEnum inventoryEnum = InventoryEnum.NONE;
    private boolean sendMessage = true;
    private final UUID uuid;
    private boolean rig = false;
    private OfflinePlayer offPlayer;

    public PlayerData(RPSPlugin core, String name, UUID uuid) {
        this.name = name;
        this.uuid = uuid;
        FileConfiguration file = core.getPlayerBase().getFile();
        boolean change = false;
        if (!file.isSet("Players." + name + ".wins")) {
            file.set("Players." + name + ".wins", 0);
            change = true;
        }
        if (!file.isSet("Players." + name + ".losses")) {
            file.set("Players." + name + ".losses", 0);
            change = true;
        }
        if (change) {
            core.getPlayerBase().saveFile();
        }
        this.setWins(file.getInt("Players." + name + ".wins"));
        this.setLosses(file.getInt("Players." + name + ".losses"));
    }

    public int getLosses() {
        return this.losses;
    }

    public int getWins() {
        return this.wins;
    }

    public double getRatio() {
        if (this.wins > this.losses) {
            return this.losses == 0 ? (double)this.wins : Utils.round((double)this.wins / (double)this.losses, 2);
        }
        if (this.wins < this.losses) {
            return -(this.wins == 0 ? (double)this.losses : Utils.round((double)this.losses / (double)this.wins, 2));
        }
        return 0.0;
    }

    public void setWins(int wins) {
        this.wins = wins;
    }

    public void setLosses(int losses) {
        this.losses = losses;
    }

    public void addWin() {
        this.setWins(this.wins + 1);
    }

    public void addLose() {
        this.setLosses(this.losses + 1);
    }

    public String getName() {
        return this.name;
    }

    public Inventory getInventory() {
        return this.inventory;
    }

    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }

    public OfflinePlayer getPlayer() {
        return this.offPlayer == null ? (this.offPlayer = Bukkit.getOfflinePlayer(this.uuid)) : this.offPlayer;
    }

    public long getMoney() {
        return this.money;
    }

    public void setMoney(long money) {
        this.money = money;
    }

    public boolean isRig() {
        return this.rig;
    }

    public void setRig(boolean rig) {
        this.rig = rig;
    }

    public RPS getChooseRps() {
        return this.chooseRps;
    }

    public void setChooseRps(RPS chooseRps) {
        this.chooseRps = chooseRps;
    }

    public RPS getWageRps() {
        return this.wageRps;
    }

    public void setWageRps(RPS wageRps) {
        this.wageRps = wageRps;
    }

    public PlayerData getChoosePlayer() {
        return this.choosePlayer;
    }

    public void setChoosePlayer(PlayerData choosePlayer) {
        if (choosePlayer == this) {
            throw new UnsupportedOperationException();
        }
        this.choosePlayer = choosePlayer;
    }

    public boolean isSendMessage() {
        return this.sendMessage;
    }

    public void setSendMessage(boolean sendMessage) {
        this.sendMessage = sendMessage;
    }

    public InventoryEnum getInventoryEnum() {
        return this.inventoryEnum;
    }

    public void setInventoryEnum(InventoryEnum inventoryEnum) {
        this.inventoryEnum = inventoryEnum;
    }
}
 