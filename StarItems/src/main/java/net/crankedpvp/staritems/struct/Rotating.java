package net.crankedpvp.staritems.struct;

import net.crankedpvp.crankedutils.utils.Pair;
import org.bukkit.Material;

import java.util.List;

public interface Rotating {
    List<Pair<Material, Short>> getMaterials();
}
