package net.crankedpvp.crankedenchants.gkits;

import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Map;

@AllArgsConstructor
@Getter
public class ConfigEnchants {

    private final Map<Enchantment, MinMaxValue> enchants;

}
