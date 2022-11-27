package net.crankedpvp.crankedpets.struct;

import lombok.Getter;
import net.crankedpvp.crankedpets.CrankedPets;
import net.crankedpvp.crankedpets.pets.*;
import org.apache.commons.lang.Validate;
import org.bukkit.Bukkit;

import java.util.*;

public class PetsRegister {

    @Getter
    private static PetsRegister instance;
    private final Map<String, Pet> pets;


    public PetsRegister() {
        instance = this;
        this.pets = new HashMap<>();
    }

    public void initialize() {
        this.registerAll(
            new ExperiencePet(),
                new CowPet(),
                new CagePet(),
                new IronGolemPet(),
                new ShieldPet(),
                new ValentinePet(),
                new WizardPet(),
                new KrakenPet(),
                new LuckyBotPet(),
                new SpiderPet(),
                new TitanPet()
        );
    }

    public void registerAll(Pet... Pets) {
        for (Pet set : Pets) {
            this.register(set);
        }
    }

    public void register(Pet pet) {
        try {
            this.pets.put(pet.getID(), pet);
            CrankedPets.getInstance().getServer().getPluginManager().registerEvents(pet, CrankedPets.getInstance());
        } catch (Exception e) {
            Bukkit.getLogger().warning("Failed to register pet " + pet.getID());
            System.out.println(e.getMessage());
        }
    }

    public void unregisterAll() {
        this.pets.clear();
    }

    public void unregister(Pet pet) {
        this.pets.remove(pet.getID());
    }

    public void reload() {
        this.unregisterAll();
        this.initialize();
    }

    public boolean isPet(String name) {
        return (this.getPetFromID(name) != null);
    }

    public Pet getPetFromID(String id) {
        Validate.notNull(id);
        Validate.notEmpty(id);
        return this.pets.get(id.toLowerCase());
    }

    public Pet getPetFromName(String name) {
        Validate.notNull(name);
        Validate.notEmpty(name);
        name = this.getPetIDFromName(name);
        return this.pets.get(name.toLowerCase());
    }

    public String getPetIDFromName(String name) {
        return name.replace(" ", "").toLowerCase(Locale.ROOT);
    }

    public Collection<Pet> getPets() {
        return Collections.unmodifiableCollection(this.pets.values());
    }

}
