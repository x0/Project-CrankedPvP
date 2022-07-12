package net.crankedpvp.crankedpets;

import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedpets.struct.Pet;
import net.crankedpvp.crankedpets.struct.PetsRegister;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.inventory.ItemStack;

public class CrankedPetsAPI {

    public static boolean isPet(ItemStack itemStack) {
        if (!ItemUtils.isSkull(itemStack)) return false;

        NBTItem nbtItem = new NBTItem(itemStack);

        if (!nbtItem.hasKey("cosmicType")) return false;
        return nbtItem.getString("cosmicType").equals("pet");
    }

    public static Pet getPetFromItem(ItemStack itemStack) {
        NBTItem nbtItem = new NBTItem(itemStack);

        NBTCompound compound = nbtItem.getCompound("cosmicData");
        String petId = compound.getString("petType");

        return PetsRegister.getInstance().getPetFromID(petId);
    }
}
