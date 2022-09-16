package net.crankedpvp.gambling.crash.struct;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor @Getter
public enum CounterSpeed {


    LAST(null, 3.84D, 1L, 5000D),
    TWELTH(CounterSpeed.LAST, 1.34D, 1L, 500D),
    ELEVENTH(CounterSpeed.TWELTH, 0.53D, 1L, 250D),
    TENTH(CounterSpeed.ELEVENTH, 0.242D, 1L, 88D),
    NINTH(CounterSpeed.LAST, 0.162D, 1L, 43D),
    EIGTH(CounterSpeed.NINTH, 0.098D, 1L, 28D),
    SEVENTH(CounterSpeed.EIGTH, 0.067D, 1L, 19D),
    SIXTH(CounterSpeed.SEVENTH, 0.03D, 1L, 13D),
    FIFTH(CounterSpeed.SIXTH, 0.03D, 2L, 8.5D),
    FOURTH(CounterSpeed.FIFTH, 0.02D, 2L, 4.5D),
    THIRD(CounterSpeed.FOURTH, 0.01D, 2L, 2.7D),
    SECOND(CounterSpeed.THIRD, 0.01D, 3L, 1.7D),
    FIRST(CounterSpeed.SECOND, 0.01D, 4L, 1.25D),
    ;

    private final CounterSpeed nextCounterSpeed;
    private final double multiplier;
    private final long ticks;
    private final double threshold;

}
