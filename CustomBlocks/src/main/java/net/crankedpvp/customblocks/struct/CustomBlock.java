package net.crankedpvp.customblocks.struct;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import net.crankedpvp.crankedutils.utils.LocationUtils;
import net.crankedpvp.storageutils.utils.KeyToSave;
import net.crankedpvp.storageutils.utils.LocationDeserializer;
import net.crankedpvp.storageutils.utils.LocationSerializer;
import org.bukkit.Location;
import org.bukkit.entity.Player;


@Getter
@RequiredArgsConstructor
@Setter
public abstract class CustomBlock implements KeyToSave {
    private Location location;
    private final CustomBlockType type;

    @Override
    public String getKey() {
        return LocationSerializer.serialize(location);
    }

    @Override
    public void setKey(String key) {
        this.location = LocationDeserializer.deserialize(key);
    }

    public void onClick(Player clicker) {

    }


}
