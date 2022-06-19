package net.crankedpvp.crankedutils.utils.serializer.uuid;


import net.crankedpvp.crankedutils.utils.serializer.VariableSerializer;

import java.util.UUID;

public class UUIDSerializer implements VariableSerializer<UUID> {

    @Override
    public String serialize(UUID obj) {
        if(obj == null) return "";
        return obj.toString();
    }

    @Override
    public UUID deserialize(String s) {
        try {
            return UUID.fromString(s);
        }catch(Exception e) {
            return null;
        }
    }

}
