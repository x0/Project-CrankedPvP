package net.crankedpvp.trade.commands;


import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.Clickable;
import net.crankedpvp.trade.TradePlugin;
import net.crankedpvp.trade.struct.PlayerTrade;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.metadata.FixedMetadataValue;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class TradeCommand implements CommandExecutor {
    public TradePlugin betterTradeInstance;

    public TradeCommand(TradePlugin instance) {
        this.betterTradeInstance = instance;
    }

    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player)) {
            return true;
        } else {
            Player pl = (Player)sender;
            if (args.length != 1) {
                pl.sendMessage(ChatColor.GOLD.toString() + ChatColor.BOLD + ChatColor.UNDERLINE + "Trade Commands");
                pl.sendMessage(ChatColor.GOLD + "/trade <player>");
                pl.sendMessage(ChatColor.GRAY + "Sends a trade request to the specified <player>.");
                return true;

            } else {
                PlayerTrade trade = this.betterTradeInstance.getCurrentTrade(pl);
                if (trade != null) {
                    pl.sendMessage(CC.RedB + "(!) " + CC.Red + "You already had an active trade!");
                    trade.cancelTrade(pl);
                    return true;
                } else {
                    String tradie = args[0];
                    if (tradie.equalsIgnoreCase(pl.getName())) {
                        pl.sendMessage(ChatColor.RED + "'If a man loves the labour of his trade, apart from any question of success or fame, the gods have called him.'");
                        return true;
                    } else {
                        Player p_tradie = Bukkit.getPlayer(tradie);
                        if (p_tradie == null) {
                            pl.sendMessage(ChatColor.RED.toString() + ChatColor.BOLD + "(!)" + ChatColor.RED + " " + ChatColor.RED + "You aren't close enough to " + tradie + " to send a /trade.");
                            return true;
                        } else if (p_tradie.getName().equalsIgnoreCase(pl.getName())) {
                            pl.sendMessage(ChatColor.RED + "'If a man loves the labour of his trade, apart from any question of success or fame, the gods have called him.'");
                            return true;
                        } else if (!p_tradie.getWorld().getName().equalsIgnoreCase(pl.getWorld().getName())) {
                            pl.sendMessage(ChatColor.RED.toString() + ChatColor.BOLD + "(!)" + ChatColor.RED + " " + ChatColor.RED + "You aren't close enough to " + tradie + " to send a /trade.");
                            return true;
                        } else if (p_tradie.getLocation().distanceSquared(pl.getLocation()) > Math.pow(10.0D, 2.0D)) {
                            pl.sendMessage(ChatColor.RED.toString() + ChatColor.BOLD + "(!)" + ChatColor.RED + " " + ChatColor.RED + "You aren't close enough to " + tradie + " to send a /trade.");
                            pl.sendMessage(ChatColor.GRAY + "Move within 10 blocks of them and try again.");
                            return true;
                        } else {
                            if (pl.hasMetadata("trade_request") || p_tradie.hasMetadata("trade_request")) {
                                if (pl.hasMetadata("trade_request")) {
                                    String stored_tradie = pl.getMetadata("trade_request").get(0).asString();
                                    if (stored_tradie.equalsIgnoreCase(tradie)) {
                                        if (p_tradie.hasMetadata("trade_request") && p_tradie.getMetadata("trade_request").get(0).asString().equalsIgnoreCase(pl.getName())) {
                                            pl.removeMetadata("trade_request", betterTradeInstance);
                                            p_tradie.removeMetadata("trade_request", betterTradeInstance);
                                            this.betterTradeInstance.startPlayerTrade(pl, p_tradie);
                                            return true;
                                        }

                                        pl.sendMessage(ChatColor.RED + p_tradie.getName() + "'s trade request has timed out.");
                                        pl.removeMetadata("trade_request", betterTradeInstance);
                                        return true;
                                    }
                                }

                                if (p_tradie.hasMetadata("trade_request")) {
                                    if (p_tradie.getMetadata("trade_request").get(0).asString().equalsIgnoreCase(pl.getName())) {
                                        pl.removeMetadata("trade_request", betterTradeInstance);
                                        p_tradie.removeMetadata("trade_request", betterTradeInstance);
                                        this.betterTradeInstance.startPlayerTrade(pl, p_tradie);
                                    }

                                    return true;
                                }
                            }

                            pl.setMetadata("trade_request", new FixedMetadataValue(betterTradeInstance, p_tradie.getName()));
                            pl.sendMessage(ChatColor.GOLD.toString() + ChatColor.BOLD + "(!)" + ChatColor.GOLD + " You have sent a trade request to " + p_tradie.getName() + "!");
                            Clickable clickable = new Clickable((ChatColor.GOLD.toString() + ChatColor.BOLD + "TRADE " + ChatColor.YELLOW + pl.getName() + ChatColor.GOLD + " wants to trade with you. " + ChatColor.YELLOW + "/trade " + pl.getName()), "&7Click to accept trade.", "/trade " + pl.getName());
                            clickable.sendToPlayer(p_tradie);
                            return true;
                        }
                    }
                }
            }
        }
    }

    public List<String> onTabComplete(CommandSender sender, Command cmd, String label, String[] args) {
        List<String> results = new ArrayList();
        if (args.length != 1) {
            return null;
        } else {
            String s = args[0];
            Iterator var7 = Bukkit.getOnlinePlayers().iterator();

            while(true) {
                Player pl;
                do {
                    if (!var7.hasNext()) {
                        return results.size() > 0 ? results : null;
                    }

                    pl = (Player)var7.next();
                } while(sender instanceof Player && !((Player)sender).canSee(pl));

                if (pl.getName().toLowerCase().startsWith(s.toLowerCase())) {
                    results.add(pl.getName());
                }
            }
        }
    }
}
