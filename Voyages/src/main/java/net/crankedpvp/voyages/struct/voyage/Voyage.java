package net.crankedpvp.voyages.struct.voyage;

import lombok.Getter;
import net.crankedpvp.crankedutils.utils.serializer.location.LocationSerializerDeserializer;
import net.crankedpvp.voyages.VoyagePlugin;
import net.crankedpvp.voyages.struct.config.ConfigManager;
import net.crankedpvp.voyages.struct.portal.Portal;
import net.crankedpvp.voyages.struct.room.VoyageRoom;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class Voyage {

    public static int MAX_AMOUNT_OF_PARTICIPANTS = 8;

    @Getter
    private final Portal portal;
    private final List<Player> participants;
    private int amountOfRoomsFinished;

    public Voyage(Location portalLocation) {
        this.portal = new Portal(portalLocation);
        this.participants = new ArrayList<>(MAX_AMOUNT_OF_PARTICIPANTS);
        this.amountOfRoomsFinished = 0;
    }

    public void endVoyage() {

    }

    public void leaveVoyage(Player player) {
        this.participants.remove(player);
        player.teleport(Bukkit.getWorld("world").getSpawnLocation());
        player.teleport(Bukkit.getWorld("world").getSpawnLocation());
        player.getInventory().clear();
        player.getInventory().setArmorContents(new ItemStack[]{});
        player.updateInventory();
    }

    public List<ItemStack> getLoot() {
        return VoyagePlugin.getInstance().getVoyageLootManager().getLootAsItemsFromTier(this.amountOfRoomsFinished);
    }

    public void addParticipant(Player player) {
        if (this.participants.size() == MAX_AMOUNT_OF_PARTICIPANTS) return;
        this.participants.add(player);
    }

    public int getAmountOfParticipants() {
        return this.participants.size();
    }

    public boolean isAlreadyParticipant(Player player) {
        return this.participants.contains(player);
    }

    public boolean isFull() {
        return this.participants.size() >= MAX_AMOUNT_OF_PARTICIPANTS;
    }

    public void startVoyageRoom() {
        VoyageRoom<?> voyageRoom = this.getRandomRoom();

        assert voyageRoom != null;
        voyageRoom.setVoyage(this);
        voyageRoom.addPlayersToVoyageParticipants(this.participants);
        voyageRoom.startCountdown();
    }

    public void warpPlayerToWaitingRoom(Player player) {
        String waitingRoomLocationString = VoyagePlugin.getInstance().getConfigManager().getConfig(ConfigManager.ConfigFile.SETTINGS).getString("settings.waiting-room-location");
        Location location = LocationSerializerDeserializer.deserialize(waitingRoomLocationString);

        player.teleport(location);
    }

    @Nullable
    private VoyageRoom<?> getRandomRoom() {
//        if (this.availableRoms.isEmpty()) {
//            //this.populateAvailableRoomsList();
//        }
//
//        List<VoyageRoom<?>> rooms = new ArrayList<>(this.availableRoms);
//
//        System.out.println("all rooms: " + rooms);
//
//
//        rooms = rooms.stream()
//                .filter(VoyageRoom::isAvailable)
//                .collect(Collectors.toList());
//
//        System.out.println("available rooms: " + rooms);
//
//        if (rooms.isEmpty()) {
//            System.out.println("no rooms");
//            return null;
//        }
//
//        Random rand = new Random();
//        VoyageRoom<?> voyageRoom = rooms.get(rand.nextInt(rooms.size()));
//        this.availableRoms.remove(voyageRoom);
//
//        System.out.println("room: " + voyageRoom.getName());

        return null;
    }

    public void incrementAmountOfRoomsCompleted() {
        this.amountOfRoomsFinished++;
    }
}
