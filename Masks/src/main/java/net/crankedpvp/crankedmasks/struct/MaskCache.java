package net.crankedpvp.crankedmasks.struct;

import lombok.Getter;
import net.crankedpvp.crankedutils.utils.cache.Cache;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

@Getter
public class MaskCache extends Cache {
    private Player player;

    private List<MaskType> currentMasks;

    public MaskCache() {
        super("mask");
        this.currentMasks = new ArrayList<>();
    }

    public void registerMasks(List<MaskType> masks) {
        this.currentMasks = masks;
    }

    public void registerMask(MaskType mask) {
        this.currentMasks.clear();
        this.currentMasks.add(mask);
    }

    public List<MaskType> getMasks(Player player) {
        return this.currentMasks;
    }
}
