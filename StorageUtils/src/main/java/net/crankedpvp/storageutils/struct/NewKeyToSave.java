package net.crankedpvp.storageutils.struct;

public interface NewKeyToSave<T> {

    T getKey();

    void setKey(T key);
}
