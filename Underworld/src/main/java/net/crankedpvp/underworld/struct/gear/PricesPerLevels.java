package net.crankedpvp.underworld.struct.gear;

import java.util.HashMap;
import java.util.Map;

public class PricesPerLevels {

    private final Map<Integer, Integer> priceForLevel;

    public PricesPerLevels() {
        this.priceForLevel = new HashMap<>();
    }

    public void addPrice(int level, int price) {
        this.priceForLevel.put(level, price);
    }

    public int getPriceForLevel(int level) {
        return this.priceForLevel.get(level);
    }
}
