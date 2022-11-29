package net.crankedpvp.voyages.struct.voyage;

import com.google.common.collect.ImmutableList;
import lombok.Getter;
import net.crankedpvp.voyages.VoyagePlugin;
import net.crankedpvp.voyages.tasks.SpawnPortalTask;
import org.bukkit.Location;

import java.util.ArrayList;
import java.util.List;

public class VoyageManager {

    private final List<Voyage> activeVoyages;
    private final VoyagePlugin plugin;

    public VoyageManager(VoyagePlugin plugin) {
        this.plugin = plugin;
        this.activeVoyages = new ArrayList<>();
    }

    public boolean isThereSpaceForPortal(Location location) {
        return true; //TODO: this needs to be done
    }

    public ImmutableList<Voyage> getActiveVoyages() {
        return ImmutableList.copyOf(this.activeVoyages).asList();
    }

    public void summonPortal(Location location) {
        Voyage voyage = new Voyage(location);
        SpawnPortalTask spawnPortalTask = new SpawnPortalTask(location, voyage);
        spawnPortalTask.runTaskTimer(this.plugin, 10, 10);
        this.activeVoyages.add(voyage);
    }
}
