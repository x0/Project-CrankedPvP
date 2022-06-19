package net.crankedpvp.crankedutils.utils.serializer;

public interface VariableSerializer<T> {

    String serialize(T obj);

    T deserialize(String s);

}
