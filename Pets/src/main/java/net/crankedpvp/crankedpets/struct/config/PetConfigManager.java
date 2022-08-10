package net.crankedpvp.crankedpets.struct.config;

import lombok.Getter;
import net.crankedpvp.crankedpets.CrankedPets;
import net.crankedpvp.crankedpets.struct.Pet;
import org.bukkit.configuration.file.FileConfiguration;

import java.util.HashMap;
import java.util.Map;

public class PetConfigManager {

    @Getter
    private final Map<Pet, PetConfig> configs = new HashMap<>();

    public PetConfigManager(CrankedPets plugin) {
        for (Pet pet : plugin.getPetRegister().getPets()) {
            PetConfig petConfig = new PetConfig(plugin, "pets/" + pet.getID() + ".yml", pet);
            configs.put(pet, petConfig);
        }
    }

    public void setupFiles() {
        configs.values().forEach(PetConfig::setupConfigFile);
    }

    public void reloadFiles() {
        configs.values().forEach(PetConfig::reloadConfig);
    }

    public PetConfig getAbstractConfig(Pet pet) {
        return configs.get(pet);
    }

    public FileConfiguration getConfig(Pet pet) {
        return getAbstractConfig(pet).getConfig();
    }
}
