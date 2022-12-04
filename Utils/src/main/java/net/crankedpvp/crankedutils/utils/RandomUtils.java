package net.crankedpvp.crankedutils.utils;

import com.google.common.util.concurrent.AtomicDouble;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;

public class RandomUtils {
    public static ItemStack getRandomItem(Map<ItemStack, Double> itemsMap) {

        AtomicDouble maxValue = new AtomicDouble(0);
        itemsMap.values().forEach(maxValue::addAndGet);

        double currentValue = 0;
        double randomDouble = ThreadLocalRandom.current().nextDouble(maxValue.doubleValue());

        for(Map.Entry<ItemStack, Double> entry : SortUtils.sort(itemsMap).entrySet()) {
            if(randomDouble > currentValue && randomDouble < currentValue + entry.getValue()) {
                return entry.getKey();
            }
            currentValue = currentValue + entry.getValue();
        }
        return null;
    }

    public static <E> E getRandomSetElement(Set<E> set) {
        return set.stream().skip(new Random().nextInt(set.size())).findFirst().orElse(null);
    }
}
