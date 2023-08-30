package net.crankedpvp.crankedcore.listeners;

import com.earth2me.essentials.utils.DateUtil;
import com.golfing8.kore.FactionsKore;
import com.golfing8.kore.feature.ShieldFeature;
import com.lunarclient.bukkitapi.LunarClientAPI;
import com.massivecraft.factions.FPlayer;
import com.massivecraft.factions.FPlayers;
import com.massivecraft.factions.Faction;
import com.massivecraft.factions.struct.ChatMode;
import net.crankedpvp.chattitles.ChatTitlesAPI;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.cooldowns.ChatCooldown;
import net.crankedpvp.crankedcore.data.CrankedUserManager;
import net.crankedpvp.crankedcore.managers.StaffChatManager;
import net.crankedpvp.crankedutils.utils.*;
import net.crankedpvp.spawners.SpawnerPlugin;
import net.crankedpvp.staff.StaffPlugin;
import net.crankedpvp.staff.managers.GhostMuteManager;
import net.luckperms.api.LuckPermsProvider;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.inventory.ItemStack;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ChatListener  implements Listener {

    private final Pattern ipPattern = Pattern.compile("((?<![0-9])(?:(?:25[0-5]|2[0-4][0-9]|[0-1]?[0-9]{1,2})[ ]?[.,-:; ][ ]?(?:25[0-5]|2[0-4][0-9]|[0-1]?[0-9]{1,2})[ ]?[., ][ ]?(?:25[0-5]|2[0-4][0-9]|[0-1]?[0-9]{1,2})[ ]?[., ][ ]?(?:25[0-5]|2[0-4][0-9]|[0-1]?[0-9]{1,2}))(?![0-9]))", Pattern.CASE_INSENSITIVE);
    private final Pattern webpattern = Pattern.compile("[-a-zA-Z0-9@:%_\\+.~#?&//=]{2,256}\\.[a-z]{2,4}\\b(\\/[-a-zA-Z0-9@:%_\\+.~#?&//=]*)?");
    private final ShieldFeature shieldFeature;
    private final StaffChatManager staffChatManager;
    private final GhostMuteManager ghostMuteManager;
    private final CrankedUserManager crankedUserManager;

    public ChatListener(CrankedCore plugin) {
        this.shieldFeature = FactionsKore.get().getFeature(ShieldFeature.class);
        this.staffChatManager = plugin.getStaffChatManager();
        this.ghostMuteManager = StaffPlugin.getInstance().getGhostMuteManager();
        this.crankedUserManager = plugin.getCrankedUserManager();
    }

    private Set<Player> getRecepients(AsyncPlayerChatEvent event) {
        Set<Player> recipients = new HashSet<>();
        if(StaffPlugin.getInstance().getGhostMuteManager().isPlayerInGhostMute(event.getPlayer())) {
            recipients.add(event.getPlayer());
            for(Player recipient : event.getRecipients()) {
                if(recipient.hasPermission("ghostmute.see")) {
                    recipients.add(recipient);
                }
            }
            return recipients;
        }
        return event.getRecipients();

    }

    // Chat Filter
    @EventHandler(priority = EventPriority.HIGH)
    public void playerChat(AsyncPlayerChatEvent event) {
        if (event.isCancelled()) return;

        event.setCancelled(true);

        Set<Player> recipients = getRecepients(event);
        Player player = event.getPlayer();
        FPlayer fPlayer = FPlayers.getInstance().getByPlayer(player);


        if (fPlayer.getChatMode() != ChatMode.PUBLIC) return;

        if (staffChatManager.getInStaffChat().contains(event.getPlayer())) {
            staffChatManager.sendStaffMessage(event.getPlayer(), event.getMessage());
            return;
        }

        if (CooldownUtils.isCooldownActive(player, "chatCooldown")) {
            player.sendMessage(CC.translate("&c&l(!)&c You cannot send messages for another " + CooldownUtils.getFormattedCooldown(player, "chatCooldown") + "."));
            return;
        }

        if (!player.isOp()) {
            CooldownUtils.registerCooldown(player, new ChatCooldown("chatCooldown", 1));
        }


        Faction faction = fPlayer.getFaction();

        //Check if chat is disable
/*        if (ChatFilter.isChatHalted() && !player.isOp()) {
            event.getPlayer().sendMessage(CC.translate("&c&l(!)&c You cannot use chat while chat is halted."));
            return;
        }*/

        if (event.getMessage().contains("[item]") && event.getMessage().contains("[brag]")) return;

        Matcher ipMatcher = ipPattern.matcher(event.getMessage());

        if (ipMatcher.find() && !player.isOp()) {
            player.sendMessage(CC.translate("&c&l(!)&c You are not allowed to send ip's in chat!"));
            staffChatManager.sendStaffMessage(CC.translate("&c" + player.getName() + " &ctried sending an ip in chat &7(" + event.getMessage() + "&7)"));
            return;
        }

        Matcher webMatcher = webpattern.matcher(event.getMessage());

        if (webMatcher.find() && !player.isOp()) {
            player.sendMessage(CC.translate("&c&l(!)&c You are not allowed to send links in chat!"));
            staffChatManager.sendStaffMessage(CC.translate("&c" + player.getName() + " &ctried sending a link in chat &7(" + event.getMessage() + "&7)"));
            return;
        }

        String message = event.getMessage();
        if(!player.isOp()) message = ChatColor.stripColor(message);

        for (Player recipient : recipients) {

            FPlayer fRecipient = FPlayers.getInstance().getByPlayer(recipient);
            Faction recipientFaction = fRecipient.getFaction();

            Clickable clickable = new Clickable("");
            if(ghostMuteManager != null && ghostMuteManager.isPlayerInGhostMute(player) && player.getUniqueId().equals(recipient.getUniqueId())) {
                clickable.add("&b&l[GM] ");
            }
            String nitroLeader = getNitroLeader(player);

            clickable.add(nitroLeader);

            if (!faction.isWilderness()) {
                String shieldStatus;
                if (shieldFeature.isShieldActive(faction.getId()) && shieldFeature.isSetup(faction.getId()) && shieldFeature.isTimeConfigured(faction.getId())) {
                    shieldStatus = "&aON &7(" + ChatColor.stripColor(shieldFeature.getShieldData(faction.getId(), true)) + "&7)";
                } else {
                    shieldStatus = "&cOFF";
                }

                clickable.add( "&8[" + faction.getRelationTo(recipientFaction).getColor() + fPlayer.getChatTag() + "&8]&r ",
                        "&4&lFaction Info: &f" + faction.getTag() + " \n" +
                                "&8 • &cStrikes: &f" + faction.getStrikes().size() + " \n" +
                                "&8 • &cPower: &a" + (int) faction.getPower() + "&8/&a" + (int) faction.getPowerMax() + " \n" +
                                "&8 • &cShield: &f" + shieldStatus + "\n" +
                                "&8 • &cOnline: &f" + faction.getOnlinePlayers().size() + " \n" +
                                "&8 • &cFtop: &f#" + SpawnerPlugin.getInstance().getFactionsTopManager().getFactionTop(faction) + " \n" + " \n" +
                                //"&4* &cFaction Koth Wins: &f" + CosmicKOTHAPI.getFactionKothWins(FactionUtils.getFaction(event.getPlayer())) + " \n\n" +
                                "&7&oClick to view this faction",
                        "/f who " + player.getName()
                );
            }


            clickable.add(Objects.requireNonNull(LuckPermsProvider.get().getUserManager().getUser(player.getUniqueId())).getCachedData().getMetaData().getPrefix() + " " +  player.getName(),
                    "&4&lUser: &f" + player.getName() + " \n" +
                            "&8 • &cNick: &f" + player.getDisplayName() + " \n" +
                            "&8 • &cFaction: &f" +faction.getTag() + " \n" +
                            "&8 • &cLunar Client: &f" + (LunarClientAPI.getInstance().isRunningLunarClient(player) ? ChatColor.GREEN.toString() + ChatColor.BOLD + "✓" : ChatColor.RED.toString() + ChatColor.BOLD + "✗") + " \n" +
                            "&8 • &cBalance: &a$" + NumberUtils.formatMoney(EconomyUtils.getBalance(player)) + " \n" +
                            "&8 • &cLogged in: &f" + DateUtil.formatDateDiff(EssentialsUtils.getEssentials().getUser(player).getLastLogin()) + " ago" + " \n" + " \n" +
                            "&7&oClick to see when the player logged online",
                    "/stats " + player.getName()
            );

            if(ChatTitlesAPI.playerHasTitleEquipped(player))
                clickable.add(" &8[" + ChatTitlesAPI.getEquippedTitle(player) + "&r&8]");



            ChatColor chatcolor = crankedUserManager.getCrankedUser(player.getUniqueId()).getChatColor();

            clickable.add("&8 » ");


            if (message.contains("[item]") || message.contains("[ITEM]")) {
                ItemStack itemStack = event.getPlayer().getItemInHand();
                if (itemStack == null || !itemStack.hasItemMeta() || itemStack.getType() == Material.AIR) {
                    player.sendMessage(CC.translate("&c&l(!)&c Please hold an item when using [item]"));
                    return;
                } else {
                    String name = itemStack.getItemMeta().getDisplayName();
                    int amount = itemStack.getAmount();
                    clickable.addItem(CC.translate("&f» " + name + " &7(" + amount + "x) &f« "), itemStack);
                }
                message = message.replace("[item]", "").replace("[ITEM]", "");
            }


            if (message.contains("[brag]") || message.contains("[BRAG]")) {
                String playerName = event.getPlayer().getName();
                clickable.add(String.format("&d&o%s's Inventory", playerName), String.format("&7View %s's Inventory", playerName), "/invsee " + playerName);
                message = message.replace("[brag]", "").replace("[BRAG]", "");
            }


            clickable.add(chatcolor +  message);
            clickable.sendToPlayer(recipient);
        }
        Bukkit.getServer().getConsoleSender().sendMessage(CC.translate("&8[&a" + fPlayer.getChatTag() + "&8]&r " + Objects.requireNonNull(LuckPermsProvider.get().getUserManager().getUser(player.getUniqueId())).getCachedData().getMetaData().getPrefix() + " " +  player.getName() + " " + message));
    }



    public String getNitroLeader(Player player) {
        String prefix = "";
        if (net.crankedpvp.discordsync.listeners.ChatListener.isNitroBooster(player)) {
            prefix += net.crankedpvp.discordsync.listeners.ChatListener.BOOSTER_BADGE;
        }
        if (net.crankedpvp.discordsync.listeners.ChatListener.isFactionLeader(player)) {
            prefix += net.crankedpvp.discordsync.listeners.ChatListener.LEADER_BADGE;
        }
        if (!prefix.equals("")) {
            prefix = "&8<" + prefix + "&8> ";
        }
        return prefix;
    }
}
