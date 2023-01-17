// =============================================== //
// Recompile disabled. Please run Recaf with a JDK //
// =============================================== //

// Decompiled with: CFR 0.152
// Class Version: 8
package net.crankedpvp.rps.utilities;

import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;

import java.util.Map;

public enum MessagesX {
    NO_PERMISSION("Messages.No-Permission", "&cYou are not allowed to use this command."),
    PLAYER_OFFLINE("Messages.Player-Offline", "&c&l(!) &4%player%&c is not locally online."),
    RELOADED("Messages.Reloaded", "&a&l(!) &7Plugin has been reloaded!"),
    AFFORDABLE("Messages.Affordable", "&aYou can afford to enter this wager."),
    UNAFFORDABLE("Messages.Unaffordable", "&cYou cannot afford to enter this wager."),
    NO_WINNER("Messages.No-Win", "&6%player_one% &7went tie with &6%player_two% &7in an &e/rps &7game worth &n$%money%&7."),
    WINNER("Messages.Win", "&a%winner% &7has won against &c%loser% &7in an &e/rps &7game worth &n$%money%&7."),
    SELF_WAGER("Messages.Self-Wager", "&cYou cannot enter your own wager."),
    ALREADY_WAGED("Messages.Already-Wager", "&cYou already have a wage set."),
    WAGE_FULL("Messages.Wage-Full", "&cYou may not wage as the max capacity is reached!"),
    WAGE_CREATE("Messages.Wage-Create", "&7Created a wager with an amount of &e$%amount% &7"),
    AMOUNT_TOO_SMALL("Messages.Money-Too-Small", "&7The amount specified wasn't enough, the amount must be greater than 1."),
    AMOUNT_TOO_BIG("Messages.Money-Too-Big", "&7The amount specified wasn't enough, the amount must be smaller than 10.000."),
    USER_NOT_FOUND("MessagesX.User-Not-Found", "&cNo user found with the name: &e%name%"),
    CANCEL_FAIL("Messages.Cancel-Fail", "&cYou do not have a wage to cancel!"),
    RIG("Messages.Rig", "&aUser &e%user% &ais now rigged!"),
    RIGLESS("Messages.Rigless", "&cUser &e%user% &cis no longer rigged!"),
    INSUFFICIENT_FUNDS("Messages.Insufficient-Funds", "&cYou do not have enough money!"),
    CANCEL_SUCCESSFUL("Messages.Cancel-Successful", "&aYou have removed your wage."),
    NOT_TOGGLE_ON("Messages.Notification-On", "&aYou will now receive notification upon an rps match."),
    NOT_TOGGLE_OFF("Messages.Notification-Off", "&cYou will no longer receive notification upon an rps match."),
    STATS("MessagesX.Stats", "", "&e&l%player%'s RPS Stats", "&6- Ratio: %ratio%", "&6- Wins: %wins%", "&6- Losses: %losses%", ""),
    HELP_FORMAT("Messages.Help", "", "&e&l(!) &eRPS Commands:", " &8� &f/rps", " &8� &f/rps &7reload", " &8� &f/rps &7cancel", " &8� &f/rps &7<money> <r/p/s>", " &8� &f/rps &7toggle", " &8� &f/rps &7top <wins:losses>", "");

    private String[] messages;
    private final String path;

    MessagesX(String path, String... messages) {
        this.messages = messages;
        this.path = path;
    }

    private boolean isMultiLined() {
        return this.messages.length > 1;
    }

    public static void repairPaths(CFG cfg) {
        boolean changed = false;
        MessagesX[] messagesXArray = MessagesX.values();
        int n = messagesXArray.length;
        int n2 = 0;
        while (n2 < n) {
            MessagesX enumMessage = messagesXArray[n2];
            if (cfg.getFile().contains(enumMessage.getPath())) {
                MessagesX.setPathToMessage(cfg, enumMessage);
            } else {
                MessagesX.setMessageToPath(cfg, enumMessage);
                if (!changed) {
                    changed = true;
                }
            }
            ++n2;
        }
        if (changed) {
            cfg.saveFile();
        }
    }

    private static void setMessageToPath(CFG cfg, MessagesX enumMessage) {
        if (enumMessage.isMultiLined()) {
            cfg.getFile().set(enumMessage.getPath(), enumMessage.getMessages());
        } else {
            cfg.getFile().set(enumMessage.getPath(), enumMessage.getMessages()[0]);
        }
    }

    private static void setPathToMessage(CFG cfg, MessagesX enumMessage) {
        if (Utils.isList(cfg.getFile(), enumMessage.getPath())) {
            enumMessage.setMessages(cfg.getFile().getStringList(enumMessage.getPath()).toArray(new String[0]));
        } else {
            enumMessage.setMessages(cfg.getFile().getString(enumMessage.getPath()));
        }
    }

    public String getPath() {
        return this.path;
    }

    public String[] getMessages() {
        return this.messages;
    }

    public void setMessages(String[] messages) {
        this.messages = messages;
    }

    public void setMessages(String messages) {
        this.messages[0] = messages;
    }

    public void msg(CommandSender target) {
        this.msg(target, null, false);
    }

    public void msg(CommandSender target, Map<String, String> map, boolean ignoreCase) {
        if (this.isMultiLined()) {
            Utils.msg(target, this.getMessages(), map, ignoreCase);
        } else {
            Utils.msg(target, this.getMessages()[0], map, ignoreCase);
        }
    }

    public void msgAll() {
        if (this.isMultiLined()) {
            Bukkit.getOnlinePlayers().forEach(target -> Utils.msg(target, this.getMessages()));
        } else {
            Bukkit.getOnlinePlayers().forEach(target -> Utils.msg(target, this.getMessages()[0]));
        }
    }

    public void msgAll(Map<String, String> map, boolean ignoreCase) {
        if (this.isMultiLined()) {
            Bukkit.getOnlinePlayers().forEach(target -> Utils.msg(target, this.getMessages(), map, ignoreCase));
        } else {
            Bukkit.getOnlinePlayers().forEach(target -> Utils.msg(target, this.getMessages()[0], map, ignoreCase));
        }
    }
}
 