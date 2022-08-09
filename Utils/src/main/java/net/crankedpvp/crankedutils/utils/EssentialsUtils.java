package net.crankedpvp.crankedutils.utils;

import com.earth2me.essentials.Essentials;
import lombok.Getter;

public class EssentialsUtils {
    @Getter
    public static Essentials essentials = null;
    public EssentialsUtils() {
        essentials = (Essentials) com.massivecraft.factions.integration.Essentials.getEssentials();
    }
}
