package net.crankedpvp.staff.listeners;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.staff.StaffPlugin;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.inventory.ItemStack;

import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

public class RandomTeleportListener implements Listener {

    private final static List<String> PLAYERS = Arrays.asList(
            "Haru_s",
            "Xx_Madr1",
            "Charo",
            "jestq",
            "Aywi",
            "1eyn",
            "Clafory",
            "babiw",
            "Eniva",
            "Hushpuppyzac",
            "niaT_T",
            "Keybinded",
            "RIPMONARCHY",
            "Encapsulated",
            "Fuddruckers",
            "huric4ne",
            "revclts",
            "sohv",
            "breadmoists",
            "IMakeSkins",
            "PhaserPaul",
            "7kya",
            "Kosted",
            "scoa",
            "waiferthin",
            "DarthVaderJonah",
            "poisonz",
            "aretist",
            "bracken",
            "brackert",
            "dogtamer",
            "balader",
            "koining",
            "plezz",
            "doglover1",
            "apesh1t",
            "sistertoucher",
            "ravagedpvp",
            "slennn",
            "qrack",
            "tantra",
            "juicyass",
            "mwkd",
            "meong",
            "fatest",
            "fpsproblems",
            "thebetterpvper",
            "ohzesmypet",
            "revclts",
            "xeyshh",
            "_Caramelii",
            "ASUSRTX2080Ti",
            "SussyShare",
            "TxFo",
            "Mzhy",
            "CosmiKazie",
            "Aloriie",
            "Hurrache",
            "oAnxiety",
            "Bearz_z",
            "xxpz",
            "Clyne",
            "iRafaNove",
            "bbito",
            "intercaetera",
            "babiw",
            "WhyYouReadThis",
            "Coucher",
            "TheWatcherr",
            "Relohd",
            "tomarto",
            "Blocklist",
            "dumme0504",
            "Aestheitc",
            "babiw",
            "Clafory",
            "CraLey",
            "1eyn",
            "hwurt",
            "Eniva",
            "tomazzzekt",
            "PeteParker",
            "iDqxha_",
            "Dehu",
            "toxci",
            "FULLSENDVINCENT",
            "MissEurope",
            "SebTheRandomOne",
            "babiw",
            "snve",
            "Miilyh__",
            "Genesong",
            "Th3K1ng_",
            "ChristmasJonas",
            "GiackyB",
            "wod1s",
            "WhyYouReadThis",
            "Fuddruckers",
            "huric4ne",
            "revclts",
            "breadmoists",
            "IMakeSkins",
            "PhaserPaul",
            "7kya",
            "Kosted",
            "scoa",
            "waiferthin",
            "DarthVaderJonah",
            "revclts",
            "xeyshh",
            "_Caramelii",
            "CosmiKazie",
            "Aloriie",
            "Hurrache",
            "oAnxiety",
            "Bearz_z",
            "xxpz",
            "Clyne",
            "iRafaNove",
            "bbito",
            "intercaetera",
            "babiw",
            "WhyYouReadThis",
            "Blocklist",
            "dumme0504",
            "Aestheitc",
            "babiw",
            "Clafory",
            "CraLey",
            "1eyn",
            "hwurt",
            "Eniva"


    );

    private final Map<Player, List<Player>> playerListMap;


    private final StaffPlugin plugin;
    public RandomTeleportListener(StaffPlugin plugin) {
        this.plugin = plugin;
        this.playerListMap = new HashMap<>();
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void randomTeleport(PlayerInteractEvent event) {
        if(event.getItem() == null || event.getItem().getType() == Material.AIR) return;

        ItemStack itemStack = event.getItem();
        NBTItem nbtItem = new NBTItem(itemStack);
        Player player = event.getPlayer();
        if(!nbtItem.getString("staffModeItem").equals("randomPlayerSelector")) return;
        if(!this.plugin.getStaffManager().isPlayerInStaffMode(player)) return;
        event.setCancelled(true);

        List<Player> possibleSelectedPlayers = player.getWorld().getPlayers()
                .stream()
                .filter(Objects::nonNull)
                .filter(Player::isOnline)
                //.filter(possiblePlayer -> !PLAYERS.contains(possiblePlayer.getName()))
                //.filter(loopPlayer -> WorldGuardUtils.canPvPInRegion(player))
                .collect(Collectors.toList());
        possibleSelectedPlayers.removeIf(checkPlayer -> PLAYERS.contains(checkPlayer.getName()));
        Player selectedPlayer = possibleSelectedPlayers.get(ThreadLocalRandom.current().nextInt(possibleSelectedPlayers.size()));
        player.teleport(selectedPlayer, PlayerTeleportEvent.TeleportCause.UNKNOWN);
        player.sendMessage(CC.translate(StaffPlugin.prefix + "&eYou have been teleported to &6" + selectedPlayer.getName()));
        player.playSound(player.getLocation(), Sound.ORB_PICKUP, 1.0f, 1.0f);
    }
}
