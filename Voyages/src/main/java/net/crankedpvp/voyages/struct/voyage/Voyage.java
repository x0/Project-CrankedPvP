package net.crankedpvp.voyages.struct.voyage;

import lombok.Getter;
import net.crankedpvp.crankedutils.utils.serializer.location.LocationSerializerDeserializer;
import net.crankedpvp.voyages.VoyagePlugin;
import net.crankedpvp.voyages.struct.config.ConfigManager;
import net.crankedpvp.voyages.struct.portal.Portal;
import net.crankedpvp.voyages.struct.room.VoyageRoom;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class Voyage {

    public static int MAX_AMOUNT_OF_PARTICIPANTS = 8;

    @Getter
    private final Portal portal;
    private final List<Player> participants;
    private final List<VoyageRoom<?>> availableRoms;

    public Voyage(Location portalLocation) {
        this.portal = new Portal(portalLocation);
        this.participants = new ArrayList<>(MAX_AMOUNT_OF_PARTICIPANTS);
        this.availableRoms = new ArrayList<>();
        this.populateAvailableRoomsList();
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

        if (voyageRoom == null) {
            System.out.println("room is null");
            //TODO: somehow handle when there are no available rooms (should never happen but u never know I guess)
            return;
        }

        System.out.println("started countdown");
        voyageRoom.setVoyage(this);
        voyageRoom.addPlayersToVoyageParticipants(this.participants);
        System.out.println("joining room ");
        voyageRoom.startCountdown();
    }

    public void warpPlayerToWaitingRoom(Player player) {
        String waitingRoomLocationString = VoyagePlugin.getInstance().getConfigManager().getConfig(ConfigManager.ConfigFile.SETTINGS).getString("settings.waiting-room-location");
        Location location = LocationSerializerDeserializer.deserialize(waitingRoomLocationString);

        player.teleport(location);
    }

    @Nullable
    private VoyageRoom<?> getRandomRoom() {
        if (this.availableRoms.isEmpty()) {
            this.populateAvailableRoomsList();
        }

        List<VoyageRoom<?>> rooms = new ArrayList<>(this.availableRoms);
        rooms = rooms.stream()
                .filter(VoyageRoom::isAvailable)
                .collect(Collectors.toList());

        if (rooms.isEmpty()) {
            System.out.println("no rooms");
            return null;
        }

        Random rand = new Random();
        VoyageRoom<?> voyageRoom = rooms.get(rand.nextInt(rooms.size()));
        this.availableRoms.remove(voyageRoom);
        return voyageRoom;
    }

    private void populateAvailableRoomsList() {
        this.availableRoms.clear();
        this.availableRoms.addAll(VoyagePlugin.getInstance().getVoyageRoomRegister().getVoyageRooms());
    }
}
