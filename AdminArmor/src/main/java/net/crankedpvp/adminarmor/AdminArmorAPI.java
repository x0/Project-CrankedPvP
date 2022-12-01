package net.crankedpvp.adminarmor;

import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.struct.ArmorSet;

public class AdminArmorAPI {

    public static ArmorSet getArmorSetFromID(String string) {
        return CrankedArmor.getInstance().getArmorSetRegister().getArmorSetFromID(string);
    }

}
