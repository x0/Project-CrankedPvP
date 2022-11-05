package net.crankedpvp.voyages.struct;

import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.TitleUtils;
import net.crankedpvp.voyages.VoyagePlugin;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.FoodLevelChangeEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerPickupItemEvent;
import org.bukkit.event.player.PlayerQuitEvent;

import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

@Getter
public abstract class VoyageRoom implements Listener {

    private final VoyagePlugin plugin;
    private int countdownTaskID;

    private final String name;
    private final Location spawnLocation;
    private final Map<UUID, VoyagePlayer> voyagePlayers;
    private final RoomTier roomTier;
    @Setter
    private RoomStatus roomStatus;
    private final RoomOptions roomOptions;
    @Setter
    private final boolean inUse;

    public VoyageRoom(final String name, final Location spawnLocation, final Map<UUID, VoyagePlayer> voyagePlayers, final RoomStatus roomStatus, final RoomTier roomTier, RoomOptions roomOptions) {
        this.plugin = VoyagePlugin.getInstance();
        this.name = name;
        this.spawnLocation = spawnLocation;
        this.voyagePlayers = voyagePlayers;
        this.roomTier = roomTier;
        this.roomOptions = roomOptions;
        this.roomStatus = roomStatus;
        this.inUse = false;
    }

    public String getID() {
        return this.name.toLowerCase(Locale.ROOT).replace(" ", "");
    }

    public abstract void startVoyageRoom();
    public abstract void stopVoyageRoom();
    public abstract void joinVoyageRoom(Player player);
    public abstract void leaveVoyageRoom(Player player);

    public void startCountdown() {
        this.setRoomStatus(RoomStatus.STARTING);
        AtomicInteger current = new AtomicInteger(5);
        this.countdownTaskID = this.plugin.getServer().getScheduler().scheduleAsyncRepeatingTask(this.plugin, () -> {
            current.getAndDecrement();
            if(current.get() == 0)  {
                this.finishCountdown();
                return;
            }
            this.getVoyagePlayers().values().stream().map(VoyagePlayer::getPlayer).forEach(player -> TitleUtils.sendTitle(player, CC.translate("&c&l" + getName() + " Room"), CC.translate("&7Starting in &n" + current + "&r &7seconds"), 0, 1, 0));
        }, 20L, 20L);
    }

    private void finishCountdown() {
        this.plugin.getServer().getScheduler().cancelTask(this.countdownTaskID);
        this.sendTitleToAllParticipants("&a&l" + getName() + " Room Starting", "&7This room is now starting");
        this.setRoomStatus(RoomStatus.IN_PROGRESS);
        this.startVoyageRoom();
    }

    public boolean tryJoinPlayer(Player player) {
        if(this.isFull()) return false;
        this.addParticipant(new VoyagePlayer(player));
        this.joinVoyageRoom(player);
        return true;
    }

    public boolean tryLeavePlayer(Player player) {
        if(this.getVoyagePlayers().isEmpty()) return false;
        this.removeParticipant(new VoyagePlayer(player));
        this.leaveVoyageRoom(player);
        return true;
    }

    public void leaveVoyageRoom(VoyagePlayer voyagePlayer) {
        this.leaveVoyageRoom(voyagePlayer.getPlayer());
    }

    public void addParticipant(VoyagePlayer participant) {
        this.voyagePlayers.put(participant.getUUID(), participant);
    }

    protected void removeParticipant(Player player) {
        this.voyagePlayers.remove(player.getUniqueId());
    }

    protected void removeParticipant(VoyagePlayer participant) {
        this.voyagePlayers.remove(participant.getPlayer().getUniqueId());
    }

    protected void clearParticipants() {
        this.voyagePlayers.clear();
    }

    public boolean isParticipant(Player player) {
        return this.voyagePlayers.containsKey(player.getUniqueId());
    }

    public VoyagePlayer getParticipant(Player player) {
        return this.voyagePlayers.get(player.getUniqueId());
    }

    public boolean isFull() {
        return 8 <= this.voyagePlayers.size();
    }

    public void sendMessageToAllParticipants(String message) {
        this.getVoyagePlayers().forEach((uuid, player) -> player.sendMessage(CC.translate(message)));
    }

    public void sendTitleToAllParticipants(String title, String subtitle) {
        this.getVoyagePlayers().forEach((uuid, player) -> TitleUtils.sendTitle(player.getPlayer(), CC.translate(title), CC.translate(subtitle), 1, 3, 1));
    }


    private boolean isValidParticipant(Player player) {
        if (!this.isParticipant(player)) return false;
        if (player.isOp()) return false;
        return !player.hasPermission("cranked.admin");
    }

    private boolean isValidParticipant(Entity entity) {
        if (!(entity instanceof Player)) return false;
        return this.isValidParticipant((Player) entity);
    }







    @EventHandler
    public void onPlayerLeave(PlayerQuitEvent event) {
        if (!this.isParticipant(event.getPlayer())) return;
        this.leaveVoyageRoom(event.getPlayer());
    }

    @EventHandler
    public void onFoodLossWhileInGame(FoodLevelChangeEvent event) {
        if (!this.isValidParticipant(event.getEntity())) return;
        if (this.roomOptions.isFoodLoss()) return;
        ((Player) event.getEntity()).setFoodLevel(20);
        event.setCancelled(true);
    }

    @EventHandler
    public void onPickUpWhileInGame(PlayerPickupItemEvent event) {
        if (!this.isValidParticipant(event.getPlayer())) return;
        if (this.roomOptions.isItemPickUp()) return;

        event.setCancelled(true);
    }

    @EventHandler
    public void onBlockPlaceWhileInGame(BlockPlaceEvent event) {
        if (!this.isValidParticipant(event.getPlayer())) return;
        if (this.roomOptions.isBlockPlace()) return;

        event.setCancelled(true);
    }

    @EventHandler
    public void onBlockBreakWhileInGame(BlockBreakEvent event) {
        if (!this.isValidParticipant(event.getPlayer())) return;
        if (this.roomOptions.isBlockBreak()) return;

        event.setCancelled(true);
    }

    @EventHandler
    public void onPickUpWhileInGame(PlayerDropItemEvent event) {
        if (!this.isValidParticipant(event.getPlayer())) return;
        if (this.roomOptions.isItemDrop()) return;

        event.setCancelled(true);
    }

    @EventHandler
    public void onFallDamageToPlayerWhileInGame(EntityDamageEvent event) {
        if (!this.isValidParticipant(event.getEntity())) return;
        if (this.roomOptions.isFallDamage()) return;
        if (event.getCause() != EntityDamageEvent.DamageCause.FALL) return;
        event.setCancelled(true);
    }

    @EventHandler
    public void onInventoryInteract(InventoryClickEvent event) {
        if (!this.isValidParticipant(event.getWhoClicked())) return;
        if (this.roomOptions.isInventoryInteract()) return;
        event.setCancelled(true);
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onCommandWhileInGame(PlayerCommandPreprocessEvent event) {
        if (!this.isValidParticipant(event.getPlayer())) return;

        if (!this.roomOptions.isBlockCommands()) return;

        String command = event.getMessage().replace("/", "").toLowerCase(Locale.ROOT);

        if (Arrays.stream(this.roomOptions.getExcludedBlockedCommands()).noneMatch(command::startsWith))
            event.setCancelled(true);
    }


}
