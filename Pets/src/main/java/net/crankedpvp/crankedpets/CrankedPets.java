package net.crankedpvp.crankedpets;

import lombok.Getter;
import org.bukkit.plugin.java.JavaPlugin;

public class CrankedPets extends JavaPlugin {

    @Getter
    public static CrankedPets instance;

    @Override
    public void onEnable() {
        instance = this;
    }
}
