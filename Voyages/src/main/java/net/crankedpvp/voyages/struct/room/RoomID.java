package net.crankedpvp.voyages.struct.room;

import net.crankedpvp.voyages.rooms.DropperRoom;
import net.crankedpvp.voyages.rooms.MazeRoom;
import net.crankedpvp.voyages.rooms.RiddlerRoom;
import net.crankedpvp.voyages.rooms.TriviaRoom;
import org.bukkit.Location;

import java.util.function.Function;

public enum RoomID {

    MAZE(MazeRoom::new),
    DROPPER(DropperRoom::new),
    RIDDLER(RiddlerRoom::new),
    TRIVIA(TriviaRoom::new),
    ;

    public final Function<Location, VoyageRoom<?>> createNewRoom;

    RoomID(Function<Location, VoyageRoom<?>> createNewRoom) {
        this.createNewRoom = createNewRoom;
    }
}
