package net.crankedpvp.crankedutils.utils.serializer.uuid;


import net.crankedpvp.crankedutils.utils.serializer.VariableSerializer;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class UUIDListSerializer implements VariableSerializer<List<UUID>> {

    @Override
    public String serialize(List<UUID> l) {
        StringBuilder b = new StringBuilder();
        if(l == null) return "";
        for(UUID u : l)
            b.append(u.toString()).append(",");
        return b.toString();
    }

    @Override
    public List<UUID> deserialize(String s) {
        if(s==null || s.isEmpty()) return null;
        String[] array = s.split(",");
        List<UUID> uuids = new ArrayList<>();
        for(String str : array) {
            str = str.replace(",", "");
            if(str.isEmpty()) continue;
            uuids.add(UUID.fromString(str));
        }
        return uuids;
    }

}
