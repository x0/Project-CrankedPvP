package net.crankedpvp.crankedutils.utils.serializer.item;

import net.crankedpvp.crankedutils.utils.serializer.VariableSerializer;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.io.BukkitObjectInputStream;
import org.bukkit.util.io.BukkitObjectOutputStream;
import org.yaml.snakeyaml.external.biz.base64Coder.Base64Coder;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;

public class ItemStackListSerializer implements VariableSerializer<List<ItemStack>> {

    @Override
    public String serialize(List<ItemStack> obj) {
        try {
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            BukkitObjectOutputStream dataOutput = new BukkitObjectOutputStream(outputStream);
            dataOutput.writeInt(obj.size());

            for (ItemStack itemStack : obj) {
                dataOutput.writeObject(itemStack);
            }

            dataOutput.close();
            return Base64Coder.encodeLines(outputStream.toByteArray());
        } catch (Exception e) {
            throw new IllegalStateException("Unable to save item stacks.", e);
        }
    }

    @Override
    public List<ItemStack> deserialize(String s) {
        try {
            ByteArrayInputStream inputStream = new ByteArrayInputStream(Base64Coder.decodeLines(s));
            BukkitObjectInputStream dataInput = new BukkitObjectInputStream(inputStream);
            List<ItemStack> list = new ArrayList<>();

            for(int i = 0; i < dataInput.readInt(); i++) {
                list.add((ItemStack) dataInput.readObject());
            }

            dataInput.close();
            return list;
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

}
