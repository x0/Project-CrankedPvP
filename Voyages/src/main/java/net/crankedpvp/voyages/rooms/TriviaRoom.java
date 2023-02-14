package net.crankedpvp.voyages.rooms;

import net.crankedpvp.crankedutils.utils.RandomUtils;
import net.crankedpvp.voyages.struct.annotations.ConfigValue;
import net.crankedpvp.voyages.struct.player.TriviaPlayer;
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

public class TriviaRoom extends VoyageRoom<TriviaPlayer> {

    @ConfigValue
    private Location checkpoint1 = new Location(Bukkit.getWorld("world"), 0, 0, 0);

    public HashMap<String, List<String>> questionsAndAnswers = new HashMap<String, List<String>>() {{
        this.put("What has 13 hearts but no organs", Arrays.asList("A deck of cards", "deck of cards", "cards"));
    }};

    public TriviaRoom(final Location spawnLocation) {
        super(spawnLocation, "Trivia", RoomID.TRIVIA, 300, RoomOptions.builder().build(), "");
    }

    @Override
    public void startVoyageRoom() {
        super.teleportParticipantsTo(super.getSpawnLocation());
        this.askPlayersQuestions();
    }

    @Override
    public void stopVoyageRoom() {
        super.nextRoom();
    }

    @Override
    public void addParticipant(Player participant) {
        super.addParticipant(new TriviaPlayer(participant));
    }


    public void askPlayersQuestions() {
        for (TriviaPlayer participant : this.getParticipants()) {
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
