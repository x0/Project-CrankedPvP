package net.crankedpvp.discordsync.listeners;



import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.discordsync.DiscordSyncPlugin;
import net.crankedpvp.discordsync.utils.DiscordSettings;
import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.entities.Member;
import net.dv8tion.jda.api.entities.User;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public class ChatListener implements Listener {
    public static final String LEADER_BADGE = CC.translate("&9&l❖");
    public static final String BOOSTER_BADGE = CC.translate("&d&l✪");
    private static final Set<UUID> nitroBoosterList = new HashSet<>();
    private static final Set<UUID> factionLeaderList =  new HashSet<>();
    private static final Set<UUID> youtuberList =  new HashSet<>();
    private static final Set<UUID> famousList =  new HashSet<>();


    private final Guild crankedDiscord;
    private final DiscordSyncPlugin plugin;

    public ChatListener(DiscordSyncPlugin plugin) {
        this.plugin = plugin;
        this.crankedDiscord = plugin.getJda().getGuildById(DiscordSettings.serverID);


        (new BukkitRunnable() {
            public void run() {
                ChatListener.this.updateNitroBoosters();
            }
        }).runTaskTimer(plugin, 400L, 6000L);
    }

    public void updateNitroBoosters() {
        if (this.plugin.getDatabaseManager().isConnected()) {
            Bukkit.getScheduler().runTaskAsynchronously(this.plugin, () -> {
                Map<UUID, Long> uuidUserMap = this.plugin.getDatabaseManager().fetchMap();
                Set<UUID> toAddBoosters =  new HashSet<>();
                Set<UUID> toAddLeaders =  new HashSet<>();
                Set<UUID> toAddYoutubers =  new HashSet<>();
                Set<UUID> toAddFamous =  new HashSet<>();

                for (UUID uuid : uuidUserMap.keySet()) {
                    Long discordId = uuidUserMap.get(uuid);
                    User user = this.plugin.getJda().getUserById(discordId);
                    this.plugin.getJda().getGuilds().stream().filter((g) -> g.getName().equals(DiscordSettings.discordName)).findFirst().ifPresent((g) -> {
                        Member member = this.getMemberById(user, g);
                        if (user != null && member != null) {
                            if (member.getRoles().stream().anyMatch((r) -> r.getId().equals(DiscordSettings.nitroBoosterRole))) {
                                toAddBoosters.add(uuid);
                            }

                            if (member.getRoles().stream().anyMatch((r) -> r.getId().equals(DiscordSettings.factionLeaderRole))) {
                                toAddLeaders.add(uuid);
                            }

                            if (member.getRoles().stream().anyMatch((r) -> r.getId().equals(DiscordSettings.mediaRole))) {
                                toAddYoutubers.add(uuid);
                            }

                            if (member.getRoles().stream().anyMatch((r) -> r.getId().equals(DiscordSettings.famousRole))) {
                                toAddFamous.add(uuid);
                            }
                        }
                    });
                }

                Bukkit.getScheduler().runTask(this.plugin, () -> {
                    factionLeaderList.addAll(toAddLeaders);
                });
                Bukkit.getScheduler().runTask(this.plugin, () -> {
                    nitroBoosterList.addAll(toAddBoosters);
                });
                Bukkit.getScheduler().runTask(this.plugin, () -> {
                    youtuberList.addAll(toAddYoutubers);
                });

                Bukkit.getScheduler().runTask(this.plugin, () -> {
                    famousList.addAll(toAddFamous);
                });
                Bukkit.getScheduler().runTaskLater(this.plugin, () -> {
                    for (Player player : Bukkit.getOnlinePlayers()) {
                        checkPermissions(player);
                    }
                }, 20L);

            });
        }
    }



    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        checkPermissions(player);

    }

    private void checkPermissions(Player player) {
        if (player.hasPermission("cranked.kit.nitro") && !isNitroBooster(player)) {
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + player.getUniqueId() + " permission set cranked.kit.nitro false");
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + player.getUniqueId() + " permission set cranked.kit.nitro false");

        } else if (isNitroBooster(player) && !player.hasPermission("cranked.kit.nitro")) {
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + player.getUniqueId() + " permission set cranked.kit.nitro true");
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + player.getUniqueId() + " permission set cranked.kit.nitro true");
        }
        if (player.hasPermission("cranked.kit.faction") && !isFactionLeader(player)) {
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + player.getUniqueId() + " permission set cranked.kit.faction false");
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + player.getUniqueId() + " permission set cranked.kit.faction false");
        } else if (isFactionLeader(player) && !player.hasPermission("cranked.kit.faction")) {
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + player.getUniqueId() + " permission set cranked.kit.faction true");
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + player.getUniqueId() + " permission set cranked.kit.faction true");                        }

        if (player.hasPermission("cranked.kit.media") && !isYoutuber(player) && !player.isOp()) {
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + player.getUniqueId() + " parent set explorer");
        } else if (isYoutuber(player) && !player.hasPermission("cranked.kit.media") && !player.isOp()) {
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + player.getUniqueId() + " parent set media");
        }

        if (player.hasPermission("cranked.kit.famous") && !isFamous(player) && !player.isOp()) {
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + player.getUniqueId() + " parent set apollo");
        } else if (isFamous(player) && !player.hasPermission("cranked.kit.famous") && !player.isOp()) {
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + player.getUniqueId() + " parent set famous");
        }
    }

    public Member getMember(User user) {
        try {
            return this.crankedDiscord.getMember(user);
        } catch (Exception var3) {
            return null;
        }
    }

    public Member getMemberById(User user, Guild guild) {
        try {
            return guild.getMemberById(user.getId());
        } catch (Exception var4) {
            return null;
        }
    }

    public static boolean isNitroBooster(Player player) {
        return nitroBoosterList.contains(player.getUniqueId());
    }

    public static boolean isYoutuber(Player player) {
        return youtuberList.contains(player.getUniqueId());
    }

    public static boolean isFamous(Player player) {
        return famousList.contains(player.getUniqueId());
    }

    public static boolean isFactionLeader(Player player) {
        return factionLeaderList.contains(player.getUniqueId());
    }

    public Set<UUID> getNitroBoosterList() {
        return nitroBoosterList;
    }
}
