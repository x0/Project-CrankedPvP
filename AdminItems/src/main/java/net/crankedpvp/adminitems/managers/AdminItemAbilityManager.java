package net.crankedpvp.adminitems.managers;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class AdminItemAbilityManager {
    private List<UUID> trapBlockered;
    public AdminItemAbilityManager() {
        trapBlockered = new ArrayList<>();
    }

    public boolean isTrapBlockered(UUID uuid) {
        return trapBlockered.contains(uuid);
    }

    public boolean trapBlock(UUID uuid) {
        return trapBlockered.add(uuid);
    }

}
