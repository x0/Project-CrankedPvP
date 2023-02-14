package net.crankedpvp.voyages.rooms;

import net.crankedpvp.crankedutils.utils.RandomUtils;
import net.crankedpvp.voyages.struct.annotations.ConfigValue;
import net.crankedpvp.voyages.struct.player.RiddlerPlayer;
import net.crankedpvp.voyages.struct.room.RoomID;
import net.crankedpvp.voyages.struct.room.RoomOptions;
import net.crankedpvp.voyages.struct.room.VoyageRoom;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.AsyncPlayerChatEvent;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class RiddlerRoom extends VoyageRoom<RiddlerPlayer> {

    @ConfigValue
    private Location spawnPoint = new Location(Bukkit.getWorld("world"), 0, 0, 0);

    @ConfigValue
    public HashMap<String, List<String>> questionsAndAnswers = new HashMap<String, List<String>>() {{
        this.put("What has 13 hearts but no organs", Arrays.asList("A deck of cards", "deck of cards", "cards"));
    }};

    public RiddlerRoom(final Location spawnLocation) {
        super(spawnLocation, "Riddler", RoomID.RIDDLER,20, RoomOptions.builder().build(), "");
    }

    @Override
    public void startVoyageRoom() {
        super.teleportParticipantsTo(this.spawnPoint);
        this.askPlayersQuestions();
    }

    @Override
    public void stopVoyageRoom() {
        super.nextRoom();
    }

    @Override
    public void addParticipant(Player participant) {
        super.addParticipant(new RiddlerPlayer(participant));
    }


    public void askPlayersQuestions() {
        for (RiddlerPlayer participant : this.getParticipants()) {
            participant.setQuestion(this.getRandomQuestion());
            participant.sendMessage("&c&lQUESTION: &7&o" + participant.getQuestion());
        }
    }

    public String getRandomQuestion() {
        return RandomUtils.getRandomSetElement(this.questionsAndAnswers.keySet());
    }

    @EventHandler
    public void onChat(AsyncPlayerChatEvent event) {
        if (!super.isParticipant(event.getPlayer())) return;

        if (this.questionsAndAnswers.get(this.getParticipant(event.getPlayer()).getQuestion()).contains(event.getMessage())) {
            this.stopVoyageRoom();
        }
    }
}
