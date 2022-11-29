package net.crankedpvp.voyages.struct.voyage;

import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.voyages.VoyagePlugin;
import net.crankedpvp.voyages.struct.room.VoyageRoom;
import org.bukkit.Location;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class Voyage {

    public static int MAX_AMOUNT_OF_PARTICIPANTS = 8;

    @Getter
    private int timeUtilPortalCloses;
    @Getter
    private final Location portalLocation;
    private final List<Player> participants;
    private final List<VoyageRoom<?>> availableRoms;

    public Voyage(Location portalLocation) {
        this.participants = new ArrayList<>(MAX_AMOUNT_OF_PARTICIPANTS);
        this.availableRoms = new ArrayList<>();
        this.portalLocation = portalLocation;
        this.timeUtilPortalCloses = 45;
        this.populateAvailableRoomsList();
    }

    public void addParticipant(Player player) {
        if (this.participants.size() == MAX_AMOUNT_OF_PARTICIPANTS) return;
        this.participants.add(player);
    }

    public void decrementTimeBeforePortalCloses() {
        this.timeUtilPortalCloses--;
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

    private VoyageRoom<?> getRandomRoom() {
        if (this.availableRoms.isEmpty()) {
            this.populateAvailableRoomsList();
        }

        List<VoyageRoom<?>> rooms = new ArrayList<>(this.availableRoms);
        rooms = rooms.stream()
                .filter(VoyageRoom::isAvailable)
                .collect(Collectors.toList());

        if (rooms.isEmpty()) {
            //TODO: somehow handle when there are no available rooms (should never happen but u never know I guess)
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
