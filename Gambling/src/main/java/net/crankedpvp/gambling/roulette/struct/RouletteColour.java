package net.crankedpvp.gambling.roulette.struct;


import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter @AllArgsConstructor
public enum RouletteColour {

    RED(2),
    BLACK(2),
    GREEN(14),
    ;


    private final int multiplier;

}
