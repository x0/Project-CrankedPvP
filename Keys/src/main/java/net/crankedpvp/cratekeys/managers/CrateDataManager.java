package net.crankedpvp.cratekeys.managers;
import java.util.List;

import net.crankedpvp.cratekeys.CrankedCrateKeysAPI;
import net.crankedpvp.cratekeys.data.CrateData;
import net.crankedpvp.cratekeys.enums.CrateKeyType;
import org.bukkit.Location;
import org.bukkit.Material;

public class CrateDataManager {
    private static List<CrateData> crates;

    public static void init() {
        crates = CrankedCrateKeysAPI.getCrates();
    }

    public static void onDisable() {
        CrankedCrateKeysAPI.deleteCrates();
        crates.forEach(crate -> CrankedCrateKeysAPI.addCrate(crate.getCrateType(), crate.getLocation()));
        for (int i = crates.size() - 1; i >= 0; i--) {
            CrateData data = crates.get(i);
            if (data.getLocation().getBlock().getType() != Material.CHEST)
                crates.remove(i);
        }
    }

    public static void clearCrates() {
        crates.clear();
    }

    public static void newInstance(CrateKeyType type, Location location) {
        CrateData data = new CrateData(type, location);
        crates.add(data);
    }

    public static void removeInstance(CrateData crate) {
        for (int i = 0; i < crates.size(); i++) {
            CrateData data = crates.get(i);
            if (data.equals(crate)) {
                crates.remove(i);
                return;
            }
        }
    }

    public static List<CrateData> getCrates() {
        return crates;
    }
}
