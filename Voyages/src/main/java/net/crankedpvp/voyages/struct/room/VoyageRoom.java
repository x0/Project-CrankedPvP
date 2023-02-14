package net.crankedpvp.voyages.struct.room;

import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.TitleUtils;
import net.crankedpvp.voyages.VoyagePlugin;
import net.crankedpvp.voyages.inventories.SelectLootUI;
import net.crankedpvp.voyages.struct.player.VoyagePlayer;
import net.crankedpvp.voyages.struct.voyage.Voyage;
import net.crankedpvp.voyages.tasks.VoyageRoomTimeLeftTask;
import net.crankedpvp.voyages.tasks.VoyageRoomCountdownTask;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerPickupItemEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.*;
import java.util.stream.Collectors;

@Getter
public abstract class VoyageRoom<T extends VoyagePlayer> implements Listener {

    private final Location spawnLocation;
    private final String description;
    @Setter
    private RoomStatus roomStatus;
    @Setter
    private Voyage voyage;

    private final VoyagePlugin plugin;
    private final String name;
    private final RoomID id;
    private final Map<UUID, T> voyagePlayers;
    private final RoomOptions roomOptions;

    private BukkitRunnable voyageRoomTimeLeftTask;

    private final int durationOfRoomInSeconds;

    public VoyageRoom(final Location spawnLocation, final String name, final RoomID id, final int durationOfRoomInSeconds, final RoomOptions roomOptions, final String description) {
        this.spawnLocation = spawnLocation;
        this.description = description;
        this.plugin = VoyagePlugin.getInstance();
        this.name = name;
        this.id = id;
        this.durationOfRoomInSeconds = durationOfRoomInSeconds;
        this.roomOptions = roomOptions;
        this.voyage = null;
        this.voyageRoomTimeLeftTask = null;

        this.roomStatus = RoomStatus.NOT_STARTED;
        this.voyagePlayers = new HashMap<>();
    }

    protected abstract void startVoyageRoom();

    public abstract void stopVoyageRoom();

    public abstract void addParticipant(Player player);

    public void teleportParticipantsTo(Location location) {
        for(T participant : this.getParticipants()) {
            participant.getPlayer().teleport(location);
        }
    }
    public void addPlayersToVoyageParticipants(List<Player> participants) {
        for (Player participant : participants) {
            addParticipant(participant);
        }
    }
    public void nextRoom() {
        if (this.voyageRoomTimeLeftTask != null)
            this.voyageRoomTimeLeftTask.cancel();

        this.voyage.incrementAmountOfRoomsCompleted();

        for (Player playerParticipant : this.getPlayerParticipants()) {
            this.voyage.warpPlayerToWaitingRoom(playerParticipant);
            SelectLootUI selectLootUI = new SelectLootUI(this.voyage);
            selectLootUI.getSelectLootUI().open(playerParticipant);
        }

        this.setRoomStatus(RoomStatus.NOT_STARTED);
        this.clearParticipants();

        this.voyage.startVoyageRoom();

        this.voyage = null;
    }

    public void kickFromVoyageRoom(Player player) {
        this.removeParticipant(player);
        player.getInventory().setContents(new ItemStack[]{});
        player.getInventory().setArmorContents(new ItemStack[]{});
        player.teleport(Bukkit.getWorld("world").getSpawnLocation());
        player.teleport(Bukkit.getWorld("world").getSpawnLocation());
    }

    public void startCountdown() {
        this.setRoomStatus(RoomStatus.STARTING);
        VoyageRoomCountdownTask voyageRoomCountdownTask = new VoyageRoomCountdownTask(this);
        voyageRoomCountdownTask.runTaskTimer(this.plugin, 20L, 20L);
    }

    public void finishCountdown() {
        this.sendTitleToAllParticipants("&a&l" + getName() + " Room Starting", "&7This room is now starting");
        this.setRoomStatus(RoomStatus.IN_PROGRESS);
        this.voyageRoomTimeLeftTask = new VoyageRoomTimeLeftTask(this);
        this.voyageRoomTimeLeftTask.runTaskTimer(this.plugin, 0L, 20L);
        this.startVoyageRoom();
    }

    public boolean isAvailable() {
        return this.roomStatus == RoomStatus.NOT_STARTED;
    }

    public void kickFromVoyageRoom(T voyagePlayer) {
        this.kickFromVoyageRoom(voyagePlayer.getPlayer());
    }

    public void addParticipant(T participant) {
        this.voyagePlayers.put(participant.getUUID(), participant);
    }

    protected void removeParticipant(Player player) {
        this.voyagePlayers.remove(player.getUniqueId());
    }

    protected void removeParticipant(T participant) {
        this.voyagePlayers.remove(participant.getPlayer().getUniqueId());
    }

    public Collection<T> getParticipants() {
        return this.voyagePlayers.values();
    }

    public Collection<Player> getPlayerParticipants() {
        return this.voyagePlayers.values()
                .stream()
                .map(VoyagePlayer::getPlayer)
                .collect(Collectors.toList());
    }

    public void clearParticipants() {
        this.voyagePlayers.clear();
    }

    public boolean isParticipant(Player player) {
        return this.voyagePlayers.containsKey(player.getUniqueId());
    }

    public T getParticipant(Player player) {
        return this.voyagePlayers.get(player.getUniqueId());
    }

    public void sendMessageToAllParticipants(String message) {
        this.getVoyagePlayers().forEach((uuid, player) -> player.sendMessage(CC.translate(message)));
    }

    public void sendTitleToAllParticipants(String title, String subtitle) {
        this.getVoyagePlayers().forEach((uuid, player) -> TitleUtils.sendTitle(player.getPlayer(), CC.translate(title), CC.translate(subtitle), 1, 3, 1));
    }

    //TODO: pretty shit name for this, I might wanna rename this
    private boolean isValidParticipant(Player player) {
        return this.isParticipant(player);
    }

    private boolean isValidParticipant(Entity entity) {
        if (!(entity instanceof Player)) return false;
        return this.isValidParticipant((Player) entity);
    }

    @EventHandler
    public void onPlayerLeave(PlayerQuitEvent event) {
        if (!this.isParticipant(event.getPlayer())) return;
        this.kickFromVoyageRoom(event.getPlayer());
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

    @EventHandler
    public void onDamage(EntityDamageByEntityEvent event) {
        if (!this.isValidParticipant(event.getEntity())) return;
        if (this.roomOptions.isPvp()) return;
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

    public RoomID getID() {
        return this.id;
    }
}
